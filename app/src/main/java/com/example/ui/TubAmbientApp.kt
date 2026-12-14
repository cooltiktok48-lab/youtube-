package com.example.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Subscriptions
import androidx.compose.material.icons.filled.VideoLibrary
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ui.home.HomeScreen
import com.example.ui.settings.AmbientSettingsScreen
import com.example.ui.shorts.ShortsScreen
import com.example.viewmodel.TubAmbientViewModel

@Composable
fun TubAmbientApp(viewModel: TubAmbientViewModel) {
    val currentTab by viewModel.currentTab.collectAsStateWithLifecycle()
    val shortsList by viewModel.shortsList.collectAsStateWithLifecycle()
    val homeVideos by viewModel.homeVideos.collectAsStateWithLifecycle()
    val likedIds by viewModel.likedVideoIds.collectAsStateWithLifecycle()
    val ambientSettings by viewModel.ambientSettings.collectAsStateWithLifecycle()

    Row(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF121212))
    ) {
        // TV Navigation Rail on the left
        NavigationRail(
            containerColor = Color(0xFF1E1E1E),
            contentColor = Color.White,
            modifier = Modifier.width(96.dp)
        ) {
            Spacer(modifier = Modifier.height(24.dp))
            Row(
                modifier = Modifier.padding(horizontal = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.AutoAwesome,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(32.dp)
                )
            }
            Spacer(modifier = Modifier.height(32.dp))

            NavigationRailItem(
                selected = currentTab == 1,
                onClick = { viewModel.setTab(1) },
                icon = { Icon(Icons.Default.Home, contentDescription = "Home", modifier = Modifier.size(28.dp)) },
                label = { Text("Home", fontSize = 12.sp) },
                modifier = Modifier.testTag("nav_home")
            )
            Spacer(modifier = Modifier.height(16.dp))
            NavigationRailItem(
                selected = currentTab == 0,
                onClick = { viewModel.setTab(0) },
                icon = { Icon(Icons.Default.VideoLibrary, contentDescription = "Shorts", modifier = Modifier.size(28.dp)) },
                label = { Text("Shorts", fontSize = 12.sp) },
                modifier = Modifier.testTag("nav_shorts")
            )
            Spacer(modifier = Modifier.height(16.dp))
            NavigationRailItem(
                selected = currentTab == 2,
                onClick = { viewModel.setTab(2) },
                icon = { Icon(Icons.Default.Subscriptions, contentDescription = "Subs", modifier = Modifier.size(28.dp)) },
                label = { Text("Subs", fontSize = 12.sp) },
                modifier = Modifier.testTag("nav_subs")
            )
            Spacer(modifier = Modifier.height(16.dp))
            NavigationRailItem(
                selected = currentTab == 3,
                onClick = { viewModel.setTab(3) },
                icon = { Icon(Icons.Default.Settings, contentDescription = "Ambient", modifier = Modifier.size(28.dp)) },
                label = { Text("Ambient", fontSize = 12.sp) },
                modifier = Modifier.testTag("nav_ambient")
            )
        }

        // Main TV Content Area
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight()
        ) {
            when (currentTab) {
                0 -> ShortsScreen(
                    shorts = shortsList,
                    likedIds = likedIds,
                    onToggleLike = { viewModel.toggleLike(it) },
                    ambientSettings = ambientSettings
                )
                1 -> HomeScreen(
                    videos = homeVideos,
                    likedIds = likedIds,
                    onToggleLike = { viewModel.toggleLike(it) },
                    ambientSettings = ambientSettings,
                    onVideoClick = { video ->
                        viewModel.setTab(0)
                    }
                )
                2 -> Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(text = "TV Subscriptions", color = Color.White, style = MaterialTheme.typography.headlineMedium)
                }
                3 -> AmbientSettingsScreen(
                    settings = ambientSettings,
                    onUpdateSettings = { newSettings ->
                        viewModel.updateAmbientSettings(
                            isEnabled = newSettings.isEnabled,
                            intensity = newSettings.intensity,
                            blurRadius = newSettings.blurRadius,
                            depth3D = newSettings.depth3D
                        )
                    }
                )
            }
        }
    }
}
