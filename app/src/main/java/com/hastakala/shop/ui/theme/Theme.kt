package com.hastakala.shop.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

private val DarkColors = darkColorScheme(
    primary = AccentPurple,
    secondary = AccentBlue,
    tertiary = AccentOrange,
    background = Ink,
    surface = Surface0,
    onPrimary = Color.White,
    onSecondary = Color.Black,
    onTertiary = Color.Black,
    onBackground = TextHigh,
    onSurface = TextHigh,
)

object AppGradients {
    val hero: Brush = Brush.linearGradient(
        colors = listOf(Color(0xFF080911), Color(0xFF141631), Color(0xFF1A1D3A)),
    )
    val texture: Brush = Brush.radialGradient(
        colors = listOf(AccentPurple.copy(alpha = 0.22f), Color.Transparent),
        radius = 900f,
    )
    val accent: Brush = Brush.linearGradient(listOf(AccentPurple, AccentCyan))
    val accentWarm: Brush = Brush.linearGradient(listOf(AccentOrange, AccentPink))
}

@Composable
fun HastaKalaTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = DarkColors,
        typography = androidx.compose.material3.Typography(
            headlineLarge = TextStyle(
                fontFamily = FontFamily.Default,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 34.sp,
                color = TextHigh,
            ),
            headlineMedium = TextStyle(
                fontFamily = FontFamily.Default,
                fontWeight = FontWeight.Bold,
                fontSize = 26.sp,
                color = TextHigh,
            ),
            titleLarge = TextStyle(
                fontFamily = FontFamily.Default,
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp,
                color = TextHigh,
            ),
            titleMedium = TextStyle(
                fontFamily = FontFamily.Default,
                fontWeight = FontWeight.SemiBold,
                fontSize = 16.sp,
                color = TextHigh,
            ),
            bodyLarge = TextStyle(
                fontFamily = FontFamily.Default,
                fontWeight = FontWeight.Normal,
                fontSize = 16.sp,
                color = TextHigh,
            ),
            bodyMedium = TextStyle(
                fontFamily = FontFamily.Default,
                fontWeight = FontWeight.Normal,
                fontSize = 15.sp,
                color = TextMid,
            ),
        ),
        content = content,
    )
}

