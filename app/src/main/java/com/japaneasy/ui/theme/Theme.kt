package com.japaneasy.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = CrimsonRed,
    onPrimary = WhiteText,
    secondary = GoldAccent,
    onSecondary = NavyDeep,
    background = NavyDeep,
    onBackground = WhiteText,
    surface = NavySurface,
    onSurface = WhiteText,
    surfaceVariant = NavyCard,
    onSurfaceVariant = GrayMuted,
    error = RedWrong,
    tertiary = GreenSuccess
)

@Composable
fun JapanEasyTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = DarkColorScheme,
        typography = Typography,
        content = content
    )
}
