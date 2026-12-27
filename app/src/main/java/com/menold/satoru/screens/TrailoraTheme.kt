package com.example.trailora

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

object TrailoraColors {
    val Background = Color(0xFFF9F8FF)
    val Surface = Color(0xFFFFFFFF)
    val Primary = Color(0xFF7025E8)
    val PrimaryDark = Color(0xFF4210A5)
    val Secondary = Color(0xFFA78BFA)
    val Lavender = Color(0xFFEDE5FF)
    val LavenderSoft = Color(0xFFF3EEFF)
    val Ink = Color(0xFF17132B)
    val Muted = Color(0xFF77718B)
    val Outline = Color(0xFFDED8EF)
    val Success = Color(0xFF315C45)
}

private val LightColors = lightColorScheme(
    primary = TrailoraColors.Primary,
    onPrimary = Color.White,
    primaryContainer = TrailoraColors.Lavender,
    onPrimaryContainer = TrailoraColors.PrimaryDark,
    secondary = TrailoraColors.Secondary,
    background = TrailoraColors.Background,
    onBackground = TrailoraColors.Ink,
    surface = TrailoraColors.Surface,
    onSurface = TrailoraColors.Ink,
    surfaceVariant = TrailoraColors.LavenderSoft,
    onSurfaceVariant = TrailoraColors.Muted,
    outline = TrailoraColors.Outline
)

@Composable
fun TrailoraTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColors,
        typography = MaterialTheme.typography,
        content = content
    )
}
