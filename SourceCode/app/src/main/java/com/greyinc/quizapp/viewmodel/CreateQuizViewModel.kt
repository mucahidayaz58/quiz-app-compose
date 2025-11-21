package com.greyinc.quizapp.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.greyinc.quizapp.data.Quiz
import com.greyinc.quizapp.data.QuizQuestion
import com.greyinc.quizapp.service.FirebaseService
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class CreateQuizViewModel : ViewModel() {
    private val _quizzes = MutableStateFlow<List<Quiz>>(emptyList())
    val quizzes: StateFlow<List<Quiz>> = _quizzes
    private val _questions = MutableStateFlow(listOf(QuizQuestion.default()))
    val questions: StateFlow<List<QuizQuestion>> = _questions

    private val firebaseService by lazy { FirebaseService() }

    fun addQuestion() {
        val updated = _questions.value.toMutableList()
        updated.add(QuizQuestion.default())
        _questions.value = updated
    }

    fun removeQuestion(questionId: String) {
        val updated = _questions.value.filterNot { it.id == questionId }
        _questions.value = updated
    }

    fun updateQuestionText(questionId: String, newText: String) {
        val updated = _questions.value.map { q ->
            if (q.id == questionId) q.copy(question = newText) else q
        }
        _questions.value = updated
    }

    fun addOption(questionId: String) {
        val updated = _questions.value.map { q ->
            if (q.id == questionId) {
                val newOptions = q.options.toMutableList()
                newOptions.add("")
                q.copy(options = newOptions)
            } else q
        }
        _questions.value = updated
    }

    fun removeOption(questionId: String, optionIndex: Int) {
        val updated = _questions.value.map { q ->
            if (q.id == questionId) {
                val newOptions = q.options.toMutableList()
                if (optionIndex in newOptions.indices) {
                    newOptions.removeAt(optionIndex)
                }
                q.copy(options = newOptions)
            } else q
        }
        _questions.value = updated
    }

    fun updateOptionText(questionId: String, optionIndex: Int, newText: String) {
        val updated = _questions.value.map { q ->
            if (q.id == questionId) {
                val newOptions = q.options.toMutableList()
                if (optionIndex in newOptions.indices) {
                    newOptions[optionIndex] = newText
                }
                q.copy(options = newOptions)
            } else q
        }
        _questions.value = updated
    }

    fun setCorrectAnswer(questionId: String, optionIndex: Int) {
        val currentList = _questions.value
        val updatedList = currentList.map { question ->
            if (question.id == questionId) {
                question.copy(correctAnswerIndex = optionIndex)
            } else {
                question
            }
        }
        _questions.value = updatedList
    }

    fun saveQuizToFirebase(quizName: String, onResult: (Boolean, String?) -> Unit) {
        val quiz = Quiz(
            name = quizName,
            questions = _questions.value.map {
                QuizQuestion(
                    question = it.question,
                    options = it.options,
                    correctAnswerIndex = it.correctAnswerIndex
                )
            }
        )

        viewModelScope.launch {
            Log.d("CreateQuizViewModel", "🎯 Quiz to be saved: $quiz")
            val success = firebaseService.saveQuiz(quiz)
            onResult(success, if (success) quiz.id else null)
            Log.d("CreateQuizViewModel", success.toString())
        }
    }




    fun loadQuizzesFromFirebase() {
        viewModelScope.launch {
            val fetchedQuizzes = firebaseService.fetchQuizzes()
            _quizzes.value = fetchedQuizzes
        }
    }


    fun resetQuizData() {
        val defaultQuestion = QuizQuestion(
            question = "",
            options = mutableListOf("", ""),
            correctAnswerIndex = 0
        )
        _questions.value = listOf(defaultQuestion)
    }
}
