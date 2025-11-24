package com.lighttap.android.manager

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import com.lighttap.android.model.Particle

class ParticleManager {
    private val _particles = mutableStateListOf<Particle>()
    val particles: List<Particle> get() = _particles

    fun addParticleBurst(position: Offset, color: Color, count: Int = 12) {
        val newParticles = Particle.createBurst(position, color, count)
        _particles.addAll(newParticles)
    }

    fun update(deltaTime: Long) {
        // Update all particles
        _particles.replaceAll { it.update(deltaTime) }

        // Remove dead particles
        _particles.removeAll { !it.isAlive() }
    }

    fun clear() {
        _particles.clear()
    }
}
