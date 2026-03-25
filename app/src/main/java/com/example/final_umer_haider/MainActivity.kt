package com.example.final_umer_haider

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.final_umer_haider.view.HomeScreen
import com.example.final_umer_haider.view.WordListScreen
import com.google.firebase.firestore.FirebaseFirestore

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    val firestore = FirebaseFirestore.getInstance()  // Get Firestore instance

                    NavHost(navController = navController, startDestination = "home") {
                        composable("home") {
                            HomeScreen(navigateToWordList = { navController.navigate("wordList") })
                        }
                        composable("wordList") {
                            WordListScreen()
                        }
                    }
                }
            }
        }
    }
}