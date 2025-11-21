package com.greyinc.quizapp.view

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.airbnb.lottie.compose.*

@Composable
fun ResultScreen(
    correctAnswers: Int,
    totalQuestions: Int,
    onRetryClick: () -> Unit,
    onNewQuizClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val percentage = (correctAnswers.toFloat() / totalQuestions.toFloat()) * 100
    val funMessage = when {
        percentage == 100f -> "Could be your soulmate! 💯💫"
        percentage >= 80f -> "Almost memorized your life story! 🔥📘"
        percentage >= 50f -> "Knows you... with a few surprises left! 😉"
        else -> "Looks like they need a bit more time to get to know you! 😅⏳"
    }

    // Kutlama animasyonu (arka plan)
    val celebrationComposition by rememberLottieComposition(LottieCompositionSpec.Asset("newwanimation.json"))
    val celebrationProgress by animateLottieCompositionAsState(
        composition = celebrationComposition,
        iterations = 4
    )

    var showCelebration by remember { mutableStateOf(true) }
    LaunchedEffect(celebrationProgress) {
        if (celebrationProgress == 1f) {
            showCelebration = false
        }
    }

    // Konfeti animasyonu (ön plan)
    val confettiComposition by rememberLottieComposition(LottieCompositionSpec.Asset("animation.json"))
    val confettiProgress by animateLottieCompositionAsState(
        composition = confettiComposition,
        iterations = 4
    )

    var showConfetti by remember { mutableStateOf(true) }
    LaunchedEffect(confettiProgress) {
        if (confettiProgress == 1f) {
            showConfetti = false
        }
    }

    val gradientColors = listOf(Color(0xFF00BCD4), Color(0xFF8E24AA))

    Surface(
        modifier = modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(gradientColors)),
        color = Color.Transparent
    ) {
        Box(modifier = Modifier.fillMaxSize()) {

            // İçerik
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(32.dp)
                    .animateContentSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Quiz Completed!",
                    style = MaterialTheme.typography.headlineLarge.copy(
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.White,
                        textAlign = TextAlign.Center
                    ),
                    modifier = Modifier.padding(bottom = 24.dp)
                )

                Text(
                    text = "$correctAnswers / $totalQuestions Correct",
                    style = MaterialTheme.typography.displaySmall.copy(
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFFFEB3B),
                        textAlign = TextAlign.Center
                    ),
                    modifier = Modifier
                        .shadow(8.dp, RoundedCornerShape(16.dp))
                        .background(Color(0xFF263238), RoundedCornerShape(16.dp))
                        .padding(horizontal = 32.dp, vertical = 16.dp)
                )

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text = funMessage,
                    style = MaterialTheme.typography.headlineSmall.copy(
                        fontWeight = FontWeight.SemiBold,
                        color = Color.White.copy(alpha = 0.9f),
                        textAlign = TextAlign.Center
                    ),
                    modifier = Modifier.padding(horizontal = 12.dp)
                )

                Spacer(modifier = Modifier.height(48.dp))

                Button(
                    onClick = onRetryClick,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                        .shadow(8.dp, RoundedCornerShape(28.dp)),
                    shape = RoundedCornerShape(28.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFC107))
                ) {
                    Text(
                        "Solve İt Again",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = Color.Black
                        )
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = onNewQuizClick,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                        .shadow(8.dp, RoundedCornerShape(28.dp)),
                    shape = RoundedCornerShape(28.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4CAF50))
                ) {
                    Text(
                        "Solve New Quiz",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    )
                }
            }

            // 🎊 Konfeti animasyonu (üstte, içerikten sonra gelir)
            if (showConfetti) {
                LottieAnimation(
                    composition = confettiComposition,
                    progress = { confettiProgress },
                    modifier = Modifier
                        .size(300.dp)
                        .align(Alignment.TopCenter)
                )
            }

            // 🎉 Kutlama animasyonu (en altta, içerikten önce gelir)
            if (showCelebration) {
                LottieAnimation(
                    composition = celebrationComposition,
                    progress = { celebrationProgress },
                    modifier = Modifier
                        .fillMaxSize()
                        .align(Alignment.Center)
                )
            }
        }
    }
}
