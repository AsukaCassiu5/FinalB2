package com.yuepeicheng.a202305100128.finalb2.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "note_table")
data class Note(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val content: String,
    val date: String,
    val imageUri: String? = null,
    val videoUri: String? = null
)