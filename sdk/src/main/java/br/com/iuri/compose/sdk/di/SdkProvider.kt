package br.com.iuri.compose.sdk.di

import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

internal object SdkProvider {
    private const val BASE_URL = "https://colormagic.app/"

    fun provideOkHttpClient() = OkHttpClient.Builder().build()

    fun provideRetrofit(client: OkHttpClient): Retrofit {
        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }
}
