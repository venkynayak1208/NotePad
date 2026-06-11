package com.venkatesh0077.notepad.di

import android.app.Application
import androidx.room.Room
import com.venkatesh0077.notepad.data.local.NoteDao
import com.venkatesh0077.notepad.data.local.NoteDatabase
import com.venkatesh0077.notepad.data.respository.NoteRepositoryImpl
import com.venkatesh0077.notepad.domain.repository.NoteRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import jakarta.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideDatabase(app: Application): NoteDatabase =
        Room.databaseBuilder(app, NoteDatabase::class.java, NoteDatabase.DATABASE_NAME)
            .fallbackToDestructiveMigration(false)
            .build()

    @Provides
    @Singleton
    fun provideDao(db: NoteDatabase): NoteDao = db.noteDao

    @Provides @Singleton
    fun provideRepository(dao: NoteDao): NoteRepository = NoteRepositoryImpl(dao)

    /*@Provides @Singleton
    fun provideUseCases(repo: NoteRepository) = NoteUseCases(
        getAllNotes = GetAllNotesUseCase(repo),
        searchNotes = SearchNotesUseCase(repo),
        getNoteById = GetNoteByIdUseCase(repo),
        saveNote = SaveNoteUseCase(repo),
        deleteNote = DeleteNoteUseCase(repo)
    )*/
}