# Zx Launcher (UI shell, v0.1)

Landscape Compose UI (Home / Versions / Mods / Settings), AMOLED dark + green theme, Zx logo as adaptive icon,
performance presets, renderer picker, JVM-args builder and a Discord presence hook.

NOT included: the game runtime (JRE, LWJGL, GL renderers, auth, downloads). This is the UI/brand layer.

## Run
Open this folder in Android Studio (it generates the Gradle wrapper), sync, run on a device. Build not tested yet.

## Next steps
1. Pick an open-source base launcher (PojavLauncher / ZalithLauncher / FCL family; check each license. GPL means your source must stay open).
2. Wire `ZxApp(onPlay = ...)` in MainActivity to the base launcher's launch call.
3. Implement `PresenceManager` with the Discord Social SDK (create an app in the Discord Developer Portal). Presence does not give badges.
4. Benchmark renderers/presets on real low-end devices; tune `PerfPresets.kt`.
