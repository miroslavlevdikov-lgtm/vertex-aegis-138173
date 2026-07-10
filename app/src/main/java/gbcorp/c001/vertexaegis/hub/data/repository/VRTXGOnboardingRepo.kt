package gbcorp.c001.vertexaegis.hub.data.repository

import gbcorp.c001.vertexaegis.hub.data.datastore.VRTXGOnboardingPrefs
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class VRTXGOnboardingRepo(
    private val vrtxgOnboardingStoreManager: VRTXGOnboardingPrefs,
    private val coroutineDispatcher: CoroutineDispatcher,
) {

    fun observeOnboardingState(): Flow<Boolean?> {
        return vrtxgOnboardingStoreManager.onboardedStateFlow
    }

    suspend fun setOnboardingState(state: Boolean) {
        withContext(coroutineDispatcher) {
            vrtxgOnboardingStoreManager.setOnboardedState(state)
        }
    }
}