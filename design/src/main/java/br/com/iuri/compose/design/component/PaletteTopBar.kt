package br.com.iuri.compose.design.component

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.LargeTopAppBar
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PaletteTopBar(
    modifier: Modifier = Modifier
) {
    LargeTopAppBar(
        title = {
            Text("Palettes")
        }
    )
}