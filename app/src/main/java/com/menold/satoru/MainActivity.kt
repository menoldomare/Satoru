package com.menold.satoru

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.trailora.HomeScreen
import com.menold.satoru.features.main.presentation.MainScreen
import com.menold.satoru.screens.OnboardingScreen
import com.menold.satoru.ui.theme.SatoruTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SatoruTheme {
                MainScreen()
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MainScreenPreview() {
    SatoruTheme {
        HomeScreen(
            onProductClick = TODO()
        ) { }
    }
}
