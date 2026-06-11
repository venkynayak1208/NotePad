package com.venkatesh0077.notepad.domain.usecase

import com.venkatesh0077.notepad.domain.model.NoteDomainModel
import com.venkatesh0077.notepad.domain.repository.NoteRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetAllNotesUseCase @Inject constructor(private val repo: NoteRepository) {
    operator fun invoke(): Flow<List<NoteDomainModel>> = repo.getAllNotes()
}

class SearchNotesUseCase @Inject constructor(private val repo: NoteRepository) {
    operator fun invoke(query: String): Flow<List<NoteDomainModel>> = repo.searchNotes(query)
}

class GetNoteByIdUseCase @Inject constructor(private val repo: NoteRepository) {
    suspend operator fun invoke(id: Long): NoteDomainModel? = repo.getNoteById(id)
}

class SaveNoteUseCase @Inject constructor(private val repo: NoteRepository) {
    suspend operator fun invoke(note: NoteDomainModel): Long {
        require(note.title.isNotBlank() || note.content.isNotBlank()) {
            "Note must have a title or content"
        }
        return if (note.id == 0L) {
            repo.insertNote(note)
        } else {
            repo.updateNote(note.copy(updatedAt = System.currentTimeMillis()))
            note.id
        }
    }
}

class DeleteNoteUseCase @Inject constructor(private val repo: NoteRepository) {
    suspend operator fun invoke(note: NoteDomainModel) = repo.deleteNote(note)
    suspend operator fun invoke(id: Long) = repo.deleteNoteById(id)
}

data class NoteUseCases(
    val getAllNotes: GetAllNotesUseCase,
    val searchNotes: SearchNotesUseCase,
    val getNoteById: GetNoteByIdUseCase,
    val saveNote: SaveNoteUseCase,
    val deleteNote: DeleteNoteUseCase
)