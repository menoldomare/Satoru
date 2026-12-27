package com.menold.satoru.screens

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.trailora.TrailoraColors

@Composable
fun TrailoraLogo() {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text("△", color = TrailoraColors.Primary, fontSize = 27.sp, fontWeight = FontWeight.Black)
        Spacer(Modifier.width(5.dp))
        Text("Trailora.", color = TrailoraColors.Ink, fontSize = 22.sp, fontWeight = FontWeight.ExtraBold)
    }
}
