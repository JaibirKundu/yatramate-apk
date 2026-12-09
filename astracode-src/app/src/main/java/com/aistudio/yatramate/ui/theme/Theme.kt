package com.aistudio.yatramate.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val AppDarkColors = darkColorScheme(
    primary = Color(0xFFFFB300),
    background = Color(0xFF070B14),
    surface = Color(0xFF0F172A),
    onPrimary = Color(0xFF070B14),
    onBackground = Color(0xFFEBF4FF),
    onSurface = Color(0xFFEBF4FF)
)

private val AppLightColors = lightColorScheme(
    primary = Color(0xFF00677D),
    background = Color(0xFFF6FAFE),
    surface = Color(0xFFFFFFFF),
    onPrimary = Color.White,
    onBackground = Color(0xFF0F172A),
    onSurface = Color(0xFF0F172A)
)

@Composable
fun GeneratedAppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val context = LocalContext.current
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> AppDarkColors
        else -> AppLightColors
    }
    MaterialTheme(colorScheme = colorScheme, content = content)
}