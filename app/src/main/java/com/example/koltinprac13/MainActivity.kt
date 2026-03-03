package com.example.koltinprac13

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.koltinprac13.presentation.ui.theme.ExchangeRateAppTheme
import com.example.koltinprac13.presentation.ui.theme.ExchangeRateScreen


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ExchangeRateAppTheme {
                ExchangeRateScreen()
            }
        }
    }
}