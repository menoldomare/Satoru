package com.example.trailora

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
//import androidx.lifecycle.viewmodel.compose.viewModel
//import coil.compose.AsyncImage
import com.menold.satoru.screens.CategoryItem
import com.menold.satoru.screens.ProductCard
import com.menold.satoru.screens.TrailoraLogo

private val heroImage = "https://images.unsplash.com/photo-1464822759023-fed622ff2c3b?w=1200"
private val gojoMood = Brush.linearGradient(
    listOf(Color(0xFFECE4FF), Color(0xFFB69AFF), Color(0xFF6C35D9))
)


@Composable
fun HomeScreen(
    onProductClick: () -> Unit,
    onCartClick: () -> Unit,
//    vm: HomeViewModel = viewModel()
) {
//    val state by vm.uiState.collectAsStateWithLifecycle()
    val categories = listOf("All", "Backpacks", "Tents", "Accessories", "Apparel")

    Column(
        Modifier.fillMaxSize().background(TrailoraColors.Background)
            .statusBarsPadding()
    ) {
        Row(
            Modifier.fillMaxWidth().padding(horizontal = 18.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Default.Menu, contentDescription = "Menu", tint = TrailoraColors.Ink)
            Spacer(Modifier.width(18.dp))
            TrailoraLogo()
            Spacer(Modifier.weight(1f))
            Icon(Icons.Default.Search, contentDescription = "Search", tint = TrailoraColors.Ink)
            Spacer(Modifier.width(18.dp))
//            BadgedBox(badge = { Badge { Text(state.cartCount.toString()) } }) {
//                Icon(Icons.Default.ShoppingBag, contentDescription = "Cart",
//                    modifier = Modifier.clickable(onClick = onCartClick), tint = TrailoraColors.Ink)
//            }
        }

        androidx.compose.foundation.lazy.LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(bottom = 18.dp)
        ) {
            item {
                Box(
                    Modifier.fillMaxWidth().padding(horizontal = 16.dp).height(220.dp)
                        .clip(RoundedCornerShape(26.dp))
                ) {
//                    AsyncImage(heroImage, null, Modifier.fillMaxSize(), contentScale = ContentScale.Crop)
                    Box(Modifier.fillMaxSize().background(
                        Brush.horizontalGradient(listOf(Color(0xDD25104C), Color(0x221A1230)))
                    ))
                    Column(Modifier.align(Alignment.CenterStart).padding(20.dp).width(205.dp)) {
                        Text("NEW ARRIVALS", color = Color(0xFFE1CEFF), fontSize = 11.sp, letterSpacing = 2.sp)
                        Spacer(Modifier.height(8.dp))
                        Text("Adventure\nBegins Here", color = Color.White, fontSize = 29.sp,
                            lineHeight = 31.sp, fontWeight = FontWeight.ExtraBold)
                        Spacer(Modifier.height(8.dp))
                        Text("Up to 30% off on selected gear", color = Color.White, fontSize = 13.sp)
                        Spacer(Modifier.height(12.dp))
                        Button(
                            onClick = onProductClick,
                            colors = ButtonDefaults.buttonColors(containerColor = Color.White, contentColor = TrailoraColors.PrimaryDark),
                            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
                        ) {
                            Text("Shop Now")
                            Icon(Icons.Default.ArrowForward, null, Modifier.padding(start = 6.dp))
                        }
                    }
                }
            }
            item {
                LazyRow(
                    modifier = Modifier.fillMaxWidth().padding(top = 18.dp),
                    contentPadding = PaddingValues(horizontal = 14.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(categories.size) { index ->
                        val category = categories[index]
//                        CategoryItem(category, selected = state.selectedCategory == category) {
//                            vm.selectCategory(category)
//                        }
                    }
                }
            }
            item {
                Row(Modifier.fillMaxWidth().padding(horizontal = 18.dp, vertical = 18.dp),
                    verticalAlignment = Alignment.CenterVertically) {
                    Text("Best Picks", fontSize = 21.sp, fontWeight = FontWeight.Bold, color = TrailoraColors.Ink)
                    Spacer(Modifier.weight(1f))
                    Text("See All  →", color = TrailoraColors.Primary, fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.clickable(onClick = onProductClick))
                }
            }
            item {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    modifier = Modifier.fillMaxWidth().height(520.dp),
                    contentPadding = PaddingValues(horizontal = 14.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    userScrollEnabled = false
                ) {
                    items(SampleProducts.all.take(4)) { product ->
                        ProductCard (product, onClick = onProductClick)
                    }
                }
            }
            item {
                Row(
                    Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 14.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .background(TrailoraColors.Lavender)
                        .clickable { onProductClick() }
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("✦", color = TrailoraColors.Primary, fontSize = 25.sp)
                    Spacer(Modifier.width(12.dp))
                    Column(Modifier.weight(1f)) {
                        Text("Get 10% Off", fontWeight = FontWeight.Bold, color = TrailoraColors.Ink)
                        Text("Sign up for our newsletter", color = TrailoraColors.Muted, fontSize = 12.sp)
                    }
                    Icon(Icons.Default.ArrowForward, null, tint = TrailoraColors.Primary)
                }
            }
        }
    }
}





