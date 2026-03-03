package com.example.koltinprac13.domain.usecase

import com.example.koltinprac13.domain.model.ExchangeRate
import com.example.koltinprac13.domain.repository.ExchangeRateRepository

class UpdateExchangeRateUseCase(
    private val repository: ExchangeRateRepository
) {
    suspend operator fun invoke(): ExchangeRate = repository.updateRate()
}