package com.menold.satoru.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.trailora.Product
import com.example.trailora.TrailoraColors

@Composable
fun ProductCard(product: Product, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable(onClick = onClick),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = TrailoraColors.Surface),
        border = BorderStroke(1.dp, TrailoraColors.Outline.copy(alpha = .7f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(Modifier.padding(9.dp)) {
            Box(Modifier.fillMaxWidth().height(142.dp).clip(RoundedCornerShape(14.dp))
                .background(TrailoraColors.LavenderSoft)) {
//                AsyncImage(product.imageUrl, product.name, Modifier.fillMaxSize(), contentScale = ContentScale.Cover)
                if (product.discount != null) {
                    Surface(Modifier.align(Alignment.TopStart).padding(7.dp),
                        color = TrailoraColors.Primary, shape = RoundedCornerShape(20.dp)) {
                        Text(product.discount, Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                            color = Color.White, fontSize = 9.sp, fontWeight = FontWeight.Bold)
                    }
                }
                Icon(Icons.Default.FavoriteBorder, null, Modifier.align(Alignment.TopEnd).padding(8.dp),
                    tint = TrailoraColors.Ink)
            }
            Spacer(Modifier.height(9.dp))
            Text(product.name, fontWeight = FontWeight.SemiBold, fontSize = 13.sp,
                maxLines = 1, overflow = TextOverflow.Ellipsis)
            Spacer(Modifier.height(4.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("\\$${product.price}.00", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                Spacer(Modifier.weight(1f))
                Icon(Icons.Default.Star, null, tint = TrailoraColors.Primary, modifier = Modifier.size(14.dp))
                Text(" ${product.rating}", fontSize = 10.sp, color = TrailoraColors.Muted)
            }
        }
    }
}
