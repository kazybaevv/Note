package com.bek.note.ui.models

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName =  "notes_list")
data class NotesModel(

    val title: String,
    val desc: String,
){
    @PrimaryKey(autoGenerate = true)
    var id:Int = 0
}

