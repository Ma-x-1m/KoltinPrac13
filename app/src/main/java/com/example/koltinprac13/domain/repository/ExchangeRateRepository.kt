package com.example.koltinprac13.domain.repository

import com.example.koltinprac13.domain.model.ExchangeRate

interface ExchangeRateRepository {
    suspend fun getCurrentRate(): ExchangeRate
    suspend fun updateRate(): ExchangeRate
}