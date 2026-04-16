package br.com.iuri.compose.feature.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import br.com.iuri.compose.design.TestLabTheme
import br.com.iuri.compose.feature.screen.PaletteScreen

class PaletteActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TestLabTheme {
                PaletteScreen()
            }
        }
    }
}