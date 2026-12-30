package io.github.minoplay.spanishworkbook.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

private val Terracotta = Color(0xFFC65A2E)
private val TerracottaLight = Color(0xFFFFB59A)
private val DeepTeal = Color(0xFF0F766E)
private val TealLight = Color(0xFF7FD5CC)
private val WarmAmber = Color(0xFFD97706)
private val Cream = Color(0xFFFFF8F2)
private val Sand = Color(0xFFF5ECE3)
private val Ink = Color(0xFF231914)
private val DarkSurface = Color(0xFF1A1412)
private val DarkCard = Color(0xFF261E1B)

private val LightColors = lightColorScheme(
    primary = Terracotta,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFFFDBCE),
    onPrimaryContainer = Color(0xFF3E1403),
    secondary = DeepTeal,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFCCFBF1),
    onSecondaryContainer = Color(0xFF052E2B),
    tertiary = WarmAmber,
    onTertiary = Color.White,
    background = Cream,
    onBackground = Ink,
    surface = Cream,
    onSurface = Ink,
    surfaceVariant = Sand,
    onSurfaceVariant = Color(0xFF5D4B42),
    outline = Color(0xFFCDBAB0),
)

private val DarkColors = darkColorScheme(
    primary = TerracottaLight,
    onPrimary = Color(0xFF5C1E05),
    primaryContainer = Color(0xFF7D2E0F),
    onPrimaryContainer = Color(0xFFFFDBCE),
    secondary = TealLight,
    onSecondary = Color(0xFF003733),
    secondaryContainer = Color(0xFF0E4F4A),
    onSecondaryContainer = Color(0xFFB5F2EB),
    tertiary = Color(0xFFFBBF24),
    onTertiary = Color(0xFF422C00),
    background = DarkSurface,
    onBackground = Color(0xFFF5EAE3),
    surface = DarkSurface,
    onSurface = Color(0xFFF5EAE3),
    surfaceVariant = DarkCard,
    onSurfaceVariant = Color(0xFFD3C0B5),
    outline = Color(0xFF5B4A41),
)

private val AppTypography = Typography(
    displaySmall = TextStyle(
        fontSize = 32.sp,
        lineHeight = 38.sp,
        fontWeight = FontWeight.Bold,
        letterSpacing = (-0.5).sp,
    ),
    headlineMedium = TextStyle(
        fontSize = 24.sp,
        lineHeight = 30.sp,
        fontWeight = FontWeight.Bold,
    ),
    titleLarge = TextStyle(
        fontSize = 20.sp,
        lineHeight = 26.sp,
        fontWeight = FontWeight.SemiBold,
    ),
    titleMedium = TextStyle(
        fontSize = 16.sp,
        lineHeight = 22.sp,
        fontWeight = FontWeight.SemiBold,
    ),
    bodyLarge = TextStyle(
        fontSize = 16.sp,
        lineHeight = 22.sp,
        fontWeight = FontWeight.Normal,
    ),
    bodyMedium = TextStyle(
        fontSize = 14.sp,
        lineHeight = 20.sp,
        fontWeight = FontWeight.Normal,
    ),
    labelLarge = TextStyle(
        fontSize = 14.sp,
        lineHeight = 18.sp,
        fontWeight = FontWeight.SemiBold,
    ),
    labelMedium = TextStyle(
        fontSize = 12.sp,
        lineHeight = 16.sp,
        fontWeight = FontWeight.Medium,
    ),
)

@Composable
fun SpanishWorkbookTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = AppTypography,
        content = content,
    )
}
