package com.example.koltinprac13.domain.model

data class ExchangeRate(
    val currentRate: Double,
    val previousRate: Double,
    val lastUpdateTime: String,
    val isIncreasing: Boolean
)