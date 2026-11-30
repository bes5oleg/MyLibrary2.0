package com.example.mylibrary.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LibraryColorScheme = lightColorScheme(
    primary = LibraryBrown,
    onPrimary = Color.White,

    primaryContainer = LibraryBeige,
    onPrimaryContainer = LibraryDarkBrown,

    secondary = LibraryDarkBrown,
    onSecondary = Color.White,

    secondaryContainer = LibraryBeige,
    onSecondaryContainer = LibraryDarkBrown,

    background = LibraryCream,
    onBackground = LibraryDarkBrown,

    surface = LibraryWhite,
    onSurface = LibraryDarkBrown,

    surfaceVariant = LibraryBeige,
    onSurfaceVariant = LibraryBrown,

    tertiary = LibraryGold,
    error = LibraryRed
)

@Composable
fun MyLibraryTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = LibraryColorScheme,
        typography = Typography,
        content = content
    )
}