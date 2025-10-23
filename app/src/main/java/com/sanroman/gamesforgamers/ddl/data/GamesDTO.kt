package com.sanroman.gamesforgamers.ddl.data

import com.google.gson.annotations.SerializedName
import com.sanroman.gamesforgamers.ddl.models.Game
import com.sanroman.gamesforgamers.ddl.models.GameInfo

class GamesDTO(
    @SerializedName("id")
    val id: Int,
    @SerializedName("name")
    val name: String,
    @SerializedName("slug")
    val slug: String,
    @SerializedName("background_image")
    val image: String?,
    @SerializedName("released")
    val released: String?,
    @SerializedName("updated")
    val updated: String,
) {

    fun toGame(): Game {
        return Game(
            id = id,
            name = name,
            image = image,
            info = GameInfo(
                slug = slug,
                released = released,
                updated = updated,
            )
        )
    }
}