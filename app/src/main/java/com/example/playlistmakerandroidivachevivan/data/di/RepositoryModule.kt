package com.example.playlistmakerandroidivachevivan.data.di

import com.example.playlistmakerandroidivachevivan.data.NetworkClient
import com.example.playlistmakerandroidivachevivan.data.network.RetrofitNetworkClient
import com.example.playlistmakerandroidivachevivan.data.network.TracksRepositoryImpl
import com.example.playlistmakerandroidivachevivan.domain.api.TracksRepository
import org.koin.dsl.module

val repositoryModule = module {
    factory<NetworkClient> { RetrofitNetworkClient(TracksRepositoryImpl.localTracks) }
    factory<TracksRepository> { TracksRepositoryImpl(get()) }
}