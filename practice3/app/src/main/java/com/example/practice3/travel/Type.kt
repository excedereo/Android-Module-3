package com.example.practice3.travel

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.sp
import com.example.practice3.R

private val manrope = FontFamily(Font(R.font.manrope))

internal val travelTypography = Typography(
    headlineSmall = TextStyle(fontFamily = manrope, fontSize = 26.sp, lineHeight = 34.sp),
    bodyLarge = TextStyle(fontFamily = manrope, fontSize = 16.sp, lineHeight = 24.sp),
    labelLarge = TextStyle(fontFamily = manrope, fontSize = 14.sp, lineHeight = 20.sp)
)

