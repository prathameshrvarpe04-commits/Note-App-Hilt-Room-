package com.example.notesapihiltroom.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.notesapihiltroom.room.Note
import com.example.notesapihiltroom.viewModal.NotesViewModal

@Composable
fun NotesScreen(notesViewModal: NotesViewModal = hiltViewModel()){

    val note by notesViewModal.allNotes.collectAsState(emptyList())

    var title by remember { mutableStateOf("") }
    var content by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp)) {

        TextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Title") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(16.dp))

        TextField(
            value = content,
            onValueChange = { content = it },
            label = { Text("Content") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(16.dp))


        Button(onClick = {notesViewModal.insertNote(
            Note(0,title = title, content = content, timestamp = System.currentTimeMillis().toString())
        )

            title = " "
            content = " "
        }, modifier = Modifier.fillMaxWidth())
        {
            Text(text = "Add Button")
        }

        Spacer(Modifier.height(16.dp))

        LazyColumn() {
            items(note){note->
                NotesItem(note)
            }
        }

    }

}