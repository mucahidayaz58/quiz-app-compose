package com.greyinc.quizapp.data

import android.util.Base64
import com.google.gson.Gson

object QuizSerializer {
    fun encode(quiz: Quiz): String {
        val json = Gson().toJson(quiz)
        return Base64.encodeToString(json.toByteArray(), Base64.NO_WRAP)
    }

    fun decode(encoded: String): Quiz {
        val json = String(Base64.decode(encoded, Base64.NO_WRAP))
        return Gson().fromJson(json, Quiz::class.java)
    }
}
