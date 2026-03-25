package com.example.final_umer_haider.repository


import com.example.final_umer_haider.model.Definition
import com.example.final_umer_haider.model.Meaning
import com.example.final_umer_haider.model.WordResponse
import com.example.final_umer_haider.network.DictionaryApi
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class WordRepository(
    private val dictionaryApi: DictionaryApi,
    private val firestore: FirebaseFirestore
) {

    suspend fun getWordDefinition(word: String): List<WordResponse> {
        return dictionaryApi.getWordDefinition(word)
    }

    suspend fun saveWord(word: String, response: WordResponse) {
        try {
            firestore.collection("words").add(
                hashMapOf(
                    "word" to word,
                    "meanings" to response.meanings?.map { meaning ->
                        hashMapOf(
                            "partOfSpeech" to meaning.partOfSpeech,
                            "definitions" to meaning.definitions?.map { it.definition }
                        )
                    }
                )
            ).await()
        } catch (e: Exception) {
            // Handle error (e.g., log it)
            println("Error saving word: ${e.message}")
        }
    }

    suspend fun getSavedWords(): List<Pair<String, WordResponse>> {
        val wordList = mutableListOf<Pair<String, WordResponse>>()
        try {
            val snapshot = firestore.collection("words").get().await()
            for (document in snapshot.documents) {
                val word = document.getString("word") ?: ""
                // Handle nested data retrieval carefully
                val meanings = (document.get("meanings") as? List<HashMap<String, Any>> )?.map { meaningMap ->
                    val partOfSpeech = meaningMap["partOfSpeech"] as? String
                    val definitions = (meaningMap["definitions"] as? List<String>)?.map {
                        Definition(it)
                    }?.toList()
                    Meaning(partOfSpeech, definitions)
                }?.toList()

                val wordResponse = WordResponse(meanings)
                wordList.add(Pair(word, wordResponse))
            }
        } catch (e: Exception) {
            // Handle error
            println("Error getting saved words: ${e.message}")
        }
        return wordList
    }
}