package br.com.iuri.compose.feature.model

import br.com.iuri.compose.sdk.model.PaletteResponse

data class Palette(
    val id: String,
    val colors: List<String>,
    val tags: List<String>,
    val text: String,
) {
    constructor(response: PaletteResponse) : this(
        id = response.id,
        colors = response.colors,
        tags = response.tags,
        text = response.text
    )
}
