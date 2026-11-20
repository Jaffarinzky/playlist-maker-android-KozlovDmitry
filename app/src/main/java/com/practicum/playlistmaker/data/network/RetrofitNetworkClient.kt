package com.practicum.playlistmaker.data.network

import com.practicum.playlistmaker.data.NetworkClient
import com.practicum.playlistmaker.data.dto.BaseResponse
import com.practicum.playlistmaker.data.dto.TrackSearchResponse
import com.practicum.playlistmaker.data.dto.TracksSearchRequest

class RetrofitNetworkClient(
    private val storage: Storage
) : NetworkClient {
    override fun doRequest(dto: Any): BaseResponse {
        return if (dto is TracksSearchRequest) {
            TrackSearchResponse(storage.getTracks()).apply { resultCode = SUCCESS_RESULT_CODE }
        } else {
            BaseResponse().apply { resultCode = ERROR_RESULT_CODE }
        }
    }

    private companion object {
        const val SUCCESS_RESULT_CODE = 200
        const val ERROR_RESULT_CODE = 400
    }
}
