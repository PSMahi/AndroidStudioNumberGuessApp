package com.example.numberguessapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    private var randomNumber = Random.nextInt(1, 101)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etGuess = findViewById<EditText>(R.id.etGuess)
        val btnGuess = findViewById<Button>(R.id.btnGuess)
        val tvResult = findViewById<TextView>(R.id.tvResult)

        btnGuess.setOnClickListener {
            val guessText = etGuess.text.toString()

            if (guessText.isEmpty()) {
                tvResult.text = "Please enter a number"
                return@setOnClickListener
            }

            val guess = guessText.toInt()

            when {
                guess < randomNumber -> tvResult.text = "Too Low!"
                guess > randomNumber -> tvResult.text = "Too High!"
                else -> tvResult.text = "Correct! 🎉"
            }
        }
    }
}
