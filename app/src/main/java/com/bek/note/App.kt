package com.bek.note

import android.app.Application
import com.bek.note.utils.Preference

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        val sharedPreferences = Preference()
        sharedPreferences.unit(this)
    }
}