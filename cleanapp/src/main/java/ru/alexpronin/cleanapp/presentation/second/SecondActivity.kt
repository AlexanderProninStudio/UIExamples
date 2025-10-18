package ru.alexpronin.cleanapp.presentation.second

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import ru.alexpronin.cleanapp.databinding.ActivitySecondBinding
import ru.alexpronin.cleanapp.domain.usecase.GetTextUseCase
import ru.alexpronin.cleanapp.data.repository.TextRepositoryImpl
import ru.alexpronin.cleanapp.presentation.third.ThirdActivity

class SecondActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySecondBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySecondBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val useCase = GetTextUseCase(TextRepositoryImpl())
        binding.textView.text = useCase(2).content

        binding.buttonNext.setOnClickListener {
            startActivity(Intent(this, ThirdActivity::class.java))
        }
    }
}
