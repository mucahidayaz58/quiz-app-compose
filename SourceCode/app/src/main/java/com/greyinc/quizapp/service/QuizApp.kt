package com.greyinc.quizapp.service

import android.app.Application
import android.util.Log
import com.google.firebase.FirebaseApp

class QuizApp : Application() {

    override fun onCreate() {
        super.onCreate()
        try {
            FirebaseApp.initializeApp(this)
            Log.d("FirebaseInit", "Firebase successfully initialized.")
            Log.d("QuizAppcik", "🔥 Running in process: ${android.os.Process.myPid()}")
        } catch (e: Exception) {
            Log.e("FirebaseInit", "Error initializing Firebase: ${e.message}")
        }
    }
}
