package com.example.playlistmakerandroidivachevivan.ui.activity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.example.playlistmakerandroidivachevivan.ui.theme.PlaylistmakerandroidIvachevIvanTheme
import com.example.playlistmakerandroidivachevivan.ui.view_model.TrackViewModel

class TrackActivity : ComponentActivity() {
    private val viewModel by viewModels<TrackViewModel> {
        TrackViewModel.getViewModelFactory("123")
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PlaylistmakerandroidIvachevIvanTheme {
                viewModel
            }
        }
    }
}