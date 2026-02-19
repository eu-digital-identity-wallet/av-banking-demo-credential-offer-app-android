package eu.europa.ec.banking.ui.screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import eu.europa.ec.banking.data.CredentialOfferBuilder
import eu.europa.ec.banking.data.api.RetrofitProvider
import eu.europa.ec.banking.data.model.CredentialOfferRequest
import eu.europa.ec.banking.data.model.CredentialRequest
import eu.europa.ec.banking.data.repository.IssuerRepository
import kotlinx.coroutines.channels.Channel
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
    data class ShowTxCode(val txCode: Int, val deepLink: String) : HomeEvent()
}

class HomeViewModel(
    private val repository: IssuerRepository = IssuerRepository(RetrofitProvider.issuerApi)
) : ViewModel() {

    private val _state = MutableStateFlow<State>(State.Idle)
    val state: StateFlow<State> = _state

    private val _events = Channel<HomeEvent>(Channel.BUFFERED)
    val events = _events.receiveAsFlow()

    fun requestCredentialOffer() {
        viewModelScope.launch {
            _state.value = State.Loading

            val payload = CredentialOfferRequest(
                credentials = listOf(
                    CredentialRequest(
                        credential_configuration_id = "eu.europa.ec.eudi.age_verification_mdoc",
                        data = mapOf("age_over_18" to true)
                    )
                )
            )

            val signedJwt = CredentialOfferBuilder.buildUnsignedJwt(payload)

            repository.requestCredentialOffer(signedJwt)
                .onSuccess { response ->
                    _state.value = State.Idle
                    val deepLink = CredentialOfferBuilder.buildDeepLink(response)
                    val txCode = response.grants.preAuthorizedCode.tx_code.value
                    _events.send(HomeEvent.ShowTxCode(txCode, deepLink))
                }
                .onFailure { error ->
                    _state.value = State.Idle
                    val message = error.message ?: "Unknown error"
                    _events.send(HomeEvent.ShowError(message))
                }
        }
    }
}
