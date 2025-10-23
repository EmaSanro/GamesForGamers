package com.sanroman.gamesforgamers.ddl.models

import com.google.gson.annotations.SerializedName

class ResultStore(
    @SerializedName("count")
    val count: Int,
    @SerializedName("next")
    val next: String?,
    @SerializedName("previous")
    val previous : String?,
    @SerializedName("results")
    val results : List<Store>
) {
}