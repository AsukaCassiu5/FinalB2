package com.yuepeicheng.a202305100128.finalb2.data

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface NoteDao {

    // ★★★ 报错就是缺了这一段！ ★★★
    // 从数据库读取所有笔记，按 ID 排序
    @Query("SELECT * FROM note_table ORDER BY id ASC")
    fun readAllData(): LiveData<List<Note>>

    // 插入笔记
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun addNote(note: Note)
}