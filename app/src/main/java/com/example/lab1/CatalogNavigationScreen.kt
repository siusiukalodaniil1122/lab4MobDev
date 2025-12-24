package com.example.lab1

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun CatalogNavigationScreen(
    viewModel: MainViewModel,
    modifier: Modifier = Modifier
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "catalog_main",
        modifier = modifier
    ) {
        composable("catalog_main") {
            CatalogScreen(
                products = viewModel.products,
                onProductClick = { productId ->
                    navController.navigate("product_details/$productId")
                },
                modifier = Modifier
            )
        }

        composable("product_details/{productId}") { backStackEntry ->
            val productId = backStackEntry.arguments?.getString("productId")?.toIntOrNull() ?: 0
            val product = viewModel.products.find { it.id == productId }

            if (product != null) {
                ProductDetailsScreen(
                    product = product,
                    onBackClick = { navController.navigateUp() },
                    modifier = Modifier
                )
            }
        }
    }
}