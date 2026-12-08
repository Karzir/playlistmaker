package com.example.playlistmakerandroidivachevivan.data

import com.example.playlistmakerandroidivachevivan.data.dto.BaseResponse

interface NetworkClient {
    fun doRequest(dto: Any): BaseResponse
}