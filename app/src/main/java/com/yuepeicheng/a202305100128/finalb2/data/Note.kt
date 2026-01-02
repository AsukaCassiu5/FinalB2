package com.yuepeicheng.a202305100128.finalb2.data // 注意保留你自己的包名

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "note_table")
data class Note(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val content: String,
    val date: String,

    // ★★★ 新增这一行：用来存图片路径，允许为空 ★★★
    val imagePath: String? = null
)