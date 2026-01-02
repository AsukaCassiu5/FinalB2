package com.yuepeicheng.a202305100128.finalb2.viewmodel

import android.app.Application
import androidx.lifecycle.*
import com.yuepeicheng.a202305100128.finalb2.data.*
import com.yuepeicheng.a202305100128.finalb2.network.RetrofitInstance
import kotlinx.coroutines.launch

class NoteViewModel(application: Application) : AndroidViewModel(application) {
    private val dao = NoteDatabase.getDatabase(application).noteDao()
    val quote = MutableLiveData<String>()

    fun getAllNotes() = dao.getAllNotes().asLiveData()

    fun searchNotes(query: String) = dao.searchNotes(query).asLiveData()

    fun insert(note: Note) = viewModelScope.launch { dao.insert(note) }

    fun fetchQuote() {
        viewModelScope.launch {
            try {
                val res = RetrofitInstance.api.getRandomQuote()
                quote.value = "\"${res.content}\" — ${res.author}"
            } catch (e: Exception) {
                quote.value = "今日心情：保持热爱，奔赴山海。" // 网络失败时的默认语
            }
        }
    }
}