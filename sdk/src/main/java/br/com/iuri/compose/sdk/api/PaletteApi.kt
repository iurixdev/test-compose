package br.com.iuri.compose.sdk.api

import br.com.iuri.compose.sdk.model.PaletteResponse
import retrofit2.http.GET
import retrofit2.http.Query

internal interface PaletteApi {
    @GET("api/palette/search")
    suspend fun getPalettes(
        @Query("q") color: String
    ): List<PaletteResponse>
}
