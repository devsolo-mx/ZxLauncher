package com.zx.launcher

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import com.zx.launcher.discord.NoopPresence
import com.zx.launcher.discord.PresenceManager
import com.zx.launcher.ui.ZxApp
import com.zx.launcher.ui.ZxTheme

class MainActivity : ComponentActivity() {
    // Swap NoopPresence for a real Discord Social SDK implementation later.
    private val presence: PresenceManager = NoopPresence()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        WindowInsetsControllerCompat(window, window.decorView).apply {
            hide(WindowInsetsCompat.Type.systemBars())
            systemBarsBehavior = WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
        }
        presence.start()
        setContent {
            ZxTheme {
                ZxApp(onPlay = { version ->
                    presence.setPlaying(version, System.currentTimeMillis())
                    // TODO: hand off to the game runtime (JRE + renderer) of your base launcher.
                })
            }
        }
    }

    override fun onDestroy() {
        presence.clear()
        super.onDestroy()
    }
}
