package com.example.final_umer_haider.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.final_umer_haider.model.WordResponse
import com.example.final_umer_haider.repository.WordRepository
import kotlinx.coroutines.launch

class HomeViewModel(private val repository: WordRepository) : ViewModel() {

    val wordInput = mutableStateOf("")
    val wordResponse = mutableStateOf<WordResponse?>(null)
    val errorMessage = mutableStateOf<String?>(null)

    fun searchWord() {
        viewModelScope.launch {
            try {
                val result = repository.getWordDefinition(wordInput.value)
                wordResponse.value = result.firstOrNull() // Get the first result
                errorMessage.value = null
            } catch (e: Exception) {
                errorMessage.value = "Error fetching definition: ${e.message}"
                wordResponse.value = null
            }
        }
    }

    fun saveWord() {
        wordResponse.value?.let { response ->
            viewModelScope.launch {
                repository.saveWord(wordInput.value, response)
            }
        }
    }
}