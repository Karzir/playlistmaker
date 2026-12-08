package com.example.playlistmakerandroidivachevivan

import com.example.playlistmakerandroidivachevivan.data.network.RetrofitNetworkClient
import com.example.playlistmakerandroidivachevivan.data.network.TracksRepositoryImpl
import com.example.playlistmakerandroidivachevivan.domain.api.TrackSearchInteractor
import com.example.playlistmakerandroidivachevivan.domain.api.TracksRepository
import com.example.playlistmakerandroidivachevivan.domain.impl.TrackSearchInteractorImpl

object Creator {
    private fun getTracksRepository(): TracksRepository {
        return TracksRepositoryImpl(RetrofitNetworkClient())
    }

    fun provideTrackSearchInteractor(): TrackSearchInteractor {
        return TrackSearchInteractorImpl(getTracksRepository())
    }
}