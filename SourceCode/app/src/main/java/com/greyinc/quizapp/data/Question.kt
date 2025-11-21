package com.greyinc.quizapp.data

import java.io.Serializable
import java.util.UUID

data class QuizQuestion(
    var question: String = "",
    var options: List<String> = listOf("", ""), // En az iki seçenek olmalı
    var correctAnswerIndex: Int = 0,
    var id: String? = null
) {
    init {
        if (id == null) {
            id = UUID.randomUUID().toString()
        }
    }

    companion object {
        fun default(): QuizQuestion {
            return QuizQuestion(
                question = "",
                options = listOf("", ""),
                correctAnswerIndex = 0
            )
        }
    }
}

data class Quiz(
    var name: String = "",
    var id: String? = null,
    var title: String = "",
    var questions: List<QuizQuestion> = emptyList()
) : Serializable {
    init {
        if (id == null) {
            id = UUID.randomUUID().toString()
        }
    }
}

object SampleQuizzes {
    val id: String = UUID.randomUUID().toString()
    val quizzes = listOf(
        Quiz(
            name = "",
            id = id,
            title = "Mücahid Ayaz'ı Ne Kadar Tanıyorsun?",
            questions = listOf(
                QuizQuestion(
                    question = "Mücahid'in en sevdiği yemek hangisidir?",
                    options = listOf("Pizza", "İskender", "Mantı", "Burger"),
                    correctAnswerIndex = 1
                ),
                QuizQuestion(
                    question = "Mücahid hangi takımı tutuyor?",
                    options = listOf("Galatasaray", "Fenerbahçe", "Beşiktaş", "Trabzonspor"),
                    correctAnswerIndex = 0
                ),
                QuizQuestion(
                    question = "Mücahid'in favori tatil mekanı hangisidir?",
                    options = listOf("Antalya", "Kapadokya", "Bodrum", "Ayvalık"),
                    correctAnswerIndex = 2
                ),
                QuizQuestion(
                    question = "Mücahid'in en çok kullandığı uygulama hangisidir?",
                    options = listOf("Instagram", "YouTube", "X (Twitter)", "Spotify"),
                    correctAnswerIndex = 1
                ),
                QuizQuestion(
                    question = "Mücahid'in favori rengi nedir?",
                    options = listOf("Mavi", "Kırmızı", "Yeşil", "Siyah"),
                    correctAnswerIndex = 0
                ),
                QuizQuestion(
                    question = "Mücahid sabah kahvaltıda en çok ne yer?",
                    options = listOf("Menemen", "Simit", "Omlet", "Kahvaltı yapmaz"),
                    correctAnswerIndex = 2
                ),
                QuizQuestion(
                    question = "Mücahid'in burcu nedir?",
                    options = listOf("Koç", "Yay", "Terazi", "Boğa"),
                    correctAnswerIndex = 1
                ),
                QuizQuestion(
                    question = "Mücahid en çok hangi film türünü sever?",
                    options = listOf("Aksiyon", "Komedi", "Bilim Kurgu", "Dram"),
                    correctAnswerIndex = 2
                ),
                QuizQuestion(
                    question = "Mücahid'in hobisi nedir?",
                    options = listOf("Futbol oynamak", "Kitap okumak", "Oyun oynamak", "Müzik dinlemek"),
                    correctAnswerIndex = 3
                ),
                QuizQuestion(
                    question = "Mücahid'in en sevdiği oyun hangisidir?",
                    options = listOf("Valorant", "FIFA", "GTA", "CS:GO"),
                    correctAnswerIndex = 0
                ),
                QuizQuestion(
                    question = "Mücahid’in favori kahve tercihi nedir?",
                    options = listOf("Espresso", "Filtre kahve", "Türk kahvesi", "Latte"),
                    correctAnswerIndex = 2
                ),
                QuizQuestion(
                    question = "Mücahid en son hangi ülkeyi ziyaret etti?",
                    options = listOf("Almanya", "İtalya", "Azerbaycan", "Yunanistan"),
                    correctAnswerIndex = 2
                ),
                QuizQuestion(
                    question = "Mücahid’in lise yıllarındaki lakabı neydi?",
                    options = listOf("Ayaz Reis", "Kodcu", "Sessiz Adam", "Kaptan"),
                    correctAnswerIndex = 0
                ),
                QuizQuestion(
                    question = "Mücahid hangi müzik türünü daha çok sever?",
                    options = listOf("Rap", "Rock", "Pop", "Türk Sanat Müziği"),
                    correctAnswerIndex = 0
                ),
                QuizQuestion(
                    question = "Mücahid en çok hangi dili öğrenmek ister?",
                    options = listOf("İspanyolca", "Almanca", "Japonca", "Fransızca"),
                    correctAnswerIndex = 2
                ),
                QuizQuestion(
                    question = "Mücahid telefonunda en çok hangi uygulamayı kullanır?",
                    options = listOf("Instagram", "Telegram", "Spotify", "WhatsApp"),
                    correctAnswerIndex = 3
                ),
                QuizQuestion(
                    question = "Mücahid sabah insanı mı gece insanı mı?",
                    options = listOf("Sabah", "Gece", "Her ikisi", "Hiçbiri"),
                    correctAnswerIndex = 1
                ),
                QuizQuestion(
                    question = "Mücahid’in en sevdiği tatlı hangisi?",
                    options = listOf("Baklava", "Sütlaç", "Künefe", "Tiramisu"),
                    correctAnswerIndex = 0
                ),
                QuizQuestion(
                    question = "Mücahid’in bilgisayar markası nedir?",
                    options = listOf("HP", "Dell", "Mac", "Asus"),
                    correctAnswerIndex = 1
                ),
                QuizQuestion(
                    question = "Mücahid en çok hangi platformda video izler?",
                    options = listOf("YouTube", "Netflix", "Twitch", "BluTV"),
                    correctAnswerIndex = 0
                ),
                QuizQuestion(
                    question = "Mücahid’in en sevdiği ders neydi?",
                    options = listOf("Matematik", "Tarih", "Beden Eğitimi", "Bilgisayar"),
                    correctAnswerIndex = 3
                ),
                QuizQuestion(
                    question = "Mücahid spor yaparken ne dinler?",
                    options = listOf("Podcast", "Rock müzik", "Rap müzik", "Hiçbir şey"),
                    correctAnswerIndex = 2
                ),
                QuizQuestion(
                    question = "Mücahid’in en sevdiği kitap türü nedir?",
                    options = listOf("Tarih", "Fantastik", "Polisiye", "Kişisel Gelişim"),
                    correctAnswerIndex = 1
                ),
                QuizQuestion(
                    question = "Mücahid’in doğum günü hangi ayda?",
                    options = listOf("Ocak", "Mart", "Nisan", "Haziran"),
                    correctAnswerIndex = 2
                ),
                QuizQuestion(
                    question = "Mücahid'in favori dizisi hangisidir?",
                    options = listOf("Breaking Bad", "Sherlock", "La Casa de Papel", "The Office"),
                    correctAnswerIndex = 1
                ),
                QuizQuestion(
                    question = "Mücahid bir gününü nasıl geçirir?",
                    options = listOf("Kod yazar", "Gezer", "Uyur", "Film izler"),
                    correctAnswerIndex = 0
                ),
                QuizQuestion(
                    question = "Mücahid hangi mevsimi sever?",
                    options = listOf("Yaz", "Kış", "İlkbahar", "Sonbahar"),
                    correctAnswerIndex = 2
                ),
                QuizQuestion(
                    question = "Mücahid’in kahvaltıda en sevdiği içecek nedir?",
                    options = listOf("Çay", "Süt", "Meyve suyu", "Kahve"),
                    correctAnswerIndex = 0
                ),
                QuizQuestion(
                    question = "Mücahid favori telefon markası?",
                    options = listOf("Samsung", "Apple", "Xiaomi", "OnePlus"),
                    correctAnswerIndex = 1
                ),
                QuizQuestion(
                    question = "Mücahid’in en çok vakit geçirdiği yer neresidir?",
                    options = listOf("Kütüphane", "Kafeler", "Ev", "Ofis"),
                    correctAnswerIndex = 2
                ),
                QuizQuestion(
                    question = "Mücahid’in üniversite bölümü nedir?",
                    options = listOf("Makine Mühendisliği", "Yazılım Mühendisliği", "Elektrik-Elektronik", "Endüstri Mühendisliği"),
                    correctAnswerIndex = 1
                ),
                QuizQuestion(
                    question = "Mücahid’in ilk cep telefonu markası neydi?",
                    options = listOf("Nokia", "Samsung", "Sony Ericsson", "iPhone"),
                    correctAnswerIndex = 0
                ),
                QuizQuestion(
                    question = "Mücahid’in günlük motivasyon kaynağı nedir?",
                    options = listOf("Müzik", "Kahve", "Yürüyüş", "Kitap"),
                    correctAnswerIndex = 1
                ),
                QuizQuestion(
                    question = "Mücahid’in en büyük hedefi nedir?",
                    options = listOf("Yurt dışında yaşamak", "Kendi şirketini kurmak", "Yazar olmak", "Ünlü olmak"),
                    correctAnswerIndex = 1
                ),
                QuizQuestion(
                    question = "Mücahid en çok hangi hayvanı sever?",
                    options = listOf("Kedi", "Köpek", "Kuş", "Balık"),
                    correctAnswerIndex = 0
                )
            )
        )
    )
}
