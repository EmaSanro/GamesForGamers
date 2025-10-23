package com.sanroman.gamesforgamers.ddl.models

import com.google.gson.annotations.SerializedName

class Game(
    @SerializedName("id")
    val id: Int,
    @SerializedName("name")
    val name: String,
    @SerializedName("background_image")
    val image: String?,
    @SerializedName("result")
    val info: GameInfo
) {

}