package eu.europa.ec.banking.data.model

data class CredentialOfferRequest(
    val credentials: List<CredentialRequest>
)

data class CredentialRequest(
    val credential_configuration_id: String,
    val data: Map<String, Any>
)
