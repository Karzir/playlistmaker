package com.example.playlistmakerandroidivachevivan.domain.api

import com.example.playlistmakerandroidivachevivan.domain.model.Track

interface TracksRepository {
    fun searchTracks(expression: String): List<Track>
}