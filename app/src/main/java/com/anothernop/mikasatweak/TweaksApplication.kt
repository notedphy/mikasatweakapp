package com.anothernop.mikasatweak

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class TweaksApplication : Application() {
    override fun onCreate() {
        super.onCreate()
    }
}