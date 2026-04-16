package br.com.iuri.compose.feature.composable

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.AndroidUiModes
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import br.com.iuri.compose.design.TestLabTheme
import br.com.iuri.compose.design.extension.toColor
import br.com.iuri.compose.feature.model.Palette

@Composable
fun PaletteContentScreen(
    modifier: Modifier = Modifier,
    data: List<Palette>
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        items(data) { palette ->
            Column(
                modifier = modifier
                    .fillMaxWidth()
                    .background(
                        color = MaterialTheme.colorScheme.onBackground,
                        shape = MaterialTheme.shapes.medium
                    )
            ) {
                Text(
                    text = palette.text,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.background,
                    modifier = Modifier.padding(12.dp)
                )

                Row(
                    modifier = modifier
                        .fillMaxWidth()
                        .height(150.dp)
                ) {
                    palette.colors.forEach {
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxHeight()
                                .background(it.toColor())
                        )
                    }
                }
            }
        }
    }
}

@Composable
@Preview(
    name = "light_mode",
    showBackground = true,
    uiMode = AndroidUiModes.UI_MODE_NIGHT_NO,
)
@Preview(
    name = "dark_mode",
    showBackground = true,
    uiMode = AndroidUiModes.UI_MODE_NIGHT_YES,
)
fun PaletteContentScreenPreview() {
    val data = listOf(
        Palette(
            id = "",
            colors = listOf(
                "#FFFFFF",
                "#000000",
                "#FFFFFF",
                "#FFFFFF",
                "#000000",
                "#FFFFFF"
            ),
            tags = listOf(
                "white"
            ),
            text = "White"
        ),
        Palette(
            id = "",
            colors = listOf(
                "#FFFFFF",
                "#000000",
                "#FFFFFF",
                "#FFFFFF",
                "#000000",
                "#FFFFFF"
            ),
            tags = listOf(
                "white"
            ),
            text = "White"
        )
    )

    TestLabTheme {
        PaletteContentScreen(data = data)
    }
}