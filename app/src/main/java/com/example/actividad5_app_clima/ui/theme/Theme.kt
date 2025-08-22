package com.example.actividad5_app_clima.ui.theme

import android.app.Activity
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

private val DarkColorScheme = darkColorScheme(
    primary = UpdsBlue,
    onPrimary = Color.White,
    primaryContainer = UpdsDarkBlue,
    onPrimaryContainer = Color.White,
    secondary = UpdsGold,
    onSecondary = Color.White,
    secondaryContainer = UpdsDarkGold,
    onSecondaryContainer = Color.White,
    tertiary = UpdsLightBlue,
    onTertiary = Color.White,
    background = BackgroundDark,
    onBackground = Color.White,
    surface = SurfaceDark,
    onSurface = Color.White,
    surfaceVariant = UpdsNavy,
    onSurfaceVariant = UpdsLightGray,
    error = WeatherRed,
    onError = Color.White,
    errorContainer = Color(0xFF7F1D1D),
    onErrorContainer = Color(0xFFFECACA)
)

private val LightColorScheme = lightColorScheme(
    primary = UpdsBlue,
    onPrimary = Color.White,
    primaryContainer = UpdsLightBlue,
    onPrimaryContainer = Color.White,
    secondary = UpdsGold,
    onSecondary = Color.White,
    secondaryContainer = UpdsLightGold,
    onSecondaryContainer = UpdsNavy,
    tertiary = UpdsLightBlue,
    onTertiary = Color.White,
    background = BackgroundLight,
    onBackground = TextPrimary,
    surface = SurfaceLight,
    onSurface = TextPrimary,
    surfaceVariant = UpdsOffWhite,
    onSurfaceVariant = TextSecondary,
    error = WeatherRed,
    onError = Color.White,
    errorContainer = Color(0xFFFEE2E2),
    onErrorContainer = Color(0xFF991B1B)
)

@Composable
fun Actividad5_app_climaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = false, // Desactivado para usar colores personalizados de la UPDS
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}