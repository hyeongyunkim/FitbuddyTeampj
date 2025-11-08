package com.example.fitbuddy

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.fitbuddy.ui.screens.*
import com.example.fitbuddy.ui.theme.FitBuddyComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FitBuddyComposeTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    FitBuddyApp()
                }
            }
        }
    }
}

@Composable
fun FitBuddyApp() {
    val navController = rememberNavController()
    val userViewModel: UserViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = Screen.SignUp.route
    ) {
        composable(Screen.SignUp.route) {
            SignUpScreen(
                onSignUpSuccess = {
                    navController.navigate(Screen.UserInfo.route) {
                        popUpTo(Screen.SignUp.route) { inclusive = true }
                    }
                },
                onNavigateToLogin = {
                    navController.navigate(Screen.Main.route) {
                        popUpTo(Screen.SignUp.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.UserInfo.route) {
            UserInfoScreen(
                onComplete = { userData ->
                    userViewModel.updateUserData(userData)
                    navController.navigate(Screen.Main.route) {
                        popUpTo(Screen.UserInfo.route) { inclusive = true }
                    }
                },
                onBack = {
                    navController.navigateUp()
                }
            )
        }

        composable(Screen.Main.route) {
            val userData by userViewModel.userData.collectAsState()
            MainScreen(
                currentWeight = userData.weight,
                onExerciseClick = {
                    navController.navigate(Screen.ExerciseCategory.route)
                },
                onChatClick = {
                    navController.navigate(Screen.ChatBot.route)
                }
            )
        }

        composable(Screen.ExerciseCategory.route) {
            ExerciseCategoryScreen(
                onCategoryClick = { categoryId ->
                    navController.navigate(Screen.ExerciseList.createRoute(categoryId))
                },
                onBackToHome = {
                    navController.navigate(Screen.Main.route) {
                        popUpTo(Screen.Main.route) { inclusive = true }
                    }
                },
                onBack = {
                    navController.navigateUp()
                }
            )
        }

        composable(Screen.ExerciseList.route) { backStackEntry ->
            val category = backStackEntry.arguments?.getString("category") ?: "full_body"
            ExerciseListScreen(
                category = category,
                onBackToHome = {
                    navController.navigate(Screen.Main.route) {
                        popUpTo(Screen.Main.route) { inclusive = true }
                    }
                },
                onBack = {
                    navController.navigateUp()
                },
                onExerciseClick = { exercise ->
                    // 운동 시작 로직
                }
            )
        }

        composable(Screen.ChatBot.route) {
            ChatBotScreen(
                onBack = {
                    navController.navigateUp()
                }
            )
        }
    }
}