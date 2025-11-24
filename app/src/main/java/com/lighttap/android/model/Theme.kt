package com.lighttap.android.model

import androidx.compose.ui.graphics.Color

enum class ThemeType {
    SUNSET_GLOW,
    OCEAN_LIGHTS,
    FOREST_TWILIGHT
}

data class GameTheme(
    val type: ThemeType,
    val name: String,
    val backgroundGradientStart: Color,
    val backgroundGradientEnd: Color,
    val lightColors: List<Color>,
    val soundType: SoundType
)

enum class SoundType {
    WIND,
    OCEAN,
    FOREST,
    NONE
}

object Themes {
    val SUNSET_GLOW = GameTheme(
        type = ThemeType.SUNSET_GLOW,
        name = "Sunset Glow",
        backgroundGradientStart = Color(0xFFFF6B35), // Orange-red
        backgroundGradientEnd = Color(0xFFFF9F1C),   // Orange
        lightColors = listOf(
            Color(0xFFFFE66D),  // Yellow
            Color(0xFFFFFBE6),  // White-yellow
            Color(0xFFFFF4CC)   // Pale yellow
        ),
        soundType = SoundType.WIND
    )

    val OCEAN_LIGHTS = GameTheme(
        type = ThemeType.OCEAN_LIGHTS,
        name = "Ocean Lights",
        backgroundGradientStart = Color(0xFF1B4965), // Deep blue
        backgroundGradientEnd = Color(0xFF5FA8D3),   // Teal
        lightColors = listOf(
            Color(0xFFD4F1F4),  // Silver-cyan
            Color(0xFFE8F7F7),  // Pearl white
            Color(0xFF9FE2BF),  // Seafoam green
            Color(0xFFB8E6E6)   // Pale teal
        ),
        soundType = SoundType.OCEAN
    )

    val FOREST_TWILIGHT = GameTheme(
        type = ThemeType.FOREST_TWILIGHT,
        name = "Forest Twilight",
        backgroundGradientStart = Color(0xFF2D4A2B), // Deep green
        backgroundGradientEnd = Color(0xFF6B9A5F),   // Light green
        lightColors = listOf(
            Color(0xFFF4E185),  // Yellow
            Color(0xFFD8BFD8),  // Lavender
            Color(0xFFE8F5E9),  // Pale green
            Color(0xFFCCE5CC)   // Mint
        ),
        soundType = SoundType.FOREST
    )

    fun getTheme(type: ThemeType): GameTheme {
        return when (type) {
            ThemeType.SUNSET_GLOW -> SUNSET_GLOW
            ThemeType.OCEAN_LIGHTS -> OCEAN_LIGHTS
            ThemeType.FOREST_TWILIGHT -> FOREST_TWILIGHT
        }
    }

    fun getAllThemes(): List<GameTheme> {
        return listOf(SUNSET_GLOW, OCEAN_LIGHTS, FOREST_TWILIGHT)
    }
}
