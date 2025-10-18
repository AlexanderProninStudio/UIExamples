package ru.alexpronin.cleanapp.presentation.third

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import ru.alexpronin.cleanapp.domain.usecase.GetTextUseCase
import ru.alexpronin.cleanapp.data.repository.TextRepositoryImpl


class ThirdActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val useCase = GetTextUseCase(TextRepositoryImpl())
        val text = useCase(3).content
        setContent {
            ThirdScreen(text)
        }
    }
}

@Composable
fun ThirdScreen(text: String) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(text = text, style = MaterialTheme.typography.headlineMedium)
    }
}
