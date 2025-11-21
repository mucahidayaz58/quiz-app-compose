package com.greyinc.quizapp.service

import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await
import android.util.Log
import com.greyinc.quizapp.data.Quiz

class FirebaseService {

    private val firestore by lazy { FirebaseFirestore.getInstance() }

    suspend fun saveQuiz(quiz: Quiz): Boolean {
        return try {
            firestore.collection("quizzes")
                .document(quiz.id.toString()) // Quiz içindeki id'yi kullanıyoruz
                .set(quiz)
                .await()
            Log.d("FirebaseService", "Quiz saved with id: ${quiz.id}")
            true
        } catch (e: Exception) {
            Log.e("FirebaseService", "Error saving quiz {$e}")
            false
        }
    }



    // Quizleri Firebase'den çek (suspend function)
    suspend fun fetchQuizzes(): List<Quiz> {
        val result = mutableListOf<Quiz>()
        // Örnek:
        val querySnapshot = firestore.collection("quizzes").get().await()
        for (doc in querySnapshot.documents) {
            val quiz = doc.toObject(Quiz::class.java)
            Log.d("FirebaseService", "Fetched quiz: $quiz")
            quiz?.let { result.add(it) }
        }
        Log.d("FirebaseService", "Total quizzes fetched: ${result.size}")
        return result
    }

}
