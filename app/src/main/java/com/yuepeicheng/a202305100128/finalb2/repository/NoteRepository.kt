package com.yuepeicheng.a202305100128.finalb2.repository

import androidx.lifecycle.LiveData
import com.yuepeicheng.a202305100128.finalb2.data.Note
import com.yuepeicheng.a202305100128.finalb2.data.NoteDao

class NoteRepository(private val noteDao: NoteDao) {

    // ★ 确保这里也有 allNotes
    val allNotes: LiveData<List<Note>> = noteDao.readAllData()

    suspend fun insert(note: Note) {
        noteDao.addNote(note)
    }
}