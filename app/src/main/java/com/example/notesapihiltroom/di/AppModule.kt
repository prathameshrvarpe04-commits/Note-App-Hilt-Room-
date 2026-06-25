package com.example.notesapihiltroom.di

import android.content.Context
import com.example.notesapihiltroom.room.DataBase
import com.example.notesapihiltroom.room.NoteDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Provides
    @Singleton
    fun provideDataBase(@ApplicationContext context: Context ): DataBase{
        return DataBase.getInstance(context)
    }

    @Provides
    @Singleton
    fun provideNoteDao(dataBase: DataBase): NoteDao {
        return dataBase.noteDao()
    }
}