package br.com.iuri.compose.feature.screen

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import br.com.iuri.compose.design.component.PaletteTopBar
import br.com.iuri.compose.feature.composable.PaletteContentScreen
import br.com.iuri.compose.feature.composable.PaletteErrorScreen
import br.com.iuri.compose.feature.composable.PaletteLoadingScreen
import br.com.iuri.compose.feature.state.PaletteState
import br.com.iuri.compose.feature.viewmodel.PaletteViewModel
import org.koin.androidx.compose.koinViewModel

@Composable
fun PaletteScreen(
    modifier: Modifier = Modifier,
    viewModel: PaletteViewModel = koinViewModel()
) {
    LaunchedEffect(Unit) {
        viewModel.getPalettes("pink")
    }

    Scaffold(
        topBar = {
            PaletteTopBar(
                modifier = Modifier.testTag("palette_screen_top_bar")
            )
        },
        content = { innerPadding ->
            val scaffoldModifier = modifier.padding(innerPadding)

            when (
                val state = viewModel.palette.collectAsState().value
            ) {
                is PaletteState.Error -> {
                    PaletteErrorScreen(
                        modifier = scaffoldModifier.testTag("palette_error_screen"),
                    )
                }

                is PaletteState.Loading -> {
                    PaletteLoadingScreen(
                        modifier = scaffoldModifier.testTag("palette_loading_screen")
                    )
                }

                is PaletteState.Success -> {
                    PaletteContentScreen(
                        modifier = scaffoldModifier.testTag("palette_content_screen"),
                        data = state.data
                    )
                }
            }
        }
    )
}