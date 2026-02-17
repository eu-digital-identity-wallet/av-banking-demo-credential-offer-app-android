package eu.europa.ec.banking.ui.screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import eu.europa.ec.banking.data.api.RetrofitProvider
import eu.europa.ec.banking.data.repository.IssuerRepository
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

sealed class State {
    data object Idle : State()
    data object Loading : State()
}

sealed class HomeEvent {
    data class OpenDeepLink(val deepLink: String) : HomeEvent()
    data class ShowError(val message: String) : HomeEvent()
}

class HomeViewModel(
    private val repository: IssuerRepository = IssuerRepository(RetrofitProvider.issuerApi)
) : ViewModel() {

    private val TEST_DEEPLINK =
        "openid-credential-offer://credential_offer?credential_offer={\"credential_issuer\":" +
                " \"https://dev.issuer.eudiw.dev\", \"credential_configuration_ids\": " +
                "[\"eu.europa.ec.eudi.pid_mdoc\"], \"grants\": {\"urn:ietf:params:oauth:grant-type:" +
                "pre-authorized_code\": {\"pre-authorized_code\": \"some_code\", \"tx_code\": " +
                "{\"length\": 5, \"input_mode\": \"numeric\", \"description\": \"Please provide " +
                "the one-time code.\"}}}}"

    private val _state = MutableStateFlow<State>(State.Idle)
    val state: StateFlow<State> = _state

    private val _events = Channel<HomeEvent>(Channel.BUFFERED)
    val events = _events.receiveAsFlow()

    fun fetchCredentialOffer(url: String) {
        viewModelScope.launch {
            _state.value = State.Loading

            // simulate loading and fetching credential offer for now
            delay(500)
            val deepLink = TEST_DEEPLINK
            _state.value = State.Idle
            _events.send(HomeEvent.OpenDeepLink(deepLink))

//            repository.fetchCredentialOffer(url)
//                .onSuccess { deepLink ->
//                    _credentialOfferState.value = CredentialOfferState.Idle
//                    _events.send(HomeEvent.OpenDeepLink(deepLink))
//                }
//                .onFailure { error ->
//                    _credentialOfferState.value = CredentialOfferState.Idle
//                    val message = error.message ?: "Unknown error"
//                    _events.send(HomeEvent.ShowError(message))
//                }
        }
    }
}
