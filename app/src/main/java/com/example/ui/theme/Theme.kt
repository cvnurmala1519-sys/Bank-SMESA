package com.example.ui.theme

import androidx.compose.ui.graphics.Color
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme =
  darkColorScheme(
    primary = Color(0xFF006684),
    onPrimary = Color.White,
    secondary = Color(0xFF001E2C),
    onSecondary = Color.White,
    tertiary = Color(0xFF40484C),
    background = Color(0xFF001E2C),
    surface = Color(0xFF041E29),
    onBackground = Color(0xFFF3F7F9),
    onSurface = Color(0xFFF3F7F9)
  )

private val LightColorScheme =
  lightColorScheme(
    primary = Color(0xFF006684),
    onPrimary = Color.White,
    secondary = Color(0xFF001E2C),
    onSecondary = Color.White,
    tertiary = Color(0xFF40484C),
    background = Color(0xFFF3F7F9),
    surface = Color.White,
    onBackground = Color(0xFF1A1C1E),
    onSurface = Color(0xFF1A1C1E)
  )

@Composable
fun MyApplicationTheme(
  darkTheme: Boolean = isSystemInDarkTheme(),
  // Dynamic color is disabled to enforce branding
  dynamicColor: Boolean = false,
  content: @Composable () -> Unit,
) {
  val colorScheme =
    when {
      dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
        val context = LocalContext.current
        if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
      }

      darkTheme -> DarkColorScheme
      else -> LightColorScheme
    }

  MaterialTheme(colorScheme = colorScheme, typography = Typography, content = content)
}
