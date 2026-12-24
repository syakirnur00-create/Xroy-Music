package com.xroymusic.android.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val MonochromeBlack = Color(0xFF000000)
val MonochromeDarkSurface = Color(0xFF121212)
val MonochromeElevatedSurface = Color(0xFF1E1E1E)
val MonochromeGrey = Color(0xFF808080)
val MonochromeLightGrey = Color(0xFFB3B3B3)
val MonochromeWhite = Color(0xFFFFFFFF)

val XroyMonochromeColorScheme = darkColorScheme(
    primary = MonochromeWhite,
    onPrimary = MonochromeBlack,
    primaryContainer = MonochromeElevatedSurface,
    onPrimaryContainer = MonochromeWhite,
    secondary = MonochromeGrey,
    onSecondary = MonochromeBlack,
    secondaryContainer = MonochromeDarkSurface,
    onSecondaryContainer = MonochromeLightGrey,
    tertiary = MonochromeLightGrey,
    onTertiary = MonochromeBlack,
    background = MonochromeBlack,
    onBackground = MonochromeWhite,
    surface = MonochromeBlack,
    onSurface = MonochromeWhite,
    surfaceVariant = MonochromeDarkSurface,
    onSurfaceVariant = MonochromeLightGrey,
    outline = MonochromeGrey
)

@Composable
fun XroyMusicTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = XroyMonochromeColorScheme,
        content = content
    )
}
