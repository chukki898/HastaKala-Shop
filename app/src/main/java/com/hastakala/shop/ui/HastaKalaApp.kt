package com.hastakala.shop.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.hastakala.shop.ui.navigation.Route
import com.hastakala.shop.ui.screens.AddSaleScreen
import com.hastakala.shop.ui.screens.DashboardScreen
import com.hastakala.shop.ui.screens.HomeScreen
import com.hastakala.shop.ui.screens.IncomeScreen
import com.hastakala.shop.ui.theme.AppGradients

@Composable
fun HastaKalaApp() {
    val navController = rememberNavController()
    AppNavHost(navController)
}

@Composable
private fun AppNavHost(navController: NavHostController) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(AppGradients.hero),
    ) {
        // Subtle texture layer gives depth while keeping the UI minimal.
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(AppGradients.texture),
        )
        NavHost(
            navController = navController,
            startDestination = Route.Splash.path,
            enterTransition = { androidx.compose.animation.fadeIn(animationSpec = androidx.compose.animation.core.tween(300)) },
            exitTransition = { androidx.compose.animation.fadeOut(animationSpec = androidx.compose.animation.core.tween(300)) },
        ) {
            composable(Route.Splash.path) {
                com.hastakala.shop.ui.screens.SplashScreen(onSplashFinished = {
                    navController.navigate(Route.Home.path) {
                        popUpTo(Route.Splash.path) { inclusive = true }
                    }
                })
            }
            composable(Route.Home.path) {
                HomeScreen(
                    onAddSale = { navController.navigate(Route.AddSale.path) },
                    onAnalytics = { navController.navigate(Route.Dashboard.path) },
                    onIncome = { navController.navigate(Route.Income.path) },
                )
            }
            composable(Route.AddSale.path) {
                AddSaleScreen(onBack = { navController.popBackStack() })
            }
            composable(Route.Dashboard.path) {
                DashboardScreen(onBack = { navController.popBackStack() })
            }
            composable(Route.Income.path) {
                IncomeScreen(onBack = { navController.popBackStack() })
            }
        }
    }
}

