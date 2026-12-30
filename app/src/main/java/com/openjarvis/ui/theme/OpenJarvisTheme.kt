package com.openjarvis.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

object VoidColor {
    val Void950 = Color(0xFF070A12)
    val Void900 = Color(0xFF0D1220)
    val Void800 = Color(0xFF151D2D)
    val Void700 = Color(0xFF263247)
    val Void600 = Color(0xFF35445C)

    val Violet = Color(0xFF8B5CF6)
    val VioletDim = Color(0xFF6D43C4)
    val Cyan = Color(0xFF22D3EE)
    val Green = Color(0xFF22C55E)
    val Amber = Color(0xFFF59E0B)
    val Red = Color(0xFFEF4444)

    val TextPrimary = Color(0xFFF8FAFC)
    val TextSecondary = Color(0xFFB8C4D6)
    val TextDisabled = Color(0xFF718096)

    val BorderGlow = Color(0xFF7654D8)
    val BorderSubtle = Color(0xFF29364A)
}

private val OpenJarvisColors = darkColorScheme(
    primary = VoidColor.Violet,
    onPrimary = Color.White,
    secondary = VoidColor.Cyan,
    onSecondary = VoidColor.Void950,
    background = VoidColor.Void950,
    onBackground = VoidColor.TextPrimary,
    surface = VoidColor.Void900,
    onSurface = VoidColor.TextPrimary,
    surfaceVariant = VoidColor.Void800,
    onSurfaceVariant = VoidColor.TextSecondary,
    error = VoidColor.Red,
    onError = Color.White
)

@Composable
fun OpenJarvisTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = OpenJarvisColors,
        content = content
    )
}
