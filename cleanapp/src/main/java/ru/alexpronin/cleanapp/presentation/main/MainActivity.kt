package ru.alexpronin.cleanapp.presentation.main

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import ru.alexpronin.cleanapp.R
import ru.alexpronin.cleanapp.domain.usecase.GetTextUseCase
import ru.alexpronin.cleanapp.data.repository.TextRepositoryImpl
import ru.alexpronin.cleanapp.presentation.second.SecondActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val useCase = GetTextUseCase(TextRepositoryImpl())
        val text = useCase(1).content

        val textView: TextView = findViewById(R.id.textView)
        val btn = findViewById<Button>(R.id.buttonNext)
        textView.text = text

        btn.setOnClickListener {
            startActivity(Intent(this, SecondActivity::class.java))
        }
    }
}
