package com.menold.satoru.components

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.NavKey
import com.menold.satoru.features.main.domain.BottomNavItem

@Composable
fun BottomNavBar(
    items: List<BottomNavItem>,
    selectedKey: NavKey?,
    onSelected: (NavKey) -> Unit,
    modifier: Modifier = Modifier
) {
    NavigationBar(
        modifier = modifier
            .padding(horizontal = 20.dp)
            .height(70.dp)
            .shadow(
                elevation = 12.dp,
                shape = RoundedCornerShape(60.dp)
            )
            .clip(RoundedCornerShape(60.dp)),
        containerColor = MaterialTheme.colorScheme.surface,
        tonalElevation = 0.dp,
        windowInsets = WindowInsets(0, 0, 0, 0)
    ) {
        items.forEach { item ->
            val isSelected = selectedKey == item.key
            val icon = if (isSelected) {
                item.selectedIcon
            } else {
                item.unselectedIcon ?: item.selectedIcon
            }
            NavigationBarItem(
                selected = isSelected,
                onClick = { onSelected(item.key) },
                label = { Text(text = item.label) },
                icon = {
                    Icon(
                        imageVector = icon,
                        contentDescription = item.label
                    )
                },
                alwaysShowLabel = true,
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = Color(0xFF6750A4),
                    selectedTextColor = Color(0xFF6750A4),
                    unselectedIconColor = Color.Gray,
                    unselectedTextColor = Color.Gray,
                    indicatorColor = Color.Transparent
                )
            )
        }
    }
}
