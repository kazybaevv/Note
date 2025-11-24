package com.bek.note.ui

import android.app.Application
import androidx.room.Room
import com.bek.note.utils.Preference
import com.bek.note.utils.room.AppDataBase

class App : Application() {

    companion object {
        lateinit var db: AppDataBase
    }

    override fun onCreate() {
        super.onCreate()
        db = Room.databaseBuilder(applicationContext, AppDataBase::class.java, "notes_data")
            .allowMainThreadQueries().build()
        val sharedPreferences = Preference()
        sharedPreferences.unit(this)
    }
}