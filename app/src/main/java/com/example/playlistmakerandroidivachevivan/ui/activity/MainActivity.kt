package com.example.playlistmakerandroidivachevivan.ui.activity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.rememberNavController
import com.example.playlistmakerandroidivachevivan.PlaylistHost
import com.example.playlistmakerandroidivachevivan.ui.theme.PlaylistmakerandroidIvachevIvanTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PlaylistmakerandroidIvachevIvanTheme {
                val navController = rememberNavController()
                PlaylistHost(navController = navController)
            }
        }
    }
}