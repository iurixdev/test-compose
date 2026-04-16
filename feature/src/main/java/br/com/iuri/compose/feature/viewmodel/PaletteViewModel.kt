package br.com.iuri.compose.feature.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.com.iuri.compose.feature.model.Palette
import br.com.iuri.compose.feature.state.PaletteState
import br.com.iuri.compose.sdk.repository.PaletteRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PaletteViewModel(
    private val repo: PaletteRepository
) : ViewModel() {
    private val _palette = MutableStateFlow<PaletteState>(PaletteState.Loading)
    val palette: StateFlow<PaletteState> = _palette

    fun getPalettes(color: String) {
        viewModelScope.launch {
            runCatching {
                repo.getPalettes(color)
            }.map { list ->
                list.map { Palette(it) }
            }.onSuccess { data ->
                _palette.value = PaletteState.Success(data)
            }.onFailure {
                _palette.value = PaletteState.Error(it.localizedMessage)
            }
        }
    }
}