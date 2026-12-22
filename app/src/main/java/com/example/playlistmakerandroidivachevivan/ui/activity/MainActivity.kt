package com.example.playlistmakerandroidivachevivan.ui.activity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.rememberNavController
import com.example.playlistmakerandroidivachevivan.ui.navigation.PlaylistHost
import com.example.playlistmakerandroidivachevivan.ui.theme.PlaylistmakerandroidIvachevIvanTheme
import com.example.playlistmakerandroidivachevivan.ui.view_model.SearchViewModel
import org.koin.androidx.viewmodel.ext.android.viewModel

class MainActivity : ComponentActivity() {
    private val searchViewModel: SearchViewModel by viewModel()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PlaylistmakerandroidIvachevIvanTheme {
                val navController = rememberNavController()
                PlaylistHost(navController = navController, searchViewModel = searchViewModel)
            }
        }
    }
}
