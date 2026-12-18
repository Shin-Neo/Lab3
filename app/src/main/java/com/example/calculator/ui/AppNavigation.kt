package com.example.calculator.ui

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument

@Composable
fun AppNavigation(vm: CalculatorViewModel) {
    val nav = rememberNavController()
    NavHost(nav, startDestination = "calculator") {
        composable("calculator") {
            CalculatorScreen(vm,
                onHistory = { nav.navigate("history") },
                onDetail = { nav.navigate("detail/$it") })
        }
        composable("history") {
            HistoryScreen(vm,
                onBack = { nav.popBackStack() },
                onDetail = { nav.navigate("detail/$it") })
        }
        composable(
            "detail/{id}",
            arguments = listOf(navArgument("id") { type = NavType.LongType })
        ) { entry ->
            DetailScreen(vm,
                id = entry.arguments?.getLong("id") ?: -1L,
                onBack = { nav.popBackStack() },
                onReuse = {
                    vm.requestReuse(it)
                    nav.popBackStack("calculator", inclusive = false)
                })
        }
    }
}