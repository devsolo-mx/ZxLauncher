package com.zx.launcher.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.zx.launcher.R
import com.zx.launcher.perf.JvmArgs
import com.zx.launcher.perf.PerfPreset
import com.zx.launcher.perf.RendererPicker

enum class ZxTab(val icon: ImageVector, val label: String) {
    Home(Icons.Rounded.Home, "Home"),
    Versions(Icons.Rounded.Inventory2, "Versions"),
    Mods(Icons.Rounded.Extension, "Mods"),
    Settings(Icons.Rounded.Settings, "Settings"),
}

private val VERSIONS = listOf("Java 1.21.1", "Java 1.20.6", "Java 1.20.1", "Java 1.19.4", "Java 1.16.5", "Java 1.12.2", "Java 1.8.9")

@Composable
fun ZxApp(onPlay: (String) -> Unit = {}) {
    var tab by remember { mutableStateOf(ZxTab.Home) }
    var version by remember { mutableStateOf(VERSIONS[0]) }
    var preset by remember { mutableStateOf(PerfPreset.ULTRA_LOW) }
    var ramMb by remember { mutableStateOf(1536) }
    val renderer = remember { RendererPicker.pick(null) }

    Row(Modifier.fillMaxSize().background(ZxColors.Bg)) {
        NavRail(tab) { tab = it }
        Box(Modifier.weight(1f).fillMaxHeight().padding(16.dp)) {
            when (tab) {
                ZxTab.Home -> HomeScreen(version, preset, ramMb, renderer.label, onPlay = { onPlay(version) }, onChangeVersion = { tab = ZxTab.Versions })
                ZxTab.Versions -> VersionsScreen { version = it; tab = ZxTab.Home }
                ZxTab.Mods -> ModsScreen()
                ZxTab.Settings -> SettingsScreen(preset, { preset = it }, ramMb, { ramMb = it })
            }
        }
    }
}

@Composable
private fun NavRail(selected: ZxTab, onSelect: (ZxTab) -> Unit) {
    Column(
        Modifier.width(64.dp).fillMaxHeight().padding(vertical = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Image(painterResource(R.drawable.ic_zx_logo), "Zx", Modifier.size(36.dp))
        Spacer(Modifier.weight(1f))
        ZxTab.entries.forEach { t ->
            IconButton(onClick = { onSelect(t) }) {
                Icon(t.icon, t.label, tint = if (t == selected) ZxColors.Accent else ZxColors.Sub)
            }
        }
        Spacer(Modifier.weight(1f))
    }
}

@Composable
private fun ZxCard(modifier: Modifier = Modifier, content: @Composable ColumnScope.() -> Unit) {
    Surface(modifier, shape = RoundedCornerShape(12.dp), color = ZxColors.Card, border = BorderStroke(1.dp, ZxColors.Border)) {
        Column(Modifier.padding(12.dp), content = content)
    }
}

@Composable
private fun HomeScreen(version: String, preset: PerfPreset, ramMb: Int, renderer: String, onPlay: () -> Unit, onChangeVersion: () -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Welcome back", color = ZxColors.Text, fontSize = 16.sp, fontWeight = FontWeight.Medium)
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            ZxCard(Modifier.weight(1f)) {
                Text(version, color = ZxColors.Text, fontSize = 20.sp, fontWeight = FontWeight.Medium)
                Text("${preset.label} · RAM ${"%.1f".format(ramMb / 1024.0)} GB", color = ZxColors.Sub, fontSize = 12.sp)
                Spacer(Modifier.height(20.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(onClick = onPlay, colors = ButtonDefaults.buttonColors(containerColor = ZxColors.Accent, contentColor = ZxColors.OnAccent)) { Text("Play") }
                    OutlinedButton(onClick = onChangeVersion) { Text("Change version", color = ZxColors.Text) }
                }
            }
            Column(Modifier.width(120.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                ZxCard(Modifier.fillMaxWidth()) { Text("Renderer", color = ZxColors.Sub, fontSize = 11.sp); Text(renderer, color = ZxColors.Accent, fontSize = 14.sp, fontWeight = FontWeight.Medium) }
                ZxCard(Modifier.fillMaxWidth()) { Text("Render dist.", color = ZxColors.Sub, fontSize = 11.sp); Text("${preset.renderDistance}", color = ZxColors.Text, fontSize = 14.sp, fontWeight = FontWeight.Medium) }
            }
        }
    }
}

@Composable
private fun VersionsScreen(onPick: (String) -> Unit) {
    LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        items(VERSIONS) { v ->
            ZxCard(Modifier.fillMaxWidth()) {
                TextButton(onClick = { onPick(v) }) { Text(v, color = ZxColors.Text) }
            }
        }
    }
}

@Composable
private fun ModsScreen() {
    val mods = listOf("Optimizer (Sodium-style)", "FPS overlay", "Zoom", "Minimap")
    LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        items(mods) { name ->
            var on by remember { mutableStateOf(false) }
            ZxCard(Modifier.fillMaxWidth()) {
                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Text(name, color = ZxColors.Text, modifier = Modifier.weight(1f))
                    Switch(checked = on, onCheckedChange = { on = it })
                }
            }
        }
    }
}

@Composable
private fun SettingsScreen(preset: PerfPreset, onPreset: (PerfPreset) -> Unit, ramMb: Int, onRam: (Int) -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text("Performance", color = ZxColors.Text, fontSize = 16.sp, fontWeight = FontWeight.Medium)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            PerfPreset.entries.forEach { p ->
                if (p == preset) Button(onClick = { onPreset(p) }, colors = ButtonDefaults.buttonColors(containerColor = ZxColors.Accent, contentColor = ZxColors.OnAccent)) { Text(p.label) }
                else OutlinedButton(onClick = { onPreset(p) }) { Text(p.label, color = ZxColors.Text) }
            }
        }
        ZxCard(Modifier.fillMaxWidth()) {
            Text("RAM: ${ramMb} MB", color = ZxColors.Sub, fontSize = 12.sp)
            Slider(
                value = ramMb.toFloat(), onValueChange = { onRam((it / 256).toInt() * 256) }, valueRange = 1024f..6144f,
                colors = SliderDefaults.colors(thumbColor = ZxColors.Accent, activeTrackColor = ZxColors.Accent),
            )
            Text("JVM: " + JvmArgs.build(ramMb).joinToString(" "), color = ZxColors.Sub, fontSize = 11.sp)
        }
    }
}
