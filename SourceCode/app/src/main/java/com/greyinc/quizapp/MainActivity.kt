package com.greyinc.quizapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.greyinc.quizapp.ui.theme.QuizAppTheme
import com.greyinc.quizapp.view.*
import com.greyinc.quizapp.viewmodel.CreateQuizViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            QuizAppTheme {
                val navController = rememberNavController()
                NavigationHost(navController = navController)
            }
        }
    }
}

@Composable
fun NavigationHost(navController: androidx.navigation.NavHostController) {
    val createQuizViewModel: CreateQuizViewModel = viewModel()

    NavHost(navController = navController, startDestination = "home") {
        composable("home") {
            HomeScreen(navController = navController, viewModel = createQuizViewModel)
        }

        composable("create_quiz") {
            CreateQuizScreen(viewModel = createQuizViewModel, navController = navController)
        }

        composable(
            "solve_quiz/{quizId}",
            arguments = listOf(navArgument("quizId") { type = NavType.StringType })
        ) { backStackEntry ->
            val quizId = backStackEntry.arguments?.getString("quizId") ?: ""
            SolveQuizScreen(
                quizId = quizId,
                viewModel = createQuizViewModel,
                onQuizFinished = { score, total ->
                    navController.navigate("result/$quizId/$score/$total")
                }
            )
        }

        composable(
            "result/{quizId}/{correctAnswers}/{totalQuestions}",
            arguments = listOf(
                navArgument("quizId") { type = NavType.StringType },
                navArgument("correctAnswers") { type = NavType.IntType },
                navArgument("totalQuestions") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val quizId = backStackEntry.arguments?.getString("quizId") ?: ""
            val correctAnswers = backStackEntry.arguments?.getInt("correctAnswers") ?: 0
            val totalQuestions = backStackEntry.arguments?.getInt("totalQuestions") ?: 1

            ResultScreen(
                correctAnswers = correctAnswers,
                totalQuestions = totalQuestions,
                onRetryClick = {
                    navController.popBackStack("result/$quizId/$correctAnswers/$totalQuestions", inclusive = true)
                    navController.navigate("solve_quiz/$quizId")
                },
                onNewQuizClick = {
                    navController.navigate("home") {
                        popUpTo("home") { inclusive = true }
                    }
                }
            )
        }

        composable("share_quiz/{quizId}") { backStackEntry ->
            val quizId = backStackEntry.arguments?.getString("quizId") ?: ""
            ShareQuizScreen(quizId = quizId, navController = navController)
        }

    }
}
