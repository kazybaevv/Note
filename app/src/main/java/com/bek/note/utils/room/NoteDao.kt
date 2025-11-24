package com.bek.note.utils.room

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.bek.note.ui.models.NotesModel

@Dao
interface NoteDao {
    @Query("SELECT * FROM notes_list")
    fun getAllNotes(): List<NotesModel>
    @Insert
    fun addNote(notesModel: NotesModel)
}