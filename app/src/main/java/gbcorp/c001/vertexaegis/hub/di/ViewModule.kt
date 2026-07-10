package gbcorp.c001.vertexaegis.hub.di

import gbcorp.c001.vertexaegis.hub.ui.viewmodel.AppViewModel
import gbcorp.c001.vertexaegis.hub.ui.viewmodel.CartViewModel
import gbcorp.c001.vertexaegis.hub.ui.viewmodel.CheckoutViewModel
import gbcorp.c001.vertexaegis.hub.ui.viewmodel.VRTXGOnboardingVM
import gbcorp.c001.vertexaegis.hub.ui.viewmodel.OrderViewModel
import gbcorp.c001.vertexaegis.hub.ui.viewmodel.ProductDetailsViewModel
import gbcorp.c001.vertexaegis.hub.ui.viewmodel.ProductViewModel
import gbcorp.c001.vertexaegis.hub.ui.viewmodel.VRTXGSplashVM
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val viewModule = module {
    viewModel {
        AppViewModel(
            cartRepository = get()
        )
    }

    viewModel {
        VRTXGSplashVM(
            onboardingRepository = get()
        )
    }

    viewModel {
        VRTXGOnboardingVM(
            onboardingRepository = get()
        )
    }

    viewModel {
        ProductViewModel(
            productRepository = get(),
            cartRepository = get(),
        )
    }

    viewModel {
        ProductDetailsViewModel(
            productRepository = get(),
            cartRepository = get(),
        )
    }

    viewModel {
        CheckoutViewModel(
            cartRepository = get(),
            productRepository = get(),
            orderRepository = get(),
        )
    }

    viewModel {
        CartViewModel(
            cartRepository = get(),
            productRepository = get(),
        )
    }

    viewModel {
        OrderViewModel(
            orderRepository = get(),
        )
    }
}