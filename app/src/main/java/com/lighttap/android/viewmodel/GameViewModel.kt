package com.lighttap.android.viewmodel

import android.app.Application
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.lighttap.android.manager.HapticManager
import com.lighttap.android.manager.ParticleManager
import com.lighttap.android.manager.SettingsManager
import com.lighttap.android.manager.SoundManager
import com.lighttap.android.model.GameSettings
import com.lighttap.android.model.Light
import com.lighttap.android.model.Themes
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlin.random.Random

class GameViewModel(application: Application) : AndroidViewModel(application) {

    private val settingsManager = SettingsManager(application)
    private val hapticManager = HapticManager(application)
    private val soundManager = SoundManager(application)
    val particleManager = ParticleManager()

    val settings = settingsManager.settingsFlow.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        GameSettings()
    )

    private val _lights = mutableStateListOf<Light>()
    val lights: List<Light> get() = _lights

    private var spawnJob: Job? = null
    private var updateJob: Job? = null
    private var screenSize = mutableStateOf(Size.Zero)

    val parallaxOffset = mutableStateOf(Offset.Zero)

    fun setScreenSize(size: Size) {
        screenSize.value = size
    }

    fun startGame() {
        stopGame()

        val currentSettings = settings.value
        val theme = Themes.getTheme(currentSettings.theme)

        if (currentSettings.soundEnabled) {
            soundManager.playBackgroundSound(theme.soundType)
        }

        spawnJob = viewModelScope.launch {
            while (true) {
                delay(currentSettings.pace.delayMs)
                spawnLight()
            }
        }

        updateJob = viewModelScope.launch {
            while (true) {
                delay(16L) // ~60 FPS
                particleManager.update(16L)
            }
        }
    }

    fun stopGame() {
        spawnJob?.cancel()
        updateJob?.cancel()
        _lights.clear()
        particleManager.clear()
        soundManager.stopBackgroundSound()
    }

    fun pauseGame() {
        spawnJob?.cancel()
        updateJob?.cancel()
        soundManager.pause()
    }

    fun resumeGame() {
        startGame()
    }

    private fun spawnLight() {
        if (screenSize.value == Size.Zero) return

        val theme = Themes.getTheme(settings.value.theme)
        val lightRadius = 40f
        val maxAttempts = 10

        for (attempt in 0 until maxAttempts) {
            val x = Random.nextFloat() * (screenSize.value.width - lightRadius * 2) + lightRadius
            val y = Random.nextFloat() * (screenSize.value.height - lightRadius * 2) + lightRadius
            val position = Offset(x, y)

            // Check if position overlaps with existing lights
            val overlaps = _lights.any { existingLight ->
                val distance = (existingLight.position - position).getDistance()
                distance < (existingLight.radius + lightRadius + 20f)
            }

            if (!overlaps) {
                val color = theme.lightColors.random()
                _lights.add(Light(position = position, color = color, radius = lightRadius))
                break
            }
        }
    }

    fun onLightTapped(light: Light) {
        _lights.remove(light)

        val currentSettings = settings.value

        if (currentSettings.hapticEnabled) {
            hapticManager.performHapticFeedback(currentSettings.hapticIntensity)
        }

        if (currentSettings.soundEnabled) {
            soundManager.playTapSound()
        }

        particleManager.addParticleBurst(light.position, light.color)
    }

    fun updateSettings(newSettings: GameSettings) {
        viewModelScope.launch {
            settingsManager.updateSettings(newSettings)

            val theme = Themes.getTheme(newSettings.theme)
            if (newSettings.soundEnabled) {
                soundManager.playBackgroundSound(theme.soundType)
            } else {
                soundManager.stopBackgroundSound()
            }
        }
    }

    fun updateParallaxOffset(offset: Offset) {
        if (settings.value.parallaxEnabled) {
            parallaxOffset.value = offset
        } else {
            parallaxOffset.value = Offset.Zero
        }
    }

    override fun onCleared() {
        super.onCleared()
        stopGame()
        soundManager.release()
    }
}
