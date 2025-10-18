package ru.alexpronin.cleanapp.presentation.third

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import ru.alexpronin.cleanapp.domain.usecase.GetTextUseCase
import ru.alexpronin.cleanapp.data.repository.TextRepositoryImpl


class ThirdActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val useCase = GetTextUseCase(TextRepositoryImpl())
        val initialText = useCase(3).content
        setContent {
            ThirdScreen(initialText)
        }
    }
}

@Composable
fun ThirdScreen(initialText: String) {
    var text by remember { mutableStateOf(initialText) }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = text, style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = { text = "Кнопка нажата (Compose)" }) {
            Text("Нажми меня")
        }
    }
}

