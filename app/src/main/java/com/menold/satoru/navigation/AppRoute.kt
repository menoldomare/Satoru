package com.menold.satoru.navigation

import androidx.navigation3.runtime.NavKey
import com.menold.satoru.R
import kotlinx.serialization.Serializable

@Serializable
sealed class Routes(
    val icon: Int,
    val title: String
): NavKey {
    @Serializable
    data object Home : Routes(
        icon = R.drawable.ic_launcher_foreground,
        title = "Home"
    )

    @Serializable
    data object Homes : Routes(
        icon = R.drawable.ic_launcher_foreground,
        title = "Homes"
    )

    @Serializable
    data object OnBoarding : Routes(
        icon = R.drawable.ic_launcher_foreground,
        title = "OnBoarding"
    )

    @Serializable
    data object ProductCard : Routes(
        icon = R.drawable.ic_launcher_foreground,
        title = "ProductCard"
    )

    @Serializable
    data object Products : Routes(
        icon = R.drawable.ic_launcher_foreground,
        title = "Products"
    )

    @Serializable
    data object Cart : Routes(
        icon = R.drawable.ic_launcher_foreground,
        title = "Cart"
    )

    @Serializable
    data object Profile : Routes(
        icon = R.drawable.ic_launcher_foreground,
        title = "Profile"
    )

    @Serializable
    data object Setting : Routes(
        icon = R.drawable.ic_launcher_foreground,
        title = "Setting"
    )

    @Serializable
    data class ProductDetails(
        val productId: String
    ) : Routes(
        icon = R.drawable.ic_launcher_foreground,
        title = "ProductDetails"
    )

}