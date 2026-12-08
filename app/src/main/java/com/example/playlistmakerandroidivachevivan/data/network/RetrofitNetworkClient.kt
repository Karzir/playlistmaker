package com.example.playlistmakerandroidivachevivan.data.network

import com.example.playlistmakerandroidivachevivan.data.NetworkClient
import com.example.playlistmakerandroidivachevivan.data.dto.BaseResponse
import com.example.playlistmakerandroidivachevivan.data.dto.TrackDto
import com.example.playlistmakerandroidivachevivan.data.dto.TracksSearchRequest
import com.example.playlistmakerandroidivachevivan.data.dto.TracksSearchResponse

class RetrofitNetworkClient(private val tracks: List<TrackDto>) : NetworkClient {
    override fun doRequest(dto: Any): BaseResponse {
        return when (dto) {
            is TracksSearchRequest -> TracksSearchResponse(tracks)
            else -> BaseResponse(400)
        }
    }
}