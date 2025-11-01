package com.example.fitbuddy

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import com.example.fitbuddy.ui.theme.FitBuddyTheme

@Composable
fun FitBuddyApp() {
    FitBuddyTheme {
        Surface(color = MaterialTheme.colorScheme.surface) {
            SignUpScreen()
        }
    }
}
