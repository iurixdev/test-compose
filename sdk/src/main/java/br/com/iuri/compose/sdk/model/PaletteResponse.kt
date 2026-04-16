package br.com.iuri.compose.sdk.model

import com.google.gson.annotations.SerializedName

data class PaletteResponse(
    @SerializedName("id") val id: String,
    @SerializedName("colors") val colors: List<String>,
    @SerializedName("tags") val tags: List<String>,
    @SerializedName("text") val text: String,
)
