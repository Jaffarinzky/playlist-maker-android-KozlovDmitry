package com.practicum.playlistmaker.data.network

import com.practicum.playlistmaker.data.NetworkClient
import com.practicum.playlistmaker.data.dto.TrackSearchResponse
import com.practicum.playlistmaker.data.dto.TracksSearchRequest
import com.practicum.playlistmaker.domain.api.TracksRepository
import com.practicum.playlistmaker.domain.model.Track
import kotlinx.coroutines.delay
import java.io.IOException
import java.util.Locale

class TracksRepositoryImpl(
    private val networkClient: NetworkClient
) : TracksRepository {
    override suspend fun searchTracksContains(expression: String): List<Track> {
        // Имитация сетевого запроса; реальные запросы появятся в следующих спринтах.
        delay(3_000)
        val response = networkClient.doRequest(TracksSearchRequest(expression))
        if (response.resultCode != SUCCESS_RESULT_CODE || response !is TrackSearchResponse) {
            throw IOException("Не удалось выполнить поиск треков")
        }

        return response.results
            .filter { track ->
                track.trackName.contains(expression, ignoreCase = true) ||
                    track.artistName.contains(expression, ignoreCase = true)
            }
            .map { trackDto ->
                val trackTimeSeconds = trackDto.trackTimeMillis / MILLIS_IN_SECOND
                val trackTime = "%02d:%02d".format(
                    Locale.US,
                    trackTimeSeconds / SECONDS_IN_MINUTE,
                    trackTimeSeconds % SECONDS_IN_MINUTE
                )

                Track(
                    id = trackDto.id,
                    trackName = trackDto.trackName,
                    artistName = trackDto.artistName,
                    trackTime = trackTime
                )
            }
    }

    private companion object {
        const val SUCCESS_RESULT_CODE = 200
        const val MILLIS_IN_SECOND = 1000
        const val SECONDS_IN_MINUTE = 60
    }
}
