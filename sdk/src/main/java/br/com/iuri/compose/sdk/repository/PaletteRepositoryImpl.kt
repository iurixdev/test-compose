package br.com.iuri.compose.sdk.repository

import br.com.iuri.compose.sdk.api.PaletteApi
import br.com.iuri.compose.sdk.model.PaletteResponse

internal class PaletteRepositoryImpl(
    private val api: PaletteApi
) : PaletteRepository {
    override suspend fun getPalettes(color: String): List<PaletteResponse> = api.getPalettes(color)
}
