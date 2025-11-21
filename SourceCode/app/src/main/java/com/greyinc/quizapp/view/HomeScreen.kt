package com.greyinc.quizapp.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Create
import androidx.compose.material.icons.filled.School
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.navigation.NavController
import com.greyinc.quizapp.data.Quiz
import com.greyinc.quizapp.service.MyApp
import com.greyinc.quizapp.viewmodel.CreateQuizViewModel
import kotlinx.coroutines.launch

@Composable
fun HomeScreen(
    navController: NavController,
    viewModel: CreateQuizViewModel
) {
    val gradient = Brush.verticalGradient(
        colors = listOf(MaterialTheme.colorScheme.primaryContainer, MaterialTheme.colorScheme.secondaryContainer)
    )


    val context= LocalContext.current
    var showDialog by remember { mutableStateOf(false) }
    var quizId by remember { mutableStateOf(TextFieldValue("")) }
    var quizInfo by remember { mutableStateOf<Quiz?>(null) }  // Bulunan quiz bilgisi

    // Snackbar için state ve coroutine scope
    val snackbarHostState = remember { SnackbarHostState() }
    val coroutineScope = rememberCoroutineScope()

    // ViewModel'deki quizzes listesini Compose State olarak al
    LaunchedEffect(Unit) {
        viewModel.loadQuizzesFromFirebase()
    }
    val quizzes by viewModel.quizzes.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(brush = gradient)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Welcome To Quiz!",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onPrimaryContainer
        )
        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = { navController.navigate("create_quiz") },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .shadow(6.dp, RoundedCornerShape(12.dp)),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
        ) {
            Icon(Icons.Default.Create, contentDescription = "Create Quiz", tint = MaterialTheme.colorScheme.onPrimary)
            Spacer(modifier = Modifier.width(12.dp))
            Text("Create Quiz", color = MaterialTheme.colorScheme.onPrimary)
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { showDialog = true },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .shadow(6.dp, RoundedCornerShape(12.dp)),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)
        ) {
            Icon(Icons.Default.School, contentDescription = "Solve Quiz", tint = MaterialTheme.colorScheme.onSecondary)
            Spacer(modifier = Modifier.width(12.dp))
            Text("Solve Quiz", color = MaterialTheme.colorScheme.onSecondary)
        }

        Spacer(modifier = Modifier.height(24.dp))

        quizInfo?.let { quiz ->
            Text(
                text = "Quiz Found!",
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "ID: ${quiz.id}",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
            Text(
                text = "Title: ${quiz.name}",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
            Text(
                text = "Questions Count: ${quiz.questions.size}",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
        }
    }

    // SnackbarHost ekranın altına ekleniyor
    Box(modifier = Modifier.fillMaxSize()) {
        SnackbarHost(
            hostState = snackbarHostState,
            modifier = Modifier.align(Alignment.BottomCenter)
        )
    }
    if (showDialog) {
        AlertDialog(
            onDismissRequest = {
                showDialog = false
                quizId = TextFieldValue("")  // Dialog kapandığında da temizle
            },
            title = { Text("Enter Quiz Code ID") },
            text = {
                OutlinedTextField(
                    value = quizId,
                    onValueChange = { quizId = it },
                    label = { Text("Quiz ID") },
                    singleLine = true,
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        val inputId = quizId.text.trim()
                        val foundQuiz = quizzes.find { it.id == inputId }
                        if (inputId.isNotBlank() && foundQuiz != null) {
                            quizInfo = foundQuiz
                            showDialog = false
                            quizId = TextFieldValue("")  // Temizle
                            navController.navigate("solve_quiz/$inputId")
                        } else {
                            quizInfo = null
                            showDialog = false
                            quizId = TextFieldValue("")  // Temizle
                            // Snackbar göster
                            coroutineScope.launch {
                                snackbarHostState.showSnackbar("Quiz not found")
                            }
                        }
                    }
                ) {
                    Text("Continue")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        showDialog = false
                        quizId = TextFieldValue("")  // Temizle
                    }
                ) {
                    Text("Cancel")
                }
            }
        )
    }


}
