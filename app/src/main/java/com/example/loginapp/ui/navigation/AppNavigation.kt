package com.example.loginapp.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.loginapp.ui.screens.HomeScreen
import com.example.loginapp.ui.screens.LoginScreen
import com.example.loginapp.ui.screens.RegisterScreen
import com.example.loginapp.ui.viewmodel.AuthViewModel

@Composable
fun AppNavigation(navController: NavHostController, authViewModel: AuthViewModel = viewModel()) {
    NavHost(navController = navController, startDestination = "login") {
        composable("login") {
            val errorMessage by authViewModel.errorMessage.collectAsState()

            LoginScreen(
                onLoginClick = { identifier, password ->
                    authViewModel.login(identifier, password) { success ->
                        if (success) {
                            navController.navigate("home") {
                                popUpTo("login") { inclusive = true }
                            }
                        }
                    }
                },
                onNavigateToRegister = { navController.navigate("register") },
                errorMessage = errorMessage,
                onClearError = { authViewModel.clearError() }
            )
        }
        composable("register") {
            val errorMessage by authViewModel.errorMessage.collectAsState()

            RegisterScreen(
                onRegisterClick = { username, email, password ->
                    authViewModel.register(username, email, password) { success ->
                        if (success) {
                            navController.navigate("home") {
                                popUpTo("login") { inclusive = true }
                            }
                        }
                    }
                },
                onNavigateToLogin = { navController.popBackStack() },
                errorMessage = errorMessage,
                onClearError = { authViewModel.clearError() }
            )
        }
        composable("home") {
            val users by authViewModel.users.collectAsState()
            HomeScreen(
                users = users,
                onLogout = {
                    authViewModel.logout()
                    navController.navigate("login") {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }
    }
}