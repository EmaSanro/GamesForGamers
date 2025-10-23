package com.sanroman.gamesforgamers.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sanroman.gamesforgamers.ddl.data.GamesRepository
import com.sanroman.gamesforgamers.ddl.models.Game
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class GamesViewModel @Inject constructor(
    private val GamesRepository: GamesRepository
) : ViewModel() {

    private val _loading = MutableStateFlow(false)
    val loading = _loading.asStateFlow()

    private val _error = MutableStateFlow(false)
    val error = _error.asStateFlow()

    private val _games = MutableStateFlow<List<Game>?>(null)
    val games = _games.asStateFlow()

    fun getNumberOfGamesAndPages(page : Int, page_size: Int) {
        viewModelScope.launch {
            _loading.value = true
            _error.value = false
            _games.value = null

            val games = GamesRepository.getGames(page, page_size)
            games?.size

            _loading.value = false
            _games.value = games
            _error.value = games == null
        }
    }

    fun getGamesFilterByPlatform(value: String, order: String?) {
        viewModelScope.launch {
            _loading.value = true
            _error.value = false
            _games.value = null

            val games = GamesRepository.getFilterGamesByPlatform(value, order)

            _loading.value = false
            _games.value = games
            _error.value = games == null
        }
    }
    fun getGamesFilterByGenre(value: String, order: String?) {
        viewModelScope.launch {
            _loading.value = true
            _error.value = false
            _games.value = null

            val games = GamesRepository.getFilterGamesByGenre(value, order)

            _loading.value = false
            _games.value = games
            _error.value = games == null
        }
    }
    fun getGamesFilterByStore(value: String, order: String?) {
        viewModelScope.launch {
            _loading.value = true
            _error.value = false
            _games.value = null

            val games = GamesRepository.getFilterGamesByStore(value, order)

            _loading.value = false
            _games.value = games
            _error.value = games == null
        }
    }
    fun getGamesFilterByDeveloper(value: String, order: String?) {
        viewModelScope.launch {
            _loading.value = true
            _error.value = false
            _games.value = null

            val games = GamesRepository.getFilterGamesByDeveloper(value, order)

            _loading.value = false
            _games.value = games
            _error.value = games == null
        }
    }

    fun getGamesOrderByName(order: String?) {
        viewModelScope.launch {
            _loading.value = true
            _error.value = false
            _games.value = null

            val games = GamesRepository.getGamesOrderByName(order)

            _loading.value = false
            _games.value = games
            _error.value = games == null
        }
    }

    fun getGamesOrderByReleased(order: String?) {
        viewModelScope.launch {
            _loading.value = true
            _error.value = false
            _games.value = null

            val games = GamesRepository.getGamesOrderByReleased(order)

            _loading.value = false
            _games.value = games
            _error.value = games == null
        }
    }
}