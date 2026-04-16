package br.com.iuri.compose.feature.state

import br.com.iuri.compose.feature.model.Palette

sealed class PaletteState() {
    data object Loading : PaletteState()
    data class Success(val data: List<Palette>) : PaletteState()
    data class Error(val error: String?) : PaletteState()
}
