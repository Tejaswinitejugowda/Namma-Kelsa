package com.example.nammakelsa.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.nammakelsa.screens.customer.CustomerDashboardScreen
import com.example.nammakelsa.screens.start.StartScreen
import com.example.nammakelsa.screens.worker.WorkerDashboardScreen
import com.example.nammakelsa.screens.worker.WorkerProfileScreen
import com.example.nammakelsa.screens.worker.WorkPhotosScreen
import androidx.navigation.NavType
import androidx.navigation.navArgument
import com.google.gson.Gson
import com.example.nammakelsa.model.Worker
import com.example.nammakelsa.screens.customer.WorkerDetailScreen

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "start"
    ) {

        composable("start") {
            StartScreen(navController)
        }

        composable("worker_dashboard") {
            WorkerDashboardScreen(navController)
        }

        composable("customer_dashboard") {
            CustomerDashboardScreen(navController)
        }

        composable("worker_profile") {
            WorkerProfileScreen()
        }

        composable("work_photos") {
            WorkPhotosScreen()
        }

        composable(
            route = "worker_detail/{workerJson}",

            arguments = listOf(
                navArgument("workerJson") {
                    type = NavType.StringType
                }
            )
        ) { backStackEntry ->

            val workerJson =
                backStackEntry.arguments
                    ?.getString("workerJson") ?: ""

            val worker =
                Gson().fromJson(
                    workerJson,
                    Worker::class.java
                )

            WorkerDetailScreen(worker)
        }
    }
}