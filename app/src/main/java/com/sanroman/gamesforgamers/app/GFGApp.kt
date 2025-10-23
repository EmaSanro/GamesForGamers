package com.sanroman.gamesforgamers.app

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class GFGApp: Application() {
    override fun onCreate() {
        super.onCreate()
    }
}