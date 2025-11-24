package com.lighttap.android.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.lighttap.android.model.*
import com.lighttap.android.viewmodel.GameViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    viewModel: GameViewModel,
    onBackClick: () -> Unit
) {
    val settings by viewModel.settings.collectAsState()
    val theme = Themes.getTheme(settings.theme)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Settings", color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent
                )
            )
        },
        containerColor = Color.Transparent
    ) { padding ->
        Box(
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
                .padding(padding)
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Theme Selection
                item {
                    SettingsCard {
                        Column {
                            Text(
                                "Theme",
                                style = MaterialTheme.typography.titleMedium,
                                color = Color.White
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Themes.getAllThemes().forEach { gameTheme ->
                                ThemeOption(
                                    theme = gameTheme,
                                    selected = settings.theme == gameTheme.type,
                                    onClick = {
                                        viewModel.updateSettings(
                                            settings.copy(theme = gameTheme.type)
                                        )
                                    }
                                )
                            }
                        }
                    }
                }

                // Pace Selection
                item {
                    SettingsCard {
                        Column {
                            Text(
                                "Pace",
                                style = MaterialTheme.typography.titleMedium,
                                color = Color.White
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Pace.entries.forEach { pace ->
                                PaceOption(
                                    pace = pace,
                                    selected = settings.pace == pace,
                                    onClick = {
                                        viewModel.updateSettings(
                                            settings.copy(pace = pace)
                                        )
                                    }
                                )
                            }
                        }
                    }
                }

                // Haptic Feedback
                item {
                    SettingsCard {
                        Column {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    "Haptic Feedback",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = Color.White
                                )
                                Switch(
                                    checked = settings.hapticEnabled,
                                    onCheckedChange = { enabled ->
                                        viewModel.updateSettings(
                                            settings.copy(hapticEnabled = enabled)
                                        )
                                    },
                                    colors = SwitchDefaults.colors(
                                        checkedThumbColor = Color.White,
                                        checkedTrackColor = Color.White.copy(alpha = 0.5f)
                                    )
                                )
                            }

                            if (settings.hapticEnabled) {
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    "Intensity",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = Color.White.copy(alpha = 0.8f)
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                HapticIntensity.entries.forEach { intensity ->
                                    IntensityOption(
                                        intensity = intensity,
                                        selected = settings.hapticIntensity == intensity,
                                        onClick = {
                                            viewModel.updateSettings(
                                                settings.copy(hapticIntensity = intensity)
                                            )
                                        }
                                    )
                                }
                            }
                        }
                    }
                }

                // Sound
                item {
                    SettingsCard {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                "Sound",
                                style = MaterialTheme.typography.titleMedium,
                                color = Color.White
                            )
                            Switch(
                                checked = settings.soundEnabled,
                                onCheckedChange = { enabled ->
                                    viewModel.updateSettings(
                                        settings.copy(soundEnabled = enabled)
                                    )
                                },
                                colors = SwitchDefaults.colors(
                                    checkedThumbColor = Color.White,
                                    checkedTrackColor = Color.White.copy(alpha = 0.5f)
                                )
                            )
                        }
                    }
                }

                // Parallax Effect
                item {
                    SettingsCard {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                "Parallax Effect",
                                style = MaterialTheme.typography.titleMedium,
                                color = Color.White
                            )
                            Switch(
                                checked = settings.parallaxEnabled,
                                onCheckedChange = { enabled ->
                                    viewModel.updateSettings(
                                        settings.copy(parallaxEnabled = enabled)
                                    )
                                },
                                colors = SwitchDefaults.colors(
                                    checkedThumbColor = Color.White,
                                    checkedTrackColor = Color.White.copy(alpha = 0.5f)
                                )
                            )
                        }
                    }
                }

                // Info
                item {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            "Light Tap",
                            style = MaterialTheme.typography.titleLarge,
                            color = Color.White
                        )
                        Text(
                            "A therapeutic sensory game",
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.White.copy(alpha = 0.7f)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            "Version 1.0-beta",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.White.copy(alpha = 0.5f)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun SettingsCard(content: @Composable () -> Unit) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        color = Color.White.copy(alpha = 0.15f)
    ) {
        Box(modifier = Modifier.padding(16.dp)) {
            content()
        }
    }
}

@Composable
fun ThemeOption(theme: GameTheme, selected: Boolean, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        RadioButton(
            selected = selected,
            onClick = onClick,
            colors = RadioButtonDefaults.colors(
                selectedColor = Color.White,
                unselectedColor = Color.White.copy(alpha = 0.6f)
            )
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(theme.name, color = Color.White)
    }
}

@Composable
fun PaceOption(pace: Pace, selected: Boolean, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        RadioButton(
            selected = selected,
            onClick = onClick,
            colors = RadioButtonDefaults.colors(
                selectedColor = Color.White,
                unselectedColor = Color.White.copy(alpha = 0.6f)
            )
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(pace.displayName, color = Color.White)
    }
}

@Composable
fun IntensityOption(intensity: HapticIntensity, selected: Boolean, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        RadioButton(
            selected = selected,
            onClick = onClick,
            colors = RadioButtonDefaults.colors(
                selectedColor = Color.White,
                unselectedColor = Color.White.copy(alpha = 0.6f)
            )
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(intensity.displayName, color = Color.White)
    }
}
