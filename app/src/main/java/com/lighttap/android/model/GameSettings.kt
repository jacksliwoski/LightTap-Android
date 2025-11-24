package com.lighttap.android.model

enum class Pace(val delayMs: Long, val displayName: String) {
    SLOW(2000L, "Slow (2s)"),
    MEDIUM(1000L, "Medium (1s)"),
    FAST(500L, "Fast (0.5s)")
}

enum class HapticIntensity(val displayName: String) {
    LIGHT("Light"),
    MEDIUM("Medium"),
    STRONG("Strong")
}

data class GameSettings(
    val theme: ThemeType = ThemeType.SUNSET_GLOW,
    val pace: Pace = Pace.MEDIUM,
    val hapticEnabled: Boolean = true,
    val hapticIntensity: HapticIntensity = HapticIntensity.MEDIUM,
    val soundEnabled: Boolean = true,
    val parallaxEnabled: Boolean = true
)
