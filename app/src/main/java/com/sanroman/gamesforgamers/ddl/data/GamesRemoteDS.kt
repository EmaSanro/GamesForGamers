package com.sanroman.gamesforgamers.ddl.data

import com.sanroman.gamesforgamers.ddl.models.Game
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class GamesRemoteDS @Inject constructor(
    private val GamesAPI: GamesAPI
) {
    private val API_KEY = "e4d845dc70764f8fb335280cf5c8eff7"

    suspend fun getGames(page: Int, page_size: Int): List<Game>? {
        return withContext(Dispatchers.IO) {
            try {

                val response = GamesAPI.getGames(API_KEY, page, page_size)

                val games = response.body()?.results?.map { it.toGame() }

                return@withContext games
            } catch (e: Exception) {
                e.printStackTrace()
                return@withContext null
            }
        }
    }

    suspend fun getFilterGamesByPlatform(value: String, order: String?): List<Game>? {
        return withContext(Dispatchers.IO) {
            try {
                val platforms = GamesAPI.getPlatforms(API_KEY)
                val id = platforms.body()?.results?.first({ it.slug.contains(value)})
                val response = GamesAPI.getFilterGamesByPlatform(API_KEY, id?.id, order)

                val games = response.body()?.results?.map { it.toGame() }

                return@withContext games
            } catch (e: Exception) {
                e.printStackTrace()
                return@withContext null
            }
        }
    }
    suspend fun getFilterGamesByGenre(value: String, order: String?): List<Game>? {
        return withContext(Dispatchers.IO) {
            try {

                val response = GamesAPI.getFilterGamesByGenre(API_KEY, value, order)

                val games = response.body()?.results?.map { it.toGame() }

                return@withContext games
            } catch (e: Exception) {
                e.printStackTrace()
                return@withContext null
            }
        }
    }
    suspend fun getFilterGamesByStore(value: String, order: String?): List<Game>? {
        return withContext(Dispatchers.IO) {
            try {

                val stores = GamesAPI.getStores(API_KEY)
                val id = stores.body()?.results?.first({ it.slug.contains(value) })
                val response = GamesAPI.getFilterGamesByStore(API_KEY, id?.id, order)

                val games = response.body()?.results?.map { it.toGame() }

                return@withContext games
            } catch (e: Exception) {
                e.printStackTrace()
                return@withContext null
            }
        }
    }
    suspend fun getFilterGamesByDeveloper(value: String, order: String?): List<Game>? {
        return withContext(Dispatchers.IO) {
            try {

                val response = GamesAPI.getFilterGamesByDeveloper(API_KEY, value, order)

                val games = response.body()?.results?.map { it.toGame() }

                return@withContext games
            } catch (e: Exception) {
                e.printStackTrace()
                return@withContext null
            }
        }
    }

    suspend fun getGamesOrderByName(order: String?): List<Game>? {
        return withContext(Dispatchers.IO) {
            try {

                val response = GamesAPI.getGamesOrderByName(API_KEY, order)

                val games = response.body()?.results?.map { it.toGame() }

                return@withContext games
            } catch (e: Exception) {
                e.printStackTrace()
                return@withContext null
            }
        }
    }

    suspend fun getGamesOrderByReleased(order: String?): List<Game>? {
        return withContext(Dispatchers.IO) {
            try {

                val response = GamesAPI.getGamesOrderByReleased(API_KEY, order)

                val games = response.body()?.results?.map { it.toGame() }

                return@withContext games
            } catch (e: Exception) {
                e.printStackTrace()
                return@withContext null
            }
        }
    }
}