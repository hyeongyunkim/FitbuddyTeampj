package com.example.fitbuddy

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class UserData(
    val email: String = "",
    val name: String = "",
    val height: String = "",
    val weight: String = "",
    val gender: String = "",
    val goals: Set<String> = emptySet()
)

class UserViewModel : ViewModel() {
    private val _userData = MutableStateFlow(UserData())
    val userData: StateFlow<UserData> = _userData.asStateFlow()

    fun updateUserData(data: UserData) {
        _userData.value = data
    }

    fun updateWeight(weight: String) {
        _userData.value = _userData.value.copy(weight = weight)
    }
}