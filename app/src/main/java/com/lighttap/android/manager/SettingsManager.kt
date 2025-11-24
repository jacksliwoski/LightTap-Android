package com.lighttap.android.manager

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.lighttap.android.model.GameSettings
import com.lighttap.android.model.HapticIntensity
import com.lighttap.android.model.Pace
import com.lighttap.android.model.ThemeType
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

class SettingsManager(private val context: Context) {

    companion object {
        private val THEME_KEY = stringPreferencesKey("theme")
        private val PACE_KEY = stringPreferencesKey("pace")
        private val HAPTIC_ENABLED_KEY = booleanPreferencesKey("haptic_enabled")
        private val HAPTIC_INTENSITY_KEY = stringPreferencesKey("haptic_intensity")
        private val SOUND_ENABLED_KEY = booleanPreferencesKey("sound_enabled")
        private val PARALLAX_ENABLED_KEY = booleanPreferencesKey("parallax_enabled")
    }

    val settingsFlow: Flow<GameSettings> = context.dataStore.data.map { preferences ->
        GameSettings(
            theme = preferences[THEME_KEY]?.let { ThemeType.valueOf(it) } ?: ThemeType.SUNSET_GLOW,
            pace = preferences[PACE_KEY]?.let { Pace.valueOf(it) } ?: Pace.MEDIUM,
            hapticEnabled = preferences[HAPTIC_ENABLED_KEY] ?: true,
            hapticIntensity = preferences[HAPTIC_INTENSITY_KEY]?.let { HapticIntensity.valueOf(it) } ?: HapticIntensity.MEDIUM,
            soundEnabled = preferences[SOUND_ENABLED_KEY] ?: true,
            parallaxEnabled = preferences[PARALLAX_ENABLED_KEY] ?: true
        )
    }

    suspend fun updateSettings(settings: GameSettings) {
        context.dataStore.edit { preferences ->
            preferences[THEME_KEY] = settings.theme.name
            preferences[PACE_KEY] = settings.pace.name
            preferences[HAPTIC_ENABLED_KEY] = settings.hapticEnabled
            preferences[HAPTIC_INTENSITY_KEY] = settings.hapticIntensity.name
            preferences[SOUND_ENABLED_KEY] = settings.soundEnabled
            preferences[PARALLAX_ENABLED_KEY] = settings.parallaxEnabled
        }
    }
}
