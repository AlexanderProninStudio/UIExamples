package ru.alexpronin.simpleapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val textView: TextView = findViewById(R.id.textView)
        val btn = findViewById<Button>(R.id.buttonNext)
        textView.text = "Экран 1: findViewById"

        btn.setOnClickListener {
            startActivity(Intent(this, SecondActivity::class.java))
        }
    }
}
