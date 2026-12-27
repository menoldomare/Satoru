package com.menold.satoru.features.main.domain

import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation3.runtime.NavKey

data class BottomNavItem(
    val label: String,
    val key: NavKey,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector? = null,
)
