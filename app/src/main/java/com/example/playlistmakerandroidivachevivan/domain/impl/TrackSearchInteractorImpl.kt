package com.example.playlistmakerandroidivachevivan.domain.impl

import com.example.playlistmakerandroidivachevivan.domain.api.TrackSearchInteractor
import com.example.playlistmakerandroidivachevivan.domain.api.TracksRepository
import com.example.playlistmakerandroidivachevivan.domain.model.Track

class TrackSearchInteractorImpl(
    private val repository: TracksRepository
) : TrackSearchInteractor {

    override fun searchTracks(expression: String): List<Track> {
        return repository.searchTracks(expression)
    }
}