package com.example.notesapihiltroom.room

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase


@Database (entities = [Note::class] , version = 1)
abstract class DataBase : RoomDatabase(){

    abstract fun noteDao() : NoteDao

    companion object{

        @Volatile
        private var INSTANCE : DataBase? = null

        fun getInstance(context: Context) : DataBase{

            return INSTANCE ?: synchronized(this){

                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    DataBase::class.java,
                    "note_database"
                ).build()
                INSTANCE = instance
                instance

            }



        }

    }


}
