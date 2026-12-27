package com.menold.satoru.screens

@Composable
fun ProductDetailScreen(
    onBack: () -> Unit,
    vm: ProductViewModel = viewModel()
) {
    val state by vm.uiState.collectAsStateWithLifecycle()
    val product = SampleProducts.all.first()
    val images = listOf(
        product.imageUrl,
        "https://images.unsplash.com/photo-1622560480654-d96214fdc887?w=900",
        "https://images.unsplash.com/photo-1581605405669-faae3f9da5b4?w=900"
    )
    val swatches = listOf(Color(0xFF15151B), Color(0xFF41404C), Color(0xFF7025E8), Color(0xFFB5A0A6))

    Column(
        Modifier.fillMaxSize().background(TrailoraColors.Background)
            .statusBarsPadding()
    ) {
        Row(Modifier.fillMaxWidth().padding(horizontal = 18.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, "Back") }
            Spacer(Modifier.weight(1f))
            Icon(Icons.Default.FavoriteBorder, "Wishlist")
            Spacer(Modifier.width(16.dp))
            Text("⋮", fontSize = 24.sp, color = TrailoraColors.Ink)
        }

        androidx.compose.foundation.lazy.LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(bottom = 18.dp)
        ) {
            item {
                Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        images.forEachIndexed { index, url ->
                            Card(
                                modifier = Modifier.size(58.dp).clickable { vm.selectImage(index) },
                                shape = RoundedCornerShape(13.dp),
                                border = BorderStroke(if (state.selectedImage == index) 2.dp else 1.dp,
                                    if (state.selectedImage == index) TrailoraColors.Primary else TrailoraColors.Outline)
                            ) {
                                AsyncImage(url, null, Modifier.fillMaxSize(), contentScale = ContentScale.Crop)
                            }
                        }
                    }
                    Box(Modifier.weight(1f).height(365.dp).clip(RoundedCornerShape(24.dp))
                        .background(TrailoraColors.Lavender)) {
                        AsyncImage(images[state.selectedImage], product.name, Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop)
                        Text("五条悟", Modifier.align(Alignment.TopStart).padding(12.dp),
                            color = TrailoraColors.PrimaryDark, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                        Text("Ready for What's Next", Modifier.align(Alignment.BottomEnd).padding(12.dp),
                            color = Color.White, fontWeight = FontWeight.Bold)
                    }
                }
            }
            item {
                Column(Modifier.padding(horizontal = 20.dp, vertical = 18.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("Trailora", color = TrailoraColors.Primary, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.weight(1f))
                        Icon(Icons.Default.Star, null, tint = TrailoraColors.Primary, modifier = Modifier.size(17.dp))
                        Text(" ${product.rating} (${product.reviews})", fontWeight = FontWeight.Medium, fontSize = 13.sp)
                    }
                    Text(product.name, fontSize = 25.sp, fontWeight = FontWeight.ExtraBold)
                    Spacer(Modifier.height(10.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("\\$${product.price}.00", fontSize = 23.sp, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.width(10.dp))
                        Text("\\$${product.oldPrice}.00", color = TrailoraColors.Muted,
                            style = MaterialTheme.typography.bodyMedium)
                        Spacer(Modifier.width(10.dp))
                        Surface(color = TrailoraColors.Lavender, shape = RoundedCornerShape(20.dp)) {
                            Text("20% OFF", Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                                color = TrailoraColors.PrimaryDark, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                    Spacer(Modifier.height(20.dp))
                    Text("Color", fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(10.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        swatches.forEachIndexed { index, color ->
                            Box(
                                Modifier.size(30.dp).clip(CircleShape).background(color)
                                    .clickable { vm.selectColor(index) },
                                contentAlignment = Alignment.Center
                            ) {
                                if (state.selectedColor == index) {
                                    Box(Modifier.size(36.dp).clip(CircleShape)
                                        .background(Color.Transparent))
                                }
                            }
                            if (state.selectedColor == index) {
                                // Selection is also communicated by the purple ring below.
                            }
                        }
                    }
                    Spacer(Modifier.height(20.dp))
                    Text("Size", fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(10.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(9.dp)) {
                        listOf("20L", "30L", "40L").forEach { size ->
                            FilterChip(
                                selected = state.selectedSize == size,
                                onClick = { vm.selectSize(size) },
                                label = { Text(size) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = TrailoraColors.Primary,
                                    selectedLabelColor = Color.White
                                )
                            )
                        }
                    }
                    Spacer(Modifier.height(16.dp))
                    Text(
                        "Built for explorers, the Summit Backpack combines durability, comfort, and modern design. Perfect for hiking, travel, and everyday adventures.",
                        color = TrailoraColors.Muted, lineHeight = 22.sp
                    )
                    Text("Read More", color = TrailoraColors.Primary, fontWeight = FontWeight.Bold)
                }
            }
        }

        Row(
            Modifier.fillMaxWidth().background(TrailoraColors.Surface)
                .navigationBarsPadding().padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            OutlinedButton(
                onClick = vm::addToCart,
                modifier = Modifier.weight(1f).height(54.dp),
                shape = RoundedCornerShape(18.dp),
                border = BorderStroke(1.5.dp, TrailoraColors.Primary)
            ) {
                Icon(Icons.Default.ShoppingCart, null)
                Spacer(Modifier.width(7.dp))
                Text(if (state.cartCount > 0) "Add to Cart (${state.cartCount})" else "Add to Cart")
            }
            Button(
                onClick = vm::addToCart,
                modifier = Modifier.weight(1f).height(54.dp),
                shape = RoundedCornerShape(18.dp)
            ) { Text("Buy Now", fontWeight = FontWeight.Bold) }
        }
    }
}