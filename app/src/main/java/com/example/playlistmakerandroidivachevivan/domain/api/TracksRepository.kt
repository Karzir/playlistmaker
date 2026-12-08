package com.example.playlistmakerandroidivachevivan.domain.api

import com.example.playlistmakerandroidivachevivan.domain.model.Track

interface TracksRepository {
    suspend fun searchTracksContains(expression: String): List<Track>
}