package com.menold.satoru.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.trailora.TrailoraColors


@Composable
fun OnboardingScreen(onGetStarted: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().background(TrailoraColors.Background)
            .statusBarsPadding().navigationBarsPadding().padding(horizontal = 24.dp, vertical = 12.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
            TrailoraLogo()
            Spacer(Modifier.weight(1f))
            TextButton(onClick = onGetStarted) { Text("Skip", color = TrailoraColors.Primary) }
        }

        Spacer(Modifier.height(20.dp))
        Box(
            modifier = Modifier.weight(1f).fillMaxWidth()
                .clip(RoundedCornerShape(30.dp))
//                .background(gojoMood)
        ) {
//            AsyncImage(
//                model = heroImage,
//                contentDescription = "Mountain landscape",
//                modifier = Modifier.fillMaxSize(),
//                contentScale = ContentScale.Crop
//            )
            Box(Modifier.fillMaxSize().background(
                Brush.verticalGradient(listOf(Color.White.copy(.12f), Color(0xFF21113F).copy(.65f)))
            ))
            Column(Modifier.align(Alignment.BottomStart).padding(24.dp)) {
                Text("五条悟  •  SATORU GOJO", color = Color.White, letterSpacing = 3.sp, fontSize = 11.sp)
                Spacer(Modifier.height(12.dp))
                Text("Gear for a", color = Color.White, fontSize = 42.sp, lineHeight = 44.sp, fontWeight = FontWeight.ExtraBold)
                Text("Bigger You", color = Color(0xFFE2D2FF), fontSize = 46.sp, lineHeight = 48.sp, fontWeight = FontWeight.ExtraBold)
                Spacer(Modifier.height(12.dp))
                Text("Premium outdoor essentials for every journey.", color = Color.White, fontSize = 15.sp)
                Spacer(Modifier.height(18.dp))
                Text("Go Beyond Limits", color = Color.White, fontSize = 19.sp, fontWeight = FontWeight.SemiBold)
            }
        }
        Spacer(Modifier.height(20.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Row(horizontalArrangement = Arrangement.spacedBy(7.dp)) {
                repeat(3) { index ->
                    Box(Modifier.size(if (index == 2) 22.dp else 7.dp, 7.dp)
                        .clip(CircleShape)
                        .background(if (index == 2) TrailoraColors.Primary else TrailoraColors.Outline))
                }
            }
            Spacer(Modifier.weight(1f))
            Button(
                onClick = onGetStarted,
                shape = RoundedCornerShape(18.dp),
                contentPadding = PaddingValues(horizontal = 24.dp, vertical = 16.dp)
            ) {
                Text("Get Started", fontWeight = FontWeight.Bold)
                Spacer(Modifier.width(12.dp))
                Icon(Icons.Default.ArrowForward, contentDescription = null)
            }
        }
    }
}
