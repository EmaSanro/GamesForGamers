package com.sanroman.gamesforgamers.ddl.models

import com.google.gson.annotations.SerializedName
import com.sanroman.gamesforgamers.ddl.data.GamesDTO

class ResultPlatform(
    @SerializedName("count")
    val count: Int,
    @SerializedName("next")
    val next: String?,
    @SerializedName("previous")
    val previous : String?,
    @SerializedName("results")
    val results : List<Platform>
) {
}