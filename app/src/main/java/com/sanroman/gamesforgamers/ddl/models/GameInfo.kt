package com.sanroman.gamesforgamers.ddl.models

import com.google.gson.annotations.SerializedName

class GameInfo(
    @SerializedName("slug")
    val slug: String,
    @SerializedName("released")
    val released: String?,
    @SerializedName("updated")
    val updated: String,
)