package com.example.final_umer_haider.view


import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.final_umer_haider.network.DictionaryApiInstance
import com.example.final_umer_haider.viewmodel.HomeViewModel
import com.example.final_umer_haider.repository.WordRepository  // Import your repository
import com.google.firebase.firestore.FirebaseFirestore

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navigateToWordList: () -> Unit) {
    val homeViewModel: HomeViewModel = viewModel {
        HomeViewModel(WordRepository(DictionaryApiInstance.retrofitService, FirebaseFirestore.getInstance()))
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Umer Haider - 301350936", fontSize = 20.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(16.dp))

        TextField(
            value = homeViewModel.wordInput.value,
            onValueChange = { homeViewModel.wordInput.value = it },
            label = { Text("Enter Word") }
        )
        Spacer(modifier = Modifier.height(8.dp))

        Button(onClick = { homeViewModel.searchWord() }) {
            Text("Search")
        }

        Spacer(modifier = Modifier.height(16.dp))

        homeViewModel.wordResponse.value?.let { response ->
            response.meanings?.firstOrNull()?.let { firstMeaning ->
                Text("Part of Speech: ${firstMeaning.partOfSpeech ?: "N/A"}")
                firstMeaning.definitions?.firstOrNull()?.let { firstDefinition ->
                    Text("Definition: ${firstDefinition.definition ?: "N/A"}")
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = { homeViewModel.saveWord() }) {
            Text("Save Word")
        }

        // Top Bar with Navigation
        TopAppBar(
            title = { Text("Home") },
            actions = {
                IconButton(onClick = navigateToWordList) {
                    Text("Word List") // Replace with an icon if desired
                }
            }
        )
    }
}