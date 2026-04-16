package br.com.iuri.compose.testlab

import android.app.Application
import br.com.iuri.compose.feature.di.featureModule
import br.com.iuri.compose.sdk.di.sdkModule
import org.koin.core.context.startKoin

class TestLabApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        init()
    }

    private fun init() {
        startKoin {
            modules(
                sdkModule,
                featureModule
            )
        }
    }
}