package com.greyinc.quizapp.view

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.greyinc.quizapp.viewmodel.CreateQuizViewModel


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateQuizScreen(
    viewModel: CreateQuizViewModel,
    modifier: Modifier = Modifier,
    navController: NavController
) {

    DisposableEffect(Unit) {
        onDispose {
            viewModel.resetQuizData()
        }
    }

    val quizName = remember { mutableStateOf("") }
    val questions = viewModel.questions.collectAsState()
    val scrollState = rememberScrollState()
    val context = LocalContext.current

    Scaffold { paddingValues ->
        Column(
            modifier = modifier
                .fillMaxSize()
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(Color(0xFF2196F3), Color(0xFF64B5F6))
                    )
                )
                .padding(paddingValues)  // Scaffold’dan gelen sistem bar padding'i
                .padding(16.dp)
                .verticalScroll(scrollState)
        ) {
            Text("Create Mini Quiz", style = MaterialTheme.typography.headlineMedium, color = Color.White)

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = quizName.value,
                onValueChange = { quizName.value = it },
                label = { Text("Quiz Name",color = Color.Black) },
                modifier = Modifier.fillMaxWidth(),
                colors = TextFieldDefaults.outlinedTextFieldColors(
                    focusedBorderColor = Color.Blue,
                    unfocusedBorderColor = Color.Blue.copy(alpha = 0.5f),
                    focusedLabelColor = Color.Blue,
                    unfocusedLabelColor = Color.Black.copy(alpha = 0.5f),
                    cursorColor = Color.Black,
                    focusedTextColor = Color.White
                )
            )


            Spacer(modifier = Modifier.height(24.dp))

            questions.value.forEachIndexed { questionIndex, question ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFFAFAFA))
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        OutlinedTextField(
                            value = question.question,
                            onValueChange = { viewModel.updateQuestionText(question.id.toString(), it) },
                            label = { Text("Question ${questionIndex + 1}",color = Color.Black) },
                            modifier = Modifier.fillMaxWidth(),
                            colors = TextFieldDefaults.outlinedTextFieldColors(
                                focusedBorderColor = Color.Blue,
                                unfocusedBorderColor = Color.Blue.copy(alpha = 0.5f),
                                focusedLabelColor = Color.Blue,
                                unfocusedLabelColor = Color.Black.copy(alpha = 0.5f),
                                cursorColor = Color.Black,
                                focusedTextColor = Color.Black
                            )
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        question.options.forEachIndexed { optionIndex, option ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = ('A' + optionIndex).toString(),
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 18.sp,
                                    modifier = Modifier.width(24.dp),
                                    color = Color.Black
                                )

                                Spacer(modifier = Modifier.width(8.dp))

                                OutlinedTextField(
                                    value = option,
                                    onValueChange = { viewModel.updateOptionText(question.id.toString(), optionIndex, it) },
                                    label = { Text("Option Description", color = Color.Black) },
                                    modifier = Modifier.weight(1f),
                                    colors = TextFieldDefaults.outlinedTextFieldColors(
                                        focusedBorderColor = Color.Blue,
                                        unfocusedBorderColor = Color.Blue.copy(alpha = 0.5f),
                                        focusedLabelColor = Color.Blue,
                                        unfocusedLabelColor = Color.Black.copy(alpha = 0.5f),
                                        cursorColor = Color.Black,
                                        focusedTextColor = Color.Black
                                    )
                                )

                                Spacer(modifier = Modifier.width(8.dp))

                                // Doğru cevap switch'i
                                Switch(
                                    checked = (question.correctAnswerIndex == optionIndex),
                                    onCheckedChange = { isChecked ->
                                        if (isChecked) {
                                            viewModel.setCorrectAnswer(question.id.toString(), optionIndex)
                                            println("Correct answer selected: Option index = $optionIndex, Text = ${question.options[optionIndex]}")
                                        } else {
                                            // Eğer istersen, switch kapandığında doğru cevabı kaldırabilirsin veya engelleyebilirsin
                                            // Örnek: do nothing or set to -1 (yok)
                                        }
                                    },
                                    modifier = Modifier.padding(end = 8.dp)
                                )

                                IconButton(onClick = { viewModel.removeOption(question.id.toString(), optionIndex) }) {
                                    Icon(
                                        imageVector = Icons.Default.Delete,
                                        contentDescription = "Option Delete"
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        TextButton(
                            onClick = { viewModel.addOption(question.id.toString()) },
                            modifier = Modifier.align(Alignment.End)
                        ) {
                            Text("+ Add Option")
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        Button(
                            onClick = { viewModel.removeQuestion(question.id.toString()) },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFEF5350)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Delete Question", color = Color.White)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = { viewModel.addQuestion() },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Add New Question")
            }

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = {
                    val allQuestionsFilled = questions.value.all { question ->
                        question.question.isNotBlank() && question.options.all { it.isNotBlank() }
                    }

                    if (!allQuestionsFilled) {
                        Toast.makeText(context, "Please fill in all questions and options before sharing.", Toast.LENGTH_SHORT).show()
                        return@Button
                    }

                    viewModel.saveQuizToFirebase(quizName.value) { success, quizId ->
                        if (success && quizId != null) {
                            Toast.makeText(context, "Quiz saved successfully", Toast.LENGTH_SHORT).show()
                            println("✅ Kaydedilen Quiz ID: $quizId")

                            navController.navigate("share_quiz/$quizId") {
                                popUpTo("create_quiz") { inclusive = true }
                            }
                        } else {
                            Toast.makeText(context, "Error saving quiz", Toast.LENGTH_SHORT).show()
                        }
                    }

                },
                modifier = Modifier.fillMaxWidth(),
                enabled = quizName.value.isNotBlank() && questions.value.isNotEmpty()
            ) {
                Text("Share Quiz")
            }

        }
    }
}

@Composable
fun ShareQuizScreen(quizId: String, navController: NavController) {
    val context = LocalContext.current

    Scaffold { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(
                    brush = Brush.verticalGradient(
                        listOf(Color(0xFF2196F3), Color(0xFF64B5F6))
                    )
                )
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Quiz Created!",
                fontSize = 26.sp,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Your Quiz ID:",
                color = Color.White,
                fontSize = 18.sp
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = quizId,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Yellow
            )

            Spacer(modifier = Modifier.height(24.dp))

            Button(onClick = {
                val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                val clip = ClipData.newPlainText("Quiz ID", quizId)
                clipboard.setPrimaryClip(clip)
                Toast.makeText(context, "Quiz ID copied!", Toast.LENGTH_SHORT).show()
            }) {
                Text("Copy Quiz ID")
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(onClick = {
                val sendIntent = Intent().apply {
                    action = Intent.ACTION_SEND
                    putExtra(Intent.EXTRA_TEXT, "Hey! Solve my quiz using this ID: $quizId")
                    type = "text/plain"
                }
                val shareIntent = Intent.createChooser(sendIntent, "Share Quiz ID")
                context.startActivity(shareIntent)
            }) {
                Text("Share Quiz ID")
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(onClick = {
                navController.navigate("home") {
                    popUpTo("home") { inclusive = true }
                }
            }) {
                Text("Back to Home")
            }
        }
    }
}
