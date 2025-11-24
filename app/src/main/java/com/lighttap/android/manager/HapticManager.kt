package com.lighttap.android.manager

import android.content.Context
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import com.lighttap.android.model.HapticIntensity

class HapticManager(private val context: Context) {

    private val vibrator: Vibrator by lazy {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            val vibratorManager = context.getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as VibratorManager
            vibratorManager.defaultVibrator
        } else {
            @Suppress("DEPRECATION")
            context.getSystemService(Context.VIBRATOR_SERVICE) as Vibrator
        }
    }

    fun performHapticFeedback(intensity: HapticIntensity) {
        if (!vibrator.hasVibrator()) return

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val effect = when (intensity) {
                HapticIntensity.LIGHT -> VibrationEffect.createOneShot(25, 80)
                HapticIntensity.MEDIUM -> VibrationEffect.createOneShot(50, 128)
                HapticIntensity.STRONG -> VibrationEffect.createOneShot(75, 255)
            }
            vibrator.vibrate(effect)
        } else {
            @Suppress("DEPRECATION")
            val duration = when (intensity) {
                HapticIntensity.LIGHT -> 25L
                HapticIntensity.MEDIUM -> 50L
                HapticIntensity.STRONG -> 75L
            }
            vibrator.vibrate(duration)
        }
    }

    fun cancel() {
        vibrator.cancel()
    }
}
