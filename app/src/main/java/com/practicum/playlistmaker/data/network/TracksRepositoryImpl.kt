package com.practicum.playlistmaker.data.network

import com.practicum.playlistmaker.data.NetworkClient
import com.practicum.playlistmaker.data.dto.TrackDto
import com.practicum.playlistmaker.domain.api.TracksRepository
import com.practicum.playlistmaker.domain.model.Track
import kotlinx.coroutines.delay
import java.util.Locale

class TracksRepositoryImpl(
    @Suppress("unused")
    private val networkClient: NetworkClient
) : TracksRepository {
    private val tracksDto = listOf(
        TrackDto(1, "Yesterday (Remastered 2009)", "The Beatles", 125000L),
        TrackDto(2, "Here Comes The Sun (Remastered 2009)", "The Beatles", 187000L),
        TrackDto(3, "No Reply", "The Beatles", 152000L),
        TrackDto(4, "Let It Be", "The Beatles", 243000L),
        TrackDto(5, "Girl", "The Beatles", 138000L),
        TrackDto(6, "Michelle", "The Beatles", 167000L),
        TrackDto(7, "Eleanor Rigby", "The Beatles", 198000L),
        TrackDto(8, "Come Together", "The Beatles", 259000L)
    )

    override suspend fun searchTracksContains(expression: String): List<Track> {
        // Поиск пока имитирует ответ сервера; сетевой клиент подключим в соответствующем уроке.
        delay(3_000)
        return tracksDto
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
        const val MILLIS_IN_SECOND = 1000
        const val SECONDS_IN_MINUTE = 60
    }
}
