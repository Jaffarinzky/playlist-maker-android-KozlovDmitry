package com.practicum.playlistmaker.ui.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.practicum.playlistmaker.domain.api.TracksRepository
import com.practicum.playlistmaker.domain.model.Track
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class SearchViewModel(
    private val trackRepository: TracksRepository
) : ViewModel() {
    private val _searchScreenState = MutableStateFlow<SearchState>(SearchState.Initial)
    val searchScreenState = _searchScreenState.asStateFlow()

    private var searchJob: Job? = null
    var selectedTrack: Track? = null
        private set

    fun searchTracks(query: String) {
        val expression = query.trim()
        if (expression.isEmpty()) {
            clearSearch()
            return
        }

        searchJob?.cancel()
        searchJob = viewModelScope.launch {
            _searchScreenState.value = SearchState.Searching
            try {
                val result = trackRepository.searchTracksContains(expression)
                _searchScreenState.value = if (result.isNotEmpty()) {
                    SearchState.Success(result)
                } else {
                    SearchState.Fail("Ничего не найдено")
                }
            } catch (exception: CancellationException) {
                throw exception
            } catch (exception: Exception) {
                _searchScreenState.value = SearchState.Fail(
                    "Ошибка при поиске: ${exception.message.orEmpty()}"
                )
            }
        }
    }

    fun clearSearch() {
        searchJob?.cancel()
        _searchScreenState.value = SearchState.Initial
        selectedTrack = null
    }

    fun selectTrack(track: Track) {
        selectedTrack = track
    }
}
