package com.menold.satoru.features.home.presentation

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreen(
    onProductsClick: () -> Unit,
    onCartClick: () -> Unit,
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(0.dp)
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = contentPadding
    ) {
        item {
            Text(text = "Home Screen", modifier = Modifier.padding(16.dp))
            Button(
                onClick = { onProductsClick() },
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
            ) {
                Text("Go to Product Screen")
            }
            Button(
                onClick = { onCartClick() },
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
            ) {
                Text("Go to Cart Screen")
            }
        }
        items(25) { index ->
            Text(
                text = "Home Item #${index + 1}",
                modifier = Modifier.padding(16.dp)
            )
        }
    }
}
