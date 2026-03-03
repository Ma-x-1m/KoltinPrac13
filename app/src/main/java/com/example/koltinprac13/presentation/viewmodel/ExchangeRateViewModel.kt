package com.example.koltinprac13.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.lifecycle.viewModelScope
import com.example.koltinprac13.domain.usecase.UpdateExchangeRateUseCase
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

class ExchangeRateViewModel(
    private val updateExchangeRateUseCase: UpdateExchangeRateUseCase
) : ViewModel() {

    private val _exchangeRate = MutableStateFlow(com.example.koltinprac13.domain.model.ExchangeRate(
        currentRate = 91.25,
        previousRate = 91.25,
        lastUpdateTime = "00:00:00",
        isIncreasing = false
    ))
    val exchangeRate: StateFlow<com.example.koltinprac13.domain.model.ExchangeRate> = _exchangeRate.asStateFlow()

    private var autoUpdateJob: Job? = null

    init {
        startAutoUpdate()
    }

    fun updateRate() {
        viewModelScope.launch {
            val newRate = updateExchangeRateUseCase()
            _exchangeRate.value = newRate
        }
    }

    private fun startAutoUpdate() {
        autoUpdateJob?.cancel()
        autoUpdateJob = viewModelScope.launch {
            while (isActive) {
                delay(5000)
                updateRate()
            }
        }
    }

    override fun onCleared() {
        super.onCleared()
        autoUpdateJob?.cancel()
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val repository = com.example.koltinprac13.data.repository.ExchangeRateRepositoryImpl()
                val useCase = com.example.koltinprac13.domain.usecase.UpdateExchangeRateUseCase(repository)
                ExchangeRateViewModel(useCase)
            }
        }
    }
}