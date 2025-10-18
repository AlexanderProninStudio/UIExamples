package ru.alexpronin.simpleapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import ru.alexpronin.simpleapp.databinding.ActivitySecondBinding

class SecondActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySecondBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySecondBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.textView.text = "Экран 2: ViewBinding"
        binding.buttonNext.setOnClickListener {
            startActivity(Intent(this, ThirdActivity::class.java))
        }
    }
}
