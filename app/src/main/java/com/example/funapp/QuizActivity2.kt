package com.example.funapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class QuizActivity2 : AppCompatActivity() {

    private lateinit var questions: List<Flashcard>
    private var currentIndex = 0
    private var score = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quiz)

        val txtQuestion = findViewById<TextView>(R.id.txtQuestion)
        val txtFeedback = findViewById<TextView>(R.id.txtFeedback)
        val btnHack = findViewById<Button>(R.id.btnHack)
        val btnMyth = findViewById<Button>(R.id.btnMyth)
        val btnNext = findViewById<Button>(R.id.btnNext)

        questions = listOf(
            Flashcard("Putting phone in rice fixes water damage", false, "Rice doesn't work well."),
            Flashcard("Keyboard shortcuts save time", true, "They improve efficiency."),
            Flashcard("Cracking knuckles causes arthritis", false, "No proof."),
            Flashcard("Drinking water helps focus", true, "Hydration improves thinking.")
        )

        fun loadQuestion() {
            txtQuestion.text = questions[currentIndex].statement
            txtFeedback.text = ""
        }

        fun checkAnswer(answer: Boolean) {
            if (answer == questions[currentIndex].isHack) {
                txtFeedback.text = getString(R.string.feedback_correct)
                score++
            } else {
                txtFeedback.text = getString(R.string.feedback_wrong, questions[currentIndex].explanation)
            }
        }

        btnHack.setOnClickListener { checkAnswer(true) }
        btnMyth.setOnClickListener { checkAnswer(false) }

        btnNext.setOnClickListener {
            currentIndex++
            if (currentIndex < questions.size) {
                loadQuestion()
            } else {
                val intent = Intent(this, ScoreActivity::class.java)
                intent.putExtra("score", score)
                intent.putExtra("total", questions.size)
                startActivity(intent)
            }
        }

        loadQuestion()
    }
}
