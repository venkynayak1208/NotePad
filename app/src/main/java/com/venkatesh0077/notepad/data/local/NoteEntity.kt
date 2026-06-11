package com.venkatesh0077.notepad.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "notes")
data class NoteEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val content: String,
    val color: String,
    val isPinned: Boolean,
    val createdAt: Long,
    val updatedAt: Long
)
