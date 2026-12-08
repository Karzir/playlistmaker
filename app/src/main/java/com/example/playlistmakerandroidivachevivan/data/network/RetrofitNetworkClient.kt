package com.example.playlistmakerandroidivachevivan.data.network

import com.example.playlistmakerandroidivachevivan.data.NetworkClient
import com.example.playlistmakerandroidivachevivan.data.dto.BaseResponse
import com.example.playlistmakerandroidivachevivan.data.dto.TracksSearchRequest
import com.example.playlistmakerandroidivachevivan.data.dto.TracksSearchResponse
import com.example.playlistmakerandroidivachevivan.data.local.Storage

class RetrofitNetworkClient(private val storage: Storage) : NetworkClient {
    override fun doRequest(dto: Any): BaseResponse {
        return when (dto) {
            is TracksSearchRequest -> TracksSearchResponse(storage.tracksDto)
            else -> BaseResponse(400)
        }
    }
}
