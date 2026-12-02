package com.zx.launcher.perf

enum class PerfPreset(
    val label: String,
    val renderDistance: Int,
    val simulationDistance: Int,
    val particles: String,
    val clouds: Boolean,
) {
    ULTRA_LOW("Ultra low", 4, 5, "Minimal", false),
    BALANCED("Balanced", 8, 8, "Decreased", false),
    QUALITY("Quality", 12, 10, "All", true),
}

enum class Renderer(val label: String) {
    TURNIP_ZINK("Turnip/Zink"),
    MOBILEGLUES("MobileGlues"),
    GL4ES("gl4es"),
}

object RendererPicker {
    /** Starting guess from the GPU name; benchmark on real devices before trusting it. */
    fun pick(gpuName: String?): Renderer {
        val g = gpuName?.lowercase().orEmpty()
        return when {
            "adreno" in g -> Renderer.TURNIP_ZINK
            "mali" in g -> Renderer.MOBILEGLUES
            else -> Renderer.GL4ES
        }
    }
}

object JvmArgs {
    /** Starting-point flags; tune per device and measure. */
    fun build(ramMb: Int): List<String> {
        val gc = if (ramMb < 3072) "-XX:+UseSerialGC" else "-XX:+UseG1GC"
        return listOf("-Xms${ramMb / 2}M", "-Xmx${ramMb}M", gc, "-XX:+DisableExplicitGC")
    }
}
