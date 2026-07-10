package gbcorp.c001.vertexaegis.hub.di

import gbcorp.c001.vertexaegis.hub.data.datastore.VRTXGOnboardingPrefs
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val dataStoreModule = module {
    single { VRTXGOnboardingPrefs(androidContext()) }
}