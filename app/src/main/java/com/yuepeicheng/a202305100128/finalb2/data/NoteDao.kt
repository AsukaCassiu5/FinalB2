package com.yuepeicheng.a202305100128.finalb2.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface NoteDao {
    @Insert
    suspend fun insert(note: Note)

    @Delete
    suspend fun delete(note: Note)

    @Query("SELECT * FROM note_table WHERE title LIKE '%' || :search || '%' ORDER BY id DESC")
    fun searchNotes(search: String): Flow<List<Note>>

    @Query("SELECT * FROM note_table ORDER BY id DESC")
    fun getAllNotes(): Flow<List<Note>>
}