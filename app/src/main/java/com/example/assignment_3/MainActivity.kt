package com.example.assignment_3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.assignment_3.ui.screens.HistoryDetailScreen
import com.example.assignment_3.ui.screens.HistoryScreen
import com.example.assignment_3.ui.screens.MainScreen
import com.example.assignment_3.ui.screens.ManagerScreen
import com.example.assignment_3.ui.screens.RestockScreen
import com.example.assignment_3.ui.theme.Assignment_3Theme
import com.example.assignment_3.viewmodel.CashRegisterViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Assignment_3Theme {
                CashRegisterApp()
            }
        }
    }
}

@Composable
fun CashRegisterApp() {
    val viewModel: CashRegisterViewModel = viewModel()
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "main") {
        composable("main") {
            MainScreen(
                viewModel = viewModel,
                onManagerClick = { navController.navigate("manager") }
            )
        }

        composable("manager") {
            ManagerScreen(
                onHistoryClick = { navController.navigate("history") },
                onRestockClick = { navController.navigate("restock") },
                onBackClick = { navController.popBackStack() }
            )
        }

        composable("history") {
            HistoryScreen(
                viewModel = viewModel,
                onBackClick = { navController.popBackStack() },
                onItemClick = { index -> 
                    navController.navigate("history_detail/$index")
                }
            )
        }

        composable(
            route = "history_detail/{index}",
            arguments = listOf(navArgument("index") { type = NavType.IntType })
        ) { backStackEntry ->
            val index = backStackEntry.arguments?.getInt("index") ?: 0
            HistoryDetailScreen(
                index = index,
                viewModel = viewModel,
                onBackClick = { navController.popBackStack() }
            )
        }

        composable("restock") {
            RestockScreen(
                viewModel = viewModel,
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}
