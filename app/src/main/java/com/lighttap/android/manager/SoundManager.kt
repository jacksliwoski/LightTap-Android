package com.lighttap.android.manager

import android.content.Context
import android.media.MediaPlayer
import com.lighttap.android.R
import com.lighttap.android.model.SoundType

class SoundManager(private val context: Context) {

    private var backgroundPlayer: MediaPlayer? = null
    private var tapPlayer: MediaPlayer? = null

    fun playBackgroundSound(soundType: SoundType) {
        stopBackgroundSound()

        if (soundType == SoundType.NONE) return

        val resourceId = when (soundType) {
            SoundType.WIND -> R.raw.wind_ambient
            SoundType.OCEAN -> R.raw.ocean_ambient
            SoundType.FOREST -> R.raw.forest_ambient
            SoundType.NONE -> return
        }

        try {
            backgroundPlayer = MediaPlayer.create(context, resourceId)?.apply {
                isLooping = true
                setVolume(0.3f, 0.3f)
                start()
            }
        } catch (e: Exception) {
            // If sound file not found, silently continue
        }
    }

    fun playTapSound() {
        try {
            tapPlayer?.release()
            tapPlayer = MediaPlayer.create(context, R.raw.tap_sound)?.apply {
                setVolume(0.5f, 0.5f)
                setOnCompletionListener { mp ->
                    mp.release()
                }
                start()
            }
        } catch (e: Exception) {
            // If sound file not found, silently continue
        }
    }

    fun stopBackgroundSound() {
        backgroundPlayer?.apply {
            if (isPlaying) {
                stop()
            }
            release()
        }
        backgroundPlayer = null
    }

    fun pause() {
        backgroundPlayer?.pause()
    }

    fun resume() {
        backgroundPlayer?.start()
    }

    fun release() {
        stopBackgroundSound()
        tapPlayer?.release()
        tapPlayer = null
    }
}
