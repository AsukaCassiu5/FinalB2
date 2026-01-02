package com.yuepeicheng.a202305100128.finalb2.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.yuepeicheng.a202305100128.finalb2.data.Note
import com.yuepeicheng.a202305100128.finalb2.data.NoteDatabase
import com.yuepeicheng.a202305100128.finalb2.repository.NoteRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class NoteViewModel(application: Application) : AndroidViewModel(application) {

    // 1. 定义 Repository (仓库)
    private val repository: NoteRepository

    // ★★★ 2. 这里的 allNotes 就是你报错缺少的那个变量！ ★★★
    // 它负责把数据从仓库里拿出来给界面显示
    val allNotes: LiveData<List<Note>>

    init {
        // 初始化数据库和仓库
        val noteDao = NoteDatabase.getDatabase(application).noteDao()
        repository = NoteRepository(noteDao)

        // 获取所有笔记数据
        allNotes = repository.allNotes
    }

    // 插入笔记的方法
    fun insert(note: Note) = viewModelScope.launch(Dispatchers.IO) {
        repository.insert(note)
    }
}