package com.example.fitbuddy

sealed class Screen(val route: String) {
    object SignUp : Screen("signup")
    object UserInfo : Screen("userinfo")
    object Main : Screen("main")
    object ExerciseCategory : Screen("exercise_category")
    object ExerciseList : Screen("exercise_list/{category}") {
        fun createRoute(category: String) = "exercise_list/$category"
    }
    object ChatBot : Screen("chatbot")
}