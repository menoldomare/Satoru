package com.menold.satoru.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.menold.satoru.R

@Composable
fun Logo(
    appName: String = "Sly",
    modifier: Modifier = Modifier,
    iconSize: Dp = 44.dp,
    showWordmark: Boolean = true,
    primaryColor: Color = Color(0xFFFF2E63),   // Vibrant Rose
    secondaryColor: Color = Color(0xFFFF7B54), // Warm Coral
    wordmarkColor: Color = Color(0xFF1A1A2E)
){
    val gradientBrush = Brush.linearGradient(
        colors = listOf(primaryColor, secondaryColor),
        start = Offset.Zero,
        end = Offset(100f, 100f)
    )

    Row (
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        // App Icon Badge
        Box(
            modifier = Modifier
                .size(iconSize)
                .shadow(
                    elevation = 10.dp,
                    shape = RoundedCornerShape(iconSize * 0.28f),
                    ambientColor = primaryColor.copy(alpha = 0.4f),
                    spotColor = primaryColor.copy(alpha = 0.5f)
                )
                .background(
                    brush = gradientBrush,
                    shape = RoundedCornerShape(iconSize * 0.28f)
                ),
            contentAlignment = Alignment.Center
        ) {
            // Custom Flirty Heart + Wink/Spark Mark
            Canvas (modifier = Modifier.size(iconSize * 0.58f)) {
                val w = size.width
                val h = size.height

                // Asymmetric playful heart path
                val heartPath = Path().apply {
                    moveTo(w * 0.5f, h * 0.88f)
                    cubicTo(
                        w * 0.1f, h * 0.62f,
                        w * 0.05f, h * 0.22f,
                        w * 0.32f, h * 0.18f
                    )
                    cubicTo(
                        w * 0.44f, h * 0.16f,
                        w * 0.5f, h * 0.28f,
                        w * 0.5f, h * 0.32f
                    )
                    cubicTo(
                        w * 0.5f, h * 0.28f,
                        w * 0.56f, h * 0.16f,
                        w * 0.68f, h * 0.18f
                    )
                    cubicTo(
                        w * 0.95f, h * 0.22f,
                        w * 0.9f, h * 0.62f,
                        w * 0.5f, h * 0.88f
                    )
                    close()
                }

                drawPath(
                    path = heartPath,
                    color = Color.White
                )

                // Subtle playful "wink" curve cut into the top-right lobe
                val winkPath = Path().apply {
                    moveTo(w * 0.58f, h * 0.38f)
                    quadraticTo(
                        w * 0.66f, h * 0.31f,
                        w * 0.74f, h * 0.38f
                    )
                }

                drawPath(
                    path = winkPath,
                    color = primaryColor,
                    style = Stroke(
                        width = w * 0.075f,
                        cap = StrokeCap.Round
                    )
                )
            }
        }

        // Optional Wordmark
        if (showWordmark) {
            Spacer(modifier = Modifier.width(12.dp))
            Row(verticalAlignment = Alignment.Bottom) {
                Text(
                    text = appName.lowercase(),
                    style = TextStyle(
                        fontSize = (iconSize.value * 0.68f).sp,
                        fontWeight = FontWeight.ExtraBold,
                        letterSpacing = (-1.2).sp,
                        color = wordmarkColor
                    )
                )
                // Flirty gradient dot at the end of the wordmark
                Box(
                    modifier = Modifier
                        .padding(start = 2.dp, bottom = (iconSize.value * 0.14f).dp)
                        .size((iconSize.value * 0.16f).dp)
                        .background(brush = gradientBrush, shape = RoundedCornerShape(50))
                )
            }
        }
    }
}

@Preview
@Composable
fun LogoPreview(){
    Column (
        modifier = Modifier.padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        // Full Logo (Splash / Auth Screen)
        Logo(appName = "Sly", iconSize = 52.dp)

        // Compact Top-Bar Icon Only
        Logo(iconSize = 36.dp, showWordmark = false)

        // Sultry Dark-Mode Palette Variant
        Logo(
            appName = "Velvet",
            iconSize = 48.dp,
            primaryColor = Color(0xFF9D174D),
            secondaryColor = Color(0xFFE11D48)
        )
    }
}