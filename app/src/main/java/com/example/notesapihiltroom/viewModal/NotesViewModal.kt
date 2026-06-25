package com.example.notesapihiltroom.viewModal

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.notesapihiltroom.repository.NoteRepository
import com.example.notesapihiltroom.room.Note
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

@HiltViewModel
class NotesViewModal  @Inject constructor( private val repository: NoteRepository):
    ViewModel()  {

        val allNotes : Flow<List<Note>> = repository.allNotesinDB

    fun insertNote(note: Note) = viewModelScope.launch {
        repository.insertNote(note  )
    }

}