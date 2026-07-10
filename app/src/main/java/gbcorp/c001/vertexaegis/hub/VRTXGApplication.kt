package gbcorp.c001.vertexaegis.hub

import android.app.Application
import gbcorp.c001.vertexaegis.hub.di.dataModule
import gbcorp.c001.vertexaegis.hub.di.dispatcherModule
import gbcorp.c001.vertexaegis.hub.di.viewModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.GlobalContext.startKoin

class VRTXGApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        val appModules = dataModule + viewModule + dispatcherModule

        startKoin {
            androidLogger()
            androidContext(this@VRTXGApplication)
            modules(appModules)
        }
    }
}