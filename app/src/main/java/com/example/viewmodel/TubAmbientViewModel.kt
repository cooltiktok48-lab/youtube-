package com.example.viewmodel

import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import com.example.model.VideoItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class AmbientSettings(
    val isEnabled: Boolean = true,
    val intensity: Float = 0.85f, // 0.0 to 1.0
    val blurRadius: Float = 48f, // dp
    val depth3D: Float = 12f, // dp elevation / 3D tilt effect
    val colorAdaptationSpeed: Float = 0.5f
)

class TubAmbientViewModel : ViewModel() {
    private val _ambientSettings = MutableStateFlow(AmbientSettings())
    val ambientSettings: StateFlow<AmbientSettings> = _ambientSettings.asStateFlow()

    private val _currentTab = MutableStateFlow(0) // 0: Shorts, 1: Home, 2: Subscriptions, 3: Settings
    val currentTab: StateFlow<Int> = _currentTab.asStateFlow()

    private val _likedVideoIds = MutableStateFlow(setOf<String>())
    val likedVideoIds: StateFlow<Set<String>> = _likedVideoIds.asStateFlow()

    private val _shortsList = MutableStateFlow(
        listOf(
            VideoItem(
                id = "s1",
                title = "Iron Man 4K Repulsor Beam Cinematic Ambient Glow ⚡",
                channelName = "Marvel Cinematic FX",
                subscriberCount = "24.5M",
                views = "4.2M views",
                timestamp = "2 days ago",
                thumbnailUrl = "https://images.unsplash.com/photo-1635863138275-d9b33297680b?w=800",
                videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ForBiggerBlazes.mp4",
                isShort = true,
                likes = "542K",
                commentsCount = "12.4K",
                ambientColors = listOf(Color(0xFFFF1744), Color(0xFFFF9100), Color(0xFF304FFE))
            ),
            VideoItem(
                id = "s2",
                title = "Cyberpunk Neon City Night Drive - Ambient LED Glow 🚗✨",
                channelName = "NeonVibes 4K",
                subscriberCount = "3.1M",
                views = "890K views",
                timestamp = "5 hours ago",
                thumbnailUrl = "https://images.unsplash.com/photo-1518709268805-4e9042af9f23?w=800",
                videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ForBiggerEscapes.mp4",
                isShort = true,
                likes = "128K",
                commentsCount = "3.1K",
                ambientColors = listOf(Color(0xFF00E5FF), Color(0xFFD500F9), Color(0xFF651FFF))
            ),
            VideoItem(
                id = "s3",
                title = "Cosmic Nebula Deep Space 3D Lighting Effect 🌌",
                channelName = "Astronomy HD",
                subscriberCount = "12.8M",
                views = "2.1M views",
                timestamp = "1 week ago",
                thumbnailUrl = "https://images.unsplash.com/photo-1506703719100-a0f3a48c0f86?w=800",
                videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ForBiggerFun.mp4",
                isShort = true,
                likes = "310K",
                commentsCount = "8.5K",
                ambientColors = listOf(Color(0xFF651FFF), Color(0xFF00E676), Color(0xFFFFEA00))
            ),
            VideoItem(
                id = "s4",
                title = "Lava Volcano Glowing Ember Ambient FX 🔥",
                channelName = "Nature Symphony",
                subscriberCount = "8.9M",
                views = "1.5M views",
                timestamp = "3 days ago",
                thumbnailUrl = "https://images.unsplash.com/photo-1508739773434-c26b3d09e071?w=800",
                videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ForBiggerJoyrides.mp4",
                isShort = true,
                likes = "215K",
                commentsCount = "4.9K",
                ambientColors = listOf(Color(0xFFFF3D00), Color(0xFFFFEA00), Color(0xFFB71C1C))
            )
        )
    )
    val shortsList: StateFlow<List<VideoItem>> = _shortsList.asStateFlow()

    private val _homeVideos = MutableStateFlow(
        listOf(
            VideoItem(
                id = "v1",
                title = "Advanced 3D Ambient Lighting Display Setup Tutorial 2026",
                channelName = "TechVibe Studio",
                subscriberCount = "1.2M",
                views = "320K views",
                timestamp = "1 day ago",
                thumbnailUrl = "https://images.unsplash.com/photo-1550745165-9bc0b252726f?w=800",
                videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/TearsOfSteel.mp4",
                isShort = false,
                likes = "45K",
                commentsCount = "1.8K",
                ambientColors = listOf(Color(0xFF2979FF), Color(0xFF00E5FF), Color(0xFF7C4DFF))
            ),
            VideoItem(
                id = "v2",
                title = "Cinematic Color Grading & Ambient Glow Masterclass",
                channelName = "FilmSchool Pro",
                subscriberCount = "4.5M",
                views = "950K views",
                timestamp = "4 days ago",
                thumbnailUrl = "https://images.unsplash.com/photo-1574717024653-61fd2cf4d44d?w=800",
                videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/Sintel.mp4",
                isShort = false,
                likes = "89K",
                commentsCount = "3.4K",
                ambientColors = listOf(Color(0xFFFF9100), Color(0xFFFF1744), Color(0xFF651FFF))
            ),
            VideoItem(
                id = "v3",
                title = "Relaxing Lofi Beats to Code/Study with Ambient Glow",
                channelName = "Lofi Radio 24/7",
                subscriberCount = "15.2M",
                views = "18M views",
                timestamp = "Streaming live",
                thumbnailUrl = "https://images.unsplash.com/photo-1514525253161-7a46d19cd819?w=800",
                videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ElephantsDream.mp4",
                isShort = false,
                likes = "1.2M",
                commentsCount = "45K",
                ambientColors = listOf(Color(0xFF9C27B0), Color(0xFF00BCD4), Color(0xFFE91E63))
            )
        )
    )
    val homeVideos: StateFlow<List<VideoItem>> = _homeVideos.asStateFlow()

    fun setTab(index: Int) {
        _currentTab.update { index }
    }

    fun toggleLike(videoId: String) {
        _likedVideoIds.update { current ->
            if (current.contains(videoId)) current - videoId else current + videoId
        }
    }

    fun updateAmbientSettings(
        isEnabled: Boolean = _ambientSettings.value.isEnabled,
        intensity: Float = _ambientSettings.value.intensity,
        blurRadius: Float = _ambientSettings.value.blurRadius,
        depth3D: Float = _ambientSettings.value.depth3D
    ) {
        _ambientSettings.update {
            it.copy(
                isEnabled = isEnabled,
                intensity = intensity,
                blurRadius = blurRadius,
                depth3D = depth3D
            )
        }
    }
}
