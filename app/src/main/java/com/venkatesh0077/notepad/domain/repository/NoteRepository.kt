package com.venkatesh0077.notepad.domain.repository

import com.venkatesh0077.notepad.domain.model.NoteDomainModel
import kotlinx.coroutines.flow.Flow

interface NoteRepository {
    fun getAllNotes(): Flow<List<NoteDomainModel>>
    fun searchNotes(query: String): Flow<List<NoteDomainModel>>
    suspend fun getNoteById(id: Long): NoteDomainModel?
    suspend fun insertNote(note: NoteDomainModel): Long
    suspend fun updateNote(note: NoteDomainModel)
    suspend fun deleteNote(note: NoteDomainModel)
    suspend fun deleteNoteById(id: Long)
}