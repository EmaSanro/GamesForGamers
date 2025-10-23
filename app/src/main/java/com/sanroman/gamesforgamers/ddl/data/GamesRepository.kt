package com.sanroman.gamesforgamers.ddl.data

import android.util.Log
import com.sanroman.gamesforgamers.ddl.models.Game
import javax.inject.Inject

class GamesRepository @Inject constructor (
    private val remoteDS : GamesRemoteDS
){

    suspend fun getGames(page: Int, page_size: Int): List<Game>? {
        return remoteDS.getGames(page, page_size)
    }

    suspend fun getFilterGamesByPlatform(value: String, order: String?): List<Game>? {
        return remoteDS.getFilterGamesByPlatform(value, order)
    }
    suspend fun getFilterGamesByGenre(value: String, order: String?): List<Game>? {
        return remoteDS.getFilterGamesByGenre(value, order)
    }
    suspend fun getFilterGamesByStore(value: String, order: String?): List<Game>? {
        return remoteDS.getFilterGamesByStore(value, order)
    }
    suspend fun getFilterGamesByDeveloper(value: String, order: String?): List<Game>? {
        return remoteDS.getFilterGamesByDeveloper(value, order)
    }

    suspend fun getGamesOrderByName(order: String?): List<Game>? {
        return remoteDS.getGamesOrderByName(order)
    }
    suspend fun getGamesOrderByReleased(order: String?): List<Game>? {
        return remoteDS.getGamesOrderByReleased(order)
    }
}