package com.notiwizz.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import com.notiwizz.app.AppColorTheme
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = Purple80,
    secondary = PurpleGrey80,
    tertiary = Pink80
)

private val LightColorScheme = lightColorScheme(
    primary = Purple40,
    secondary = PurpleGrey40,
    tertiary = Pink40

    /* Other default colors to override
    background = Color(0xFFFFFBFE),
    surface = Color(0xFFFFFBFE),
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = Color(0xFF1C1B1F),
    onSurface = Color(0xFF1C1B1F),
    */
)

@Composable
fun NotifySoundTheme(
    colorTheme: AppColorTheme = AppColorTheme.MONO,
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        colorTheme == AppColorTheme.MONO && darkTheme -> darkColorScheme(
            primary = Color.White,
            onPrimary = Color.Black,
            background = Color(0xFF0E0E0E),
            onBackground = Color(0xFFEDEDED),
            surface = Color(0xFF161616),
            onSurface = Color(0xFFEDEDED),
            surfaceVariant = Color(0xFF242424),
            onSurfaceVariant = Color(0xFFB0B0B0),
            outlineVariant = Color(0xFF3A3A3A),
        )
        colorTheme == AppColorTheme.MONO -> lightColorScheme(
            primary = Color(0xFF111111),
            onPrimary = Color.White,
            background = Color(0xFFF7F7F7),
            onBackground = Color(0xFF111111),
            surface = Color.White,
            onSurface = Color(0xFF111111),
            surfaceVariant = Color(0xFFEBEBEB),
            onSurfaceVariant = Color(0xFF555555),
            outlineVariant = Color(0xFFD0D0D0),
        )
        darkTheme -> darkColorScheme(primary = colorTheme.seed)
        else -> colorTheme.colorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}