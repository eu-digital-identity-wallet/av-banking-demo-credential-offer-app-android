package eu.europa.ec.banking.data.model

import com.google.gson.annotations.SerializedName

data class CredentialOfferResponse(
    val credential_configuration_ids: List<String>,
    val credential_issuer: String,
    val grants: Grants
)

data class Grants(
    @SerializedName("urn:ietf:params:oauth:grant-type:pre-authorized_code")
    val preAuthorizedCode: PreAuthorizedCodeGrant
)

data class PreAuthorizedCodeGrant(
    val issuer_state: String,
    @SerializedName("pre-authorized_code")
    val preAuthorizedCode: String,
    val tx_code: TxCode
)

data class TxCode(
    val description: String,
    val input_mode: String,
    val length: Int,
    val value: Int
)
