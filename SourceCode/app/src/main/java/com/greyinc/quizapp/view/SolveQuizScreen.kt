package com.greyinc.quizapp.view

import androidx.compose.animation.Animatable
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.greyinc.quizapp.data.QuizQuestion
import com.greyinc.quizapp.viewmodel.CreateQuizViewModel

@Composable
fun SolveQuizScreen(
    viewModel: CreateQuizViewModel,
    quizId: String,
    onQuizFinished: (score: Int, total: Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val quizzes by viewModel.quizzes.collectAsState()

    val quiz = quizzes.find { it.id.equals(quizId, ignoreCase = true) }

    LaunchedEffect(Unit) {
        viewModel.loadQuizzesFromFirebase()
    }

    if (quiz == null) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text("Quiz not found or loading...", color = MaterialTheme.colorScheme.error)
        }
    } else {
        SolveQuizContent(
            questions = quiz.questions,
            onQuizFinished = onQuizFinished,
            modifier = modifier
        )
    }
}

@Composable
fun SolveQuizContent(
    questions: List<QuizQuestion>,
    onQuizFinished: (score: Int, total: Int) -> Unit,
    modifier: Modifier = Modifier
) {
    var currentQuestionIndex by remember { mutableStateOf(0) }
    var selectedAnswerIndex by remember { mutableStateOf<Int?>(null) }
    var score by remember { mutableStateOf(0) }
    var answered by remember { mutableStateOf(false) }
    var showWrongAnswerAnim by remember { mutableStateOf(false) }

    val currentQuestion = questions[currentQuestionIndex]
    val backgroundAnim = remember { Animatable(Color.Transparent) }

    LaunchedEffect(showWrongAnswerAnim) {
        if (showWrongAnswerAnim) {
            repeat(2) {
                backgroundAnim.animateTo(Color(0x33FF0000), tween(200))
                backgroundAnim.animateTo(Color.Transparent, tween(200))
            }
            showWrongAnswerAnim = false
        }
    }

    val gradient = Brush.linearGradient(
        colors = listOf(
            MaterialTheme.colorScheme.primary.copy(alpha = 0.9f),
            MaterialTheme.colorScheme.secondary.copy(alpha = 0.8f)
        ),
        start = Offset.Zero,
        end = Offset.Infinite
    )

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(gradient)
            .background(backgroundAnim.value)
            .padding(WindowInsets.statusBars.asPaddingValues())
            .padding(24.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding()),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(
                    text = "Soru ${currentQuestionIndex + 1} / ${questions.size}",
                    style = MaterialTheme.typography.labelLarge.copy(color = Color.White)
                )

                LinearProgressIndicator(
                    progress = (currentQuestionIndex + 1f) / questions.size,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(10.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .padding(vertical = 8.dp),
                    color = MaterialTheme.colorScheme.secondary,
                    trackColor = Color.White.copy(alpha = 0.3f),
                )

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = currentQuestion.question,
                    style = MaterialTheme.typography.headlineMedium.copy(
                        fontSize = 26.sp,
                        color = Color.White
                    ),
                    modifier = Modifier.fillMaxWidth()
                )
            }

            Column {
                currentQuestion.options.forEachIndexed { index, answer ->
                    val isSelected = index == selectedAnswerIndex
                    val isCorrect = index == currentQuestion.correctAnswerIndex

                    val backgroundColor by animateColorAsState(
                        targetValue = when {
                            answered && isSelected && isCorrect -> Color(0xFF4CAF50)
                            answered && isSelected && !isCorrect -> Color(0xFFF44336)
                            answered && !isSelected && isCorrect -> Color(0xFF81C784).copy(alpha = 0.6f)
                            !answered && isSelected -> Color(0xFFB0BEC5)
                            else -> MaterialTheme.colorScheme.surface.copy(alpha = 0.8f)
                        },
                        animationSpec = tween(400)
                    )

                    val textColor = if (answered && isSelected) Color.White else MaterialTheme.colorScheme.onSurface

                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .clickable(enabled = !answered) {
                                selectedAnswerIndex = index
                            }
                            .shadow(if (isSelected) 10.dp else 4.dp, RoundedCornerShape(16.dp)),
                        color = backgroundColor,
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Text(
                            text = answer,
                            color = textColor,
                            style = MaterialTheme.typography.bodyLarge.copy(fontSize = 18.sp),
                            modifier = Modifier.padding(20.dp)
                        )
                    }
                }
            }

            Button(
                onClick = {
                    if (!answered && selectedAnswerIndex != null) {
                        answered = true
                        if (selectedAnswerIndex == currentQuestion.correctAnswerIndex) {
                            score++
                        } else {
                            showWrongAnswerAnim = true
                        }
                    } else if (answered) {
                        if (currentQuestionIndex + 1 < questions.size) {
                            currentQuestionIndex++
                            selectedAnswerIndex = null
                            answered = false
                        } else {
                            onQuizFinished(score, questions.size) // ✅ toplam soruyla birlikte gönder
                        }
                    }
                },
                enabled = selectedAnswerIndex != null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(30.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.secondary,
                    contentColor = MaterialTheme.colorScheme.onSecondary
                )
            ) {
                Text(
                    text = if (answered) {
                        if (currentQuestionIndex == questions.lastIndex) "See Results" else "Next Question"
                    } else "Send Reply",
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }
    }
}
