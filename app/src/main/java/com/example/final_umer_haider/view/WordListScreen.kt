package com.example.final_umer_haider.view


import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.final_umer_haider.network.DictionaryApiInstance
import com.example.final_umer_haider.viewmodel.WordListViewModel
import com.example.final_umer_haider.repository.WordRepository  // Import your repository
import com.google.firebase.firestore.FirebaseFirestore

@Composable
fun WordListScreen() {
    val wordListViewModel: WordListViewModel = viewModel {
        WordListViewModel(WordRepository(DictionaryApiInstance.retrofitService, FirebaseFirestore.getInstance()))
    }

    LazyColumn {
        items(wordListViewModel.words) { (word, response) ->
            Text("Word: $word")
            response.meanings?.firstOrNull()?.definitions?.firstOrNull()?.let {
                Text("Definition: ${it.definition}")
            }
            // Display other word details as needed
        }
    }
}