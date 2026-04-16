package br.com.iuri.compose.sdk.repository

import br.com.iuri.compose.sdk.model.PaletteResponse

interface PaletteRepository {
    suspend fun getPalettes(color: String): List<PaletteResponse>
}
