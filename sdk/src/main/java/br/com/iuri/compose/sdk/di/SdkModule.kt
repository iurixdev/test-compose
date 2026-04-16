package br.com.iuri.compose.sdk.di

import br.com.iuri.compose.sdk.api.PaletteApi
import br.com.iuri.compose.sdk.repository.PaletteRepository
import br.com.iuri.compose.sdk.repository.PaletteRepositoryImpl
import org.koin.dsl.module
import retrofit2.Retrofit

val sdkModule = module {
    single { SdkProvider.provideOkHttpClient() }
    single { SdkProvider.provideRetrofit(get()) }
    single { get<Retrofit>().create(PaletteApi::class.java) }
    single<PaletteRepository> { PaletteRepositoryImpl(get()) }
}