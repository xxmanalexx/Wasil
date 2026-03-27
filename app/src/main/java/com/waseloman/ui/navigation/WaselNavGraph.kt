package com.waseloman.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.waseloman.data.DummyDeliveryRepository
import com.waseloman.ui.screens.DeliverySummaryScreen
import com.waseloman.ui.screens.DriverJobsScreen
import com.waseloman.ui.screens.HomeScreen
import com.waseloman.ui.screens.JobDetailsScreen
import com.waseloman.ui.screens.MapPickerScreen
import com.waseloman.ui.screens.RequestDeliveryScreen
import com.waseloman.ui.screens.SplashScreen
import com.waseloman.viewmodel.DriverJobsViewModel
import com.waseloman.viewmodel.RequestDeliveryViewModel

@Composable
fun WaselNavGraph() {
    val navController = rememberNavController()
    val repository = remember { DummyDeliveryRepository() }

    val requestViewModel: RequestDeliveryViewModel = viewModel(
        factory = RequestDeliveryViewModel.Factory(repository)
    )
    val jobsViewModel: DriverJobsViewModel = viewModel(
        factory = DriverJobsViewModel.Factory(repository)
    )
    val requestState by requestViewModel.state.collectAsState()

    NavHost(navController = navController, startDestination = NavRoutes.SPLASH) {
        composable(NavRoutes.SPLASH) {
            SplashScreen {
                navController.navigate(NavRoutes.HOME) {
                    popUpTo(NavRoutes.SPLASH) { inclusive = true }
                }
            }
        }
        composable(NavRoutes.HOME) {
            HomeScreen(
                onRequestDelivery = { navController.navigate(NavRoutes.REQUEST) },
                onDeliverItem = { navController.navigate(NavRoutes.DRIVER_JOBS) }
            )
        }
        composable(NavRoutes.REQUEST) {
            RequestDeliveryScreen(
                viewModel = requestViewModel,
                onPickPickup = { navController.navigate(NavRoutes.MAP_PICKUP) },
                onPickDropOff = { navController.navigate(NavRoutes.MAP_DROPOFF) },
                onSubmitSuccess = { navController.navigate(NavRoutes.SUMMARY) }
            )
        }
        composable(NavRoutes.MAP_PICKUP) {
            MapPickerScreen(
                title = "Select Pickup Location",
                onLocationPicked = {
                    requestViewModel.setPickup(it)
                    navController.popBackStack()
                },
                onBack = { navController.popBackStack() }
            )
        }
        composable(NavRoutes.MAP_DROPOFF) {
            MapPickerScreen(
                title = "Select Drop-off Location",
                onLocationPicked = {
                    requestViewModel.setDropOff(it)
                    navController.popBackStack()
                },
                onBack = { navController.popBackStack() }
            )
        }
        composable(NavRoutes.SUMMARY) {
            val request = requestState.latestRequest
            if (request != null) {
                DeliverySummaryScreen(
                    request = request,
                    onBackHome = {
                        requestViewModel.clearLatestRequest()
                        navController.navigate(NavRoutes.HOME) {
                            popUpTo(NavRoutes.HOME) { inclusive = true }
                        }
                    }
                )
            } else {
                LaunchedEffect(Unit) { navController.popBackStack() }
            }
        }
        composable(NavRoutes.DRIVER_JOBS) {
            DriverJobsScreen(
                viewModel = jobsViewModel,
                onOpenJob = { jobId ->
                    navController.navigate(NavRoutes.jobDetails(jobId))
                }
            )
        }
        composable(
            route = NavRoutes.JOB_DETAILS,
            arguments = listOf(navArgument("jobId") { type = NavType.StringType })
        ) { backStackEntry ->
            val jobId = backStackEntry.arguments?.getString("jobId")
            LaunchedEffect(jobId) {
                if (jobId != null) jobsViewModel.loadJob(jobId)
            }
            JobDetailsScreen(
                viewModel = jobsViewModel,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
