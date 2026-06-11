package com.venkatesh0077.notepad.domain.model

import androidx.compose.ui.graphics.Color
import androidx.core.graphics.toColorInt

data class NoteDomainModel(
    val id: Long = 0L,
    val title: String = "",
    val content: String = "",
    val color: NoteColor = NoteColor.Default,
    val isPinned: Boolean = false,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)

enum class NoteColor(val hex: String, val label: String) {
    Default("#FFFFFF", "White"),
    Yellow("#FFF9C4", "Yellow"),
    Green("#C8E6C9", "Green"),
    Blue("#BBDEFB", "Blue"),
    Pink("#F8BBD9", "Pink"),
    Purple("#E1BEE7", "Purple"),
    Peach("#FFE0B2", "Peach"),
    Mint("#B2EBF2", "Mint");

    fun toComposeColor(): Color = Color(hex.toColorInt())
}
