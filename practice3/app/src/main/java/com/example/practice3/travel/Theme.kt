package com.example.practice3.travel

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable

@Composable
fun TravelTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = if (isSystemInDarkTheme()) darkPalette else lightPalette,
        typography = travelTypography,
        shapes = travelShapes,
        content = content
    )
}

