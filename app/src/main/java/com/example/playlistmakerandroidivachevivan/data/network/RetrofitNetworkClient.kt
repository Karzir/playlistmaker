package com.example.playlistmakerandroidivachevivan.data.network

import com.example.playlistmakerandroidivachevivan.data.NetworkClient
import com.example.playlistmakerandroidivachevivan.data.dto.BaseResponse
import com.example.playlistmakerandroidivachevivan.data.dto.TracksSearchResponse

class RetrofitNetworkClient : NetworkClient {
    override fun doRequest(dto: Any): BaseResponse {
        return TracksSearchResponse(listOf())
    }
}