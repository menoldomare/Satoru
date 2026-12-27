package com.menold.satoru.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Folder
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.trailora.TrailoraColors

@Composable
fun CategoryItem(name: String, selected: Boolean, onClick: () -> Unit) {
    val icon = when (name) {
        "Backpacks" -> Icons.Default.ShoppingBag
        "Tents" -> Icons.Default.Place
        "Accessories" -> Icons.Default.Folder
        "Apparel" -> Icons.Default.FavoriteBorder
        else -> Icons.Default.ShoppingBag
    }
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.width(68.dp).clickable(onClick = onClick)) {
        Box(
            Modifier.size(52.dp).clip(CircleShape)
                .background(if (selected) TrailoraColors.Primary else TrailoraColors.Lavender),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, null, tint = if (selected) Color.White else TrailoraColors.Ink)
        }
        Spacer(Modifier.height(6.dp))
        Text(name, fontSize = 10.sp, color = if (selected) TrailoraColors.Primary else TrailoraColors.Muted,
            maxLines = 1, fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal)
    }
}
