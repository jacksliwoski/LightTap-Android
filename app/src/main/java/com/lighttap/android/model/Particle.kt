package com.lighttap.android.model

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import kotlin.random.Random

data class Particle(
    val position: Offset,
    val velocity: Offset,
    val color: Color,
    val alpha: Float,
    val size: Float,
    val createdAt: Long = System.currentTimeMillis(),
    val lifespan: Long = 1000L
) {
    fun update(deltaTime: Long): Particle {
        val age = System.currentTimeMillis() - createdAt
        val lifeFraction = age.toFloat() / lifespan.toFloat()

        return copy(
            position = Offset(
                position.x + velocity.x * deltaTime / 16f,
                position.y + velocity.y * deltaTime / 16f
            ),
            alpha = (1f - lifeFraction).coerceIn(0f, 1f)
        )
    }

    fun isAlive(): Boolean {
        return System.currentTimeMillis() - createdAt < lifespan
    }

    companion object {
        fun createBurst(center: Offset, color: Color, count: Int = 12): List<Particle> {
            return List(count) {
                val angle = (360f / count) * it
                val speed = Random.nextFloat() * 3f + 2f
                val velocity = Offset(
                    x = speed * kotlin.math.cos(Math.toRadians(angle.toDouble())).toFloat(),
                    y = speed * kotlin.math.sin(Math.toRadians(angle.toDouble())).toFloat()
                )

                Particle(
                    position = center,
                    velocity = velocity,
                    color = color,
                    alpha = 1f,
                    size = Random.nextFloat() * 6f + 4f,
                    lifespan = Random.nextLong(800, 1200)
                )
            }
        }
    }
}
