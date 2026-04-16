package br.com.iuri.compose.design.extension

import androidx.compose.ui.graphics.Color
import androidx.core.graphics.toColorInt

fun String.toColor(): Color {
    return Color(this.toColorInt())
}