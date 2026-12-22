package com.example.playlistmakerandroidivachevivan.ui.view_model

import com.example.playlistmakerandroidivachevivan.domain.model.Track

sealed interface SearchState {
    data object Initial : SearchState
    data object Searching : SearchState
    data class Success(val foundList: List<Track>) : SearchState
    data object Fail : SearchState
}