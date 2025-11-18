package com.example.myapplication.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.myapplication.ui.screens.AddItemScreen
import com.example.myapplication.ui.screens.HomeScreen
import com.example.myapplication.viewmodel.ConsumptionViewModel

object Routes {
    const val HOME = "home"
    const val ADD_ITEM = "add_item"
}

@Composable
fun ConsumptionNavigation(
    navController: NavHostController,
    viewModel: ConsumptionViewModel = viewModel()
) {
    NavHost(
        navController = navController,
        startDestination = Routes.HOME
    ) {
        composable(Routes.HOME) {
            HomeScreen(
                viewModel = viewModel,
                onNavigateToAdd = {
                    navController.navigate(Routes.ADD_ITEM)
                }
            )
        }
        
        composable(Routes.ADD_ITEM) {
            AddItemScreen(
                viewModel = viewModel,
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}