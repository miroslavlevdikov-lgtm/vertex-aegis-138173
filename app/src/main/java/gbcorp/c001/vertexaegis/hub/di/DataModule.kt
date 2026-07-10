package gbcorp.c001.vertexaegis.hub.di

import gbcorp.c001.vertexaegis.hub.data.repository.CartRepository
import gbcorp.c001.vertexaegis.hub.data.repository.VRTXGOnboardingRepo
import gbcorp.c001.vertexaegis.hub.data.repository.OrderRepository
import gbcorp.c001.vertexaegis.hub.data.repository.ProductRepository

import org.koin.core.qualifier.named
import org.koin.dsl.module

val dataModule = module {
    includes(databaseModule, dataStoreModule)

    single {
        VRTXGOnboardingRepo(
            vrtxgOnboardingStoreManager = get(),
            coroutineDispatcher = get(named("IO"))
        )
    }

    single { ProductRepository() }

    single {
        CartRepository(
            cartItemDao = get(),
            coroutineDispatcher = get(named("IO"))
        )
    }

    single {
        OrderRepository(
            orderDao = get(),
            coroutineDispatcher = get(named("IO"))
        )
    }
}