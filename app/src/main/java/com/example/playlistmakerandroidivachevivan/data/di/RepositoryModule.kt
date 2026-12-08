package com.example.playlistmakerandroidivachevivan.data.di

import com.example.playlistmakerandroidivachevivan.data.NetworkClient
import com.example.playlistmakerandroidivachevivan.data.local.Storage
import com.example.playlistmakerandroidivachevivan.data.network.RetrofitNetworkClient
import com.example.playlistmakerandroidivachevivan.data.network.TracksRepositoryImpl
import com.example.playlistmakerandroidivachevivan.domain.api.TracksRepository
import org.koin.dsl.module

val repositoryModule = module {
    factory { Storage() }
    factory<NetworkClient> { RetrofitNetworkClient(get()) }
    factory<TracksRepository> { TracksRepositoryImpl(get()) }
}
