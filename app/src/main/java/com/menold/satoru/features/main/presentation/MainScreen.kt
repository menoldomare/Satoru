package com.menold.satoru.features.main.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.rememberNavBackStack
import com.menold.satoru.components.BottomNavBar
import com.menold.satoru.features.main.data.BottomNavItems
import com.menold.satoru.navigation.AppNavigation
import com.menold.satoru.navigation.Routes

@Composable
fun MainScreen(
    modifier: Modifier = Modifier
) {
    val backStack = rememberNavBackStack(Routes.Homes)

    val currentDestination = backStack.lastOrNull()
    val selectedTabKey = when (currentDestination) {
        is Routes.Homes -> Routes.Homes
        is Routes.Home -> Routes.Home
        is Routes.Products, is Routes.ProductDetails -> Routes.Products
        is Routes.Profile -> Routes.Profile
        is Routes.Setting -> Routes.Setting
        is Routes.Cart -> Routes.Cart
        else -> Routes.Homes
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        bottomBar = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                contentAlignment = Alignment.Center
            ) {
                BottomNavBar(
                    items = BottomNavItems,
                    selectedKey = selectedTabKey,
                    onSelected = { clickedKey ->
                        if (clickedKey == selectedTabKey) {
                            while (backStack.size > 1 && backStack.lastOrNull() != clickedKey) {
                                backStack.removeLastOrNull()
                            }
                        } else {
                            if (backStack.contains(clickedKey)) {
                                while (backStack.lastOrNull() != clickedKey && backStack.size > 1) {
                                    backStack.removeLastOrNull()
                                }
                            } else {
                                backStack.add(clickedKey)
                            }
                        }
                    }
                )
            }
        }
    ) { innerPadding ->
        AppNavigation(
            backStack = backStack,
            modifier = Modifier.fillMaxSize(),
            contentPadding = innerPadding
        )
    }
}

@Preview(showBackground = true)
@Composable
fun MainScreenPreview(){
    MainScreen()
}
