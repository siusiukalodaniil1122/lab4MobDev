package com.example.lab1

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

@Composable
fun ProfileNavigationScreen(
    viewModel: MainViewModel,
    modifier: Modifier = Modifier
) {
    val navController = rememberNavController()
    val ordersViewModel: OrdersViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = "profile_main",
        modifier = modifier
    ) {
        composable("profile_main") {
            ProfileScreen(
                text = viewModel.profileText,
                onButtonClick = { viewModel.changeProfileText() },
                onManageOrdersClick = {
                    navController.navigate("orders_management")
                },
                modifier = Modifier
            )
        }

        composable("orders_management") {
            OrdersManagementScreen(
                viewModel = ordersViewModel,
                onBackClick = { navController.navigateUp() },
                onAddOrderClick = { navController.navigate("add_order") },
                onEditOrderClick = { orderId ->
                    navController.navigate("edit_order/$orderId")
                },
                modifier = Modifier
            )
        }

        composable("add_order") {
            AddEditOrderScreen(
                viewModel = ordersViewModel,
                orderId = null,
                onBackClick = { navController.navigateUp() },
                modifier = Modifier
            )
        }

        composable(
            route = "edit_order/{orderId}",
            arguments = listOf(navArgument("orderId") { type = NavType.IntType })
        ) { backStackEntry ->
            val orderId = backStackEntry.arguments?.getInt("orderId")
            AddEditOrderScreen(
                viewModel = ordersViewModel,
                orderId = orderId,
                onBackClick = { navController.navigateUp() },
                modifier = Modifier
            )
        }
    }
}