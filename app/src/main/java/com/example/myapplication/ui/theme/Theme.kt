package com.example.myapplication.ui.theme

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
    primary = Primary,
    onPrimary = Color(0xFF1e3700),
    primaryContainer = Color(0xFF334e0e),
    onPrimaryContainer = Color(0xFFcdeda4),
    secondary = Secondary,
    onSecondary = Color(0xFF2b331f),
    secondaryContainer = Color(0xFF404933),
    onSecondaryContainer = Color(0xFFdbe7c8),
    tertiary = Tertiary,
    onTertiary = Color(0xFF003734),
    tertiaryContainer = Color(0xFF1e4e4b),
    onTertiaryContainer = Color(0xFFbcece7),
    background = Color(0xFF12140e),
    onBackground = Color(0xFFe3e3d9),
    surface = Color(0xFF12140e),
    onSurface = Color(0xFFe3e3d9),
    surfaceVariant = Color(0xFF44483d),
    onSurfaceVariant = Color(0xFFc4c8ba),
)

private val LightColorScheme = lightColorScheme(
    primary = Primary_Light,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFcdeda4),
    onPrimaryContainer = Color(0xFF102000),
    secondary = Secondary_Light,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFdbe7c8),
    onSecondaryContainer = Color(0xFF151e0b),
    tertiary = Tertiary_Light,
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFbcece7),
    onTertiaryContainer = Color(0xFF00201e),
    background = Color(0xFFf9faef),
    onBackground = Color(0xFF1a1c16),
    surface = Color(0xFFf9faef),
    onSurface = Color(0xFF1a1c16),
    surfaceVariant = Color(0xFFe1e4d5),
    onSurfaceVariant = Color(0xFF44483d),
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Set to false to use custom colors instead of system dynamic colors
    dynamicColor: Boolean = false,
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
