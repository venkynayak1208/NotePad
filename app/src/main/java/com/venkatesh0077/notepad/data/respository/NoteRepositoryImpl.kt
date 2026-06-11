package com.venkatesh0077.notepad.data.respository

import com.venkatesh0077.notepad.data.local.NoteDao
import com.venkatesh0077.notepad.data.local.NoteEntity
import com.venkatesh0077.notepad.domain.model.NoteDomainModel
import com.venkatesh0077.notepad.domain.repository.NoteRepository
import jakarta.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class NoteRepositoryImpl @Inject constructor(
    private val dao: NoteDao
) : NoteRepository {

    override fun getAllNotes(): Flow<List<NoteDomainModel>> =
        dao.getAllNotes().map { it.map(NoteEntity::toDomain) }

    override fun searchNotes(query: String): Flow<List<NoteDomainModel>> =
        dao.searchNotes(query).map { it.map(NoteEntity::toDomain) }

    override suspend fun getNoteById(id: Long): NoteDomainModel? =
        dao.getNoteById(id)?.toDomain()

    override suspend fun insertNote(note: NoteDomainModel): Long =
        dao.insertNote(NoteEntity.fromDomain(note))

    override suspend fun updateNote(note: NoteDomainModel) =
        dao.updateNote(NoteEntity.fromDomain(note))

    override suspend fun deleteNote(note: NoteDomainModel) =
        dao.deleteNote(NoteEntity.fromDomain(note))

    override suspend fun deleteNoteById(id: Long) =
        dao.deleteNoteById(id)
}