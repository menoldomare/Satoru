package com.menold.satoru.navigation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import com.example.trailora.SampleProducts
import com.menold.satoru.features.cart.presentation.CartScreen
import com.menold.satoru.features.home.presentation.HomeScreen
import com.menold.satoru.features.product.presentation.DetailedProductScreen
import com.menold.satoru.features.product.presentation.ProductScreen
import com.menold.satoru.features.profile.presentation.ProfileScreen
import com.menold.satoru.features.setting.presentation.SettingScreen
import com.menold.satoru.screens.OnboardingScreen
import com.menold.satoru.screens.ProductCard

@Composable
fun AppNavigation(
    backStack: NavBackStack<NavKey>,
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(0.dp)
) {
    NavDisplay(
        modifier = modifier,
        backStack = backStack,
        onBack = {
            if (backStack.size > 1) {
                backStack.removeLastOrNull()
            }
        },
        entryProvider = entryProvider {
            entry<Routes.Home> {
                HomeScreen(
                    onProductsClick = {
                        backStack.add(Routes.Products)
                    },
                    onCartClick = {
                        backStack.add(Routes.Cart)
                    },
                    contentPadding = contentPadding
                )
            }
            entry<Routes.Homes> {
                com.example.trailora.HomeScreen(
                    onProductClick = {
                        backStack.add(Routes.ProductCard)
                    },
                    onCartClick = {
                        backStack.add(Routes.Cart)
                    },
//                    contentPadding = contentPadding
                )
            }
            entry<Routes.ProductCard> {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(520.dp),
                    contentPadding = PaddingValues(horizontal = 14.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    userScrollEnabled = false
                ) {
                    items(SampleProducts.all.take(4)) { product ->
                        ProductCard (product, onClick = { backStack.add(Routes.OnBoarding) })
                    }
                }
            }

            entry<Routes.Products> {
                ProductScreen()
            }
            entry<Routes.ProductDetails> { key ->
                DetailedProductScreen(
                    productId = key.productId
                )
            }
            entry<Routes.Cart> {
                CartScreen()
            }
            entry<Routes.Profile> {
                ProfileScreen()
            }
            entry<Routes.Setting> {
                SettingScreen()
            }
        }
    )
}
