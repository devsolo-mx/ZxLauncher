package com.zx.launcher.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

object ZxColors {
    val Bg = Color(0xFF000000)
    val Card = Color(0xFF111111)
    val Border = Color(0xFF1C1C1C)
    val Accent = Color(0xFF00E676)
    val OnAccent = Color(0xFF00210F)
    val Text = Color(0xFFF2F2F2)
    val Sub = Color(0xFF8A8A8A)
}

@Composable
fun ZxTheme(content: @Composable () -> Unit) = MaterialTheme(
    colorScheme = darkColorScheme(
        primary = ZxColors.Accent, onPrimary = ZxColors.OnAccent,
        background = ZxColors.Bg, onBackground = ZxColors.Text,
        surface = ZxColors.Card, onSurface = ZxColors.Text,
    ),
    content = content,
)
