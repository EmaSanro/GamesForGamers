package com.sanroman.gamesforgamers.ddl.data

import com.sanroman.gamesforgamers.ddl.models.ResultGames
import com.sanroman.gamesforgamers.ddl.models.ResultPlatform
import com.sanroman.gamesforgamers.ddl.models.ResultStore
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface GamesAPI {


    @GET("platforms")
    suspend fun getPlatforms(
        @Query("key")
        key: String
    ): Response<ResultPlatform>

    @GET("stores")
    suspend fun getStores(
        @Query("key")
        key: String,
    ): Response<ResultStore>

    @GET("games")
    suspend fun getGames(
        @Query("key")
        key: String,
        @Query("page")
        page: Int,
        @Query("page_size")
        pageSize: Int
    ): Response<ResultGames>

    @GET("games")
    suspend fun getFilterGamesByPlatform(
        @Query("key")
        key: String,
        @Query("platforms")
        value: Int?,
        @Query("ordering")
        order: String?
    ): Response<ResultGames>
    @GET("games")
    suspend fun getFilterGamesByGenre(
        @Query("key")
        key: String,
        @Query("genres")
        value: String,
        @Query("ordering")
        order: String?
    ): Response<ResultGames>
    @GET("games")
    suspend fun getFilterGamesByStore(
        @Query("key")
        key: String,
        @Query("stores")
        value: Int?,
        @Query("ordering")
        order: String?
    ): Response<ResultGames>
    @GET("games")
    suspend fun getFilterGamesByDeveloper(
        @Query("key")
        key: String,
        @Query("developers")
        value: String,
        @Query("ordering")
        order: String?
    ): Response<ResultGames>
    @GET("games")
    suspend fun getGamesOrderByName(
        @Query("key")
        key: String,
        @Query("ordering")
        order: String?
    ): Response<ResultGames>
    @GET("games")
    suspend fun getGamesOrderByReleased(
        @Query("key")
        key: String,
        @Query("ordering")
        order: String?
    ): Response<ResultGames>
}