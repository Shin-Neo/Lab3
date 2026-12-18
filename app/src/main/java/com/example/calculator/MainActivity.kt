package com.example.calculator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.CompositionLocalProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.calculator.ui.*
import com.example.calculator.ui.theme.CalculatorTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Thanh trạng thái trong suốt, biểu tượng sáng trên nền xanh
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT)
        )
        setContent {
            val vm: CalculatorViewModel = viewModel()
            CompositionLocalProvider(
                LocalAppColors provides if (vm.darkMode) DarkPalette else LightPalette
            ) {
                CalculatorTheme(darkTheme = vm.darkMode, dynamicColor = false) {
                    AppNavigation(vm)
                }
            }
        }
    }
}