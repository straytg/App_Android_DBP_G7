package com.example.dbp_app_tf.ui.theme

import android.app.Activity
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val LightColorScheme = lightColorScheme(
    primary = HCEPrimary,
    onPrimary = HCESurface,
    secondary = HCESecondary,
    background = HCEBackground,
    surface = HCESurface,
    onSurface = HCETextPrimary,
    error = HCEDanger,
    outline = HCEBorder
)

@Composable
fun DBP_APP_TFTheme(content: @Composable () -> Unit) {
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = HCEPrimaryDark.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = false
        }
    }
    MaterialTheme(colorScheme = LightColorScheme, content = content)
}