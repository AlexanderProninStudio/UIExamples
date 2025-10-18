package ru.alexpronin.cleanapp.data.repository

import ru.alexpronin.cleanapp.domain.model.Text

class TextRepositoryImpl {
    fun getText(screen: Int): Text {
        return when(screen) {
            1 -> Text("Экран 1: findViewById (Clean)")
            2 -> Text("Экран 2: ViewBinding (Clean)")
            else -> Text("Экран 3: Compose (Clean)")
        }
    }
}
