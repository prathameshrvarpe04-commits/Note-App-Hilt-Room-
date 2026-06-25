package com.example.notesapihiltroom.room

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface NoteDao {

    @Insert
    suspend fun insert(note: Note)

    @Query("Select * from notes order by timestamp")
    fun getAllNotes() :  Flow<List<Note>>

}