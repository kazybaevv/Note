package com.bek.note.utils.room

import androidx.room.Database
import androidx.room.RoomDatabase
import com.bek.note.ui.models.NotesModel

@Database(entities = [NotesModel::class], version = 1)
abstract class AppDataBase : RoomDatabase() {

    abstract fun dao(): NoteDao
}