package com.axhura.kdailyaed

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.axhura.kdailyaed.data.externalRepository
import com.axhura.kdailyaed.screens.Initial
import com.axhura.kdailyaed.screens.auth.Login
import com.axhura.kdailyaed.screens.auth.Register
import com.axhura.kdailyaed.screens.history.HistoryScreen
import com.axhura.kdailyaed.screens.summary.SummaryScreen
import io.github.jan.supabase.auth.status.SessionStatus

@Composable
fun MyAppNavHost(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = "initial",
    ) {
        composable("initial") {
            Initial()
        }
        composable("welcome") {
            Welcome(navigator = navController)
        }
        composable("auth-login") {
            Login(navigator = navController)
        }
        composable("auth-register") {
            Register(navigator = navController)
        }
        composable(
            route = "summary",
        ) {
            SummaryScreen(navigator = navController)
        }
        composable(
            route = "history",
        ) {
            HistoryScreen(navigator = navController)
        }
    }
}

@Composable
fun App() {
    val navController = rememberNavController()

    LaunchedEffect(Unit) {
        externalRepository.sessionStatus.collect {
            when (it) {
                is SessionStatus.Authenticated -> {
                    navController.navigate(route = "summary")
                }

                is SessionStatus.RefreshFailure -> {
                    navController.navigate(route = "auth-login")
                }

                is SessionStatus.NotAuthenticated -> {
                    if (it.isSignOut) {
                        navController.navigate(route = "auth-login")
                    } else {
                        navController.navigate(route = "welcome")
                    }
                }

                is SessionStatus.Initializing -> {
                }
            }
        }
    }
    MaterialTheme {
        MyAppNavHost(navController)
    }
}
