package com.lighttap.android.model

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import java.util.UUID

data class Light(
    val id: String = UUID.randomUUID().toString(),
    val position: Offset,
    val color: Color,
    val radius: Float = 40f,
    val createdAt: Long = System.currentTimeMillis()
)
