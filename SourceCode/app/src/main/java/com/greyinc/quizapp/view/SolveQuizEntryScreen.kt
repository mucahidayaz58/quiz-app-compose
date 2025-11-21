// com.greyinc.quizapp.view.SolveQuizEntryScreen.kt
package com.greyinc.quizapp.view

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.greyinc.quizapp.data.QuizQuestion
import com.greyinc.quizapp.data.SampleQuizzes

@Composable
fun SolveQuizEntryScreen(navController: NavController) {
    var quizId by remember { mutableStateOf("") }
    var error by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Enter Quiz Code", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(16.dp))
        OutlinedTextField(
            value = quizId,
            onValueChange = {
                quizId = it
                error = false
            },
            label = { Text("Quiz ID") },
            isError = error
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = {
            val match = SampleQuizzes.quizzes.find { it.id.equals(quizId.trim(), ignoreCase = true) }
            if (match != null) {
                navController.navigate("solve_quiz/${match.id}")
            } else {
                error = true
            }
        }) {
            Text("Start Quiz")
        }

        if (error) {
            Spacer(modifier = Modifier.height(12.dp))
            Text("Quiz not found!", color = MaterialTheme.colorScheme.error)
        }
    }
}
