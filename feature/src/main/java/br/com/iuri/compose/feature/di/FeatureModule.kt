package br.com.iuri.compose.feature.di

import br.com.iuri.compose.feature.viewmodel.PaletteViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val featureModule = module {

    viewModelOf(::PaletteViewModel)
}