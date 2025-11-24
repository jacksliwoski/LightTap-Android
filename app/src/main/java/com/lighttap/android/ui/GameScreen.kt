package com.lighttap.android.ui

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.toSize
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import com.lighttap.android.model.Light
import com.lighttap.android.model.Themes
import com.lighttap.android.viewmodel.GameViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GameScreen(
    viewModel: GameViewModel,
    onSettingsClick: () -> Unit
) {
    val settings by viewModel.settings.collectAsState()
    val theme = Themes.getTheme(settings.theme)
    val lights = viewModel.lights
    val particles = viewModel.particleManager.particles
    val parallaxOffset by viewModel.parallaxOffset

    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current

    // Setup accelerometer for parallax effect
    DisposableEffect(settings.parallaxEnabled) {
        val sensorManager = context.getSystemService(Context.SENSOR_SERVICE) as SensorManager
        val accelerometer = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)

        val listener = object : SensorEventListener {
            override fun onSensorChanged(event: SensorEvent?) {
                if (event != null && settings.parallaxEnabled) {
                    val x = -event.values[0] * 2f
                    val y = event.values[1] * 2f
                    viewModel.updateParallaxOffset(Offset(x, y))
                }
            }

            override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}
        }

        if (settings.parallaxEnabled) {
            sensorManager.registerListener(
                listener,
                accelerometer,
                SensorManager.SENSOR_DELAY_GAME
            )
        }

        onDispose {
            sensorManager.unregisterListener(listener)
        }
    }

    // Handle lifecycle events
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            when (event) {
                Lifecycle.Event.ON_RESUME -> viewModel.startGame()
                Lifecycle.Event.ON_PAUSE -> viewModel.pauseGame()
                else -> {}
            }
        }

        lifecycleOwner.lifecycle.addObserver(observer)

        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
            viewModel.stopGame()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Light Tap", color = Color.White) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent
                ),
                actions = {
                    IconButton(onClick = onSettingsClick) {
                        Icon(
                            Icons.Default.Settings,
                            contentDescription = "Settings",
                            tint = Color.White
                        )
                    }
                }
            )
        },
        containerColor = Color.Transparent
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            Canvas(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        brush = Brush.verticalGradient(
                            colors = listOf(
                                theme.backgroundGradientStart,
                                theme.backgroundGradientEnd
                            )
                        )
                    )
                    .onSizeChanged { size ->
                        viewModel.setScreenSize(size.toSize())
                    }
                    .pointerInput(Unit) {
                        detectTapGestures { offset ->
                            lights.forEach { light ->
                                val distance = (light.position - offset).getDistance()
                                if (distance <= light.radius) {
                                    viewModel.onLightTapped(light)
                                }
                            }
                        }
                    }
            ) {
                // Draw lights
                lights.forEach { light ->
                    drawLight(light, parallaxOffset)
                }

                // Draw particles
                particles.forEach { particle ->
                    drawCircle(
                        color = particle.color.copy(alpha = particle.alpha),
                        radius = particle.size,
                        center = particle.position
                    )
                }
            }

            // Version badge
            Text(
                text = "v1.0-beta",
                color = Color.White.copy(alpha = 0.5f),
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(16.dp)
            )
        }
    }
}

private fun DrawScope.drawLight(light: Light, parallaxOffset: Offset) {
    val adjustedPosition = Offset(
        light.position.x + parallaxOffset.x,
        light.position.y + parallaxOffset.y
    )

    // Outer glow
    drawCircle(
        brush = Brush.radialGradient(
            colors = listOf(
                light.color.copy(alpha = 0.6f),
                light.color.copy(alpha = 0.2f),
                Color.Transparent
            ),
            center = adjustedPosition,
            radius = light.radius * 1.5f
        ),
        radius = light.radius * 1.5f,
        center = adjustedPosition
    )

    // Main light
    drawCircle(
        brush = Brush.radialGradient(
            colors = listOf(
                Color.White,
                light.color,
                light.color.copy(alpha = 0.8f)
            ),
            center = adjustedPosition,
            radius = light.radius
        ),
        radius = light.radius,
        center = adjustedPosition
    )
}
