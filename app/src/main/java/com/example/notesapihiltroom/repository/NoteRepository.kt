package com.example.notesapihiltroom.repository

import com.example.notesapihiltroom.room.Note
import com.example.notesapihiltroom.room.NoteDao
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class NoteRepository @Inject constructor(private val noteDao: NoteDao){

    suspend fun insertNote(note: Note){
        return noteDao.insert(note)
    }

    val allNotesinDB : Flow<List<Note>> = noteDao.getAllNotes()

}