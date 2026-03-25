package com.example.final_umer_haider.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.final_umer_haider.model.WordResponse
import com.example.final_umer_haider.repository.WordRepository
import kotlinx.coroutines.launch

class WordListViewModel(private val repository: WordRepository) : ViewModel() {
    private val _words = mutableStateListOf<Pair<String, WordResponse>>()
    val words: List<Pair<String, WordResponse>> = _words

    init {
        fetchWords()
    }

    fun fetchWords() {
        viewModelScope.launch {
            val fetchedWords = repository.getSavedWords()
            _words.clear()
            _words.addAll(fetchedWords)
        }
    }
}