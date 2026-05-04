package com.example.funapp

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ScoreActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_score)

        val score = intent.getIntExtra("score", 0)
        val total = intent.getIntExtra("total", 0)

        val txtScore = findViewById<TextView>(R.id.txtScore)
        val txtMessage = findViewById<TextView>(R.id.txtMessage)

        txtScore.text = "Score: $score / $total"

        txtMessage.text = when {
            score == total -> "Master Hacker!"
            score >= total / 2 -> "Good job!"
            else -> "Stay Safe Online!"
        }
    }
}
