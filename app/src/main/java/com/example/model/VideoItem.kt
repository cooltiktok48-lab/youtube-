package com.example.model

import androidx.compose.ui.graphics.Color

data class VideoItem(
    val id: String,
    val title: String,
    val channelName: String,
    val subscriberCount: String,
    val views: String,
    val timestamp: String,
    val thumbnailUrl: String,
    val videoUrl: String,
    val isShort: Boolean = false,
    val likes: String,
    val commentsCount: String,
    val ambientColors: List<Color> = listOf(Color(0xFFFF1744), Color(0xFF651FFF), Color(0xFF00E5FF))
)
