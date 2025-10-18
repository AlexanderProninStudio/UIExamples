package ru.alexpronin.cleanapp.domain.usecase

import ru.alexpronin.cleanapp.domain.model.Text
import ru.alexpronin.cleanapp.data.repository.TextRepositoryImpl

class GetTextUseCase(private val repository: TextRepositoryImpl) {
    operator fun invoke(screen: Int): Text = repository.getText(screen)
}
