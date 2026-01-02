package com.yuepeicheng.a202305100128.finalb2.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.asLiveData // 关键导入
import androidx.lifecycle.viewModelScope
import com.yuepeicheng.a202305100128.finalb2.data.Note
import com.yuepeicheng.a202305100128.finalb2.data.NoteDatabase
import com.yuepeicheng.a202305100128.finalb2.network.RetrofitInstance
import kotlinx.coroutines.launch

class NoteViewModel(application: Application) : AndroidViewModel(application) {
    // 获取数据库实例
    private val dao = NoteDatabase.getDatabase(application).noteDao()

    // 用于观察每日一句
    val quote = MutableLiveData<String>()

    // 获取所有笔记 (这里使用了 asLiveData)
    fun getAllNotes() = dao.getAllNotes().asLiveData()

    // 搜索笔记
    fun searchNotes(query: String) = dao.searchNotes(query).asLiveData()

    // 插入笔记
    fun insert(note: Note) = viewModelScope.launch {
        dao.insert(note)
    }

    // 获取网络每日一句
    fun fetchQuote() {
        viewModelScope.launch {
            try {
                val res = RetrofitInstance.api.getRandomQuote()
                quote.value = "\"${res.content}\" — ${res.author}"
            } catch (e: Exception) {
                quote.value = "今日心情：保持热爱，奔赴山海。"
            }
        }
    }
}