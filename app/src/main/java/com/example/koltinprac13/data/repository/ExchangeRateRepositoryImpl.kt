package com.example.koltinprac13.data.repository

import com.example.koltinprac13.domain.model.ExchangeRate
import com.example.koltinprac13.domain.repository.ExchangeRateRepository
import java.util.Calendar
import java.util.Locale

import kotlin.random.Random

class ExchangeRateRepositoryImpl : ExchangeRateRepository {

    private var currentRate = 91.25

    override suspend fun getCurrentRate(): ExchangeRate {
        return ExchangeRate(
            currentRate = currentRate,
            previousRate = currentRate, // по умолчанию
            lastUpdateTime = getCurrentTime(),
            isIncreasing = false
        )
    }

    override suspend fun updateRate(): ExchangeRate {
        val previousRate = currentRate
        val newRate = (90.5 + (Random.nextDouble() * 4.0 - 2.0))
        currentRate = String.format(Locale.US, "%.2f", newRate).toDouble()

        return ExchangeRate(
            currentRate = currentRate,
            previousRate = previousRate,
            lastUpdateTime = getCurrentTime(),
            isIncreasing = currentRate > previousRate
        )
    }

    private fun getCurrentTime(): String {
        val cal = Calendar.getInstance()
        return String.format(
            Locale.US,
            "%02d:%02d:%02d",
            cal.get(Calendar.HOUR_OF_DAY),
            cal.get(Calendar.MINUTE),
            cal.get(Calendar.SECOND)
        )
    }
}