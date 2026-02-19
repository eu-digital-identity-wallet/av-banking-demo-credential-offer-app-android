package eu.europa.ec.banking.data

import android.net.Uri
import android.util.Base64
import com.google.gson.Gson
import eu.europa.ec.banking.data.model.CredentialOfferRequest
import eu.europa.ec.banking.data.model.CredentialOfferResponse

object CredentialOfferBuilder {

    private val gson = Gson()

    fun buildUnsignedJwt(payload: CredentialOfferRequest): String {
        val header = """{"alg":"none"}"""
        val payloadJson = gson.toJson(payload)
        val encodedHeader = base64UrlEncode(header.toByteArray())
        val encodedPayload = base64UrlEncode(payloadJson.toByteArray())
        return "$encodedHeader.$encodedPayload."
    }

    fun buildDeepLink(response: CredentialOfferResponse): String {
        val offerJson = gson.toJson(
            mapOf(
                "credential_issuer" to response.credential_issuer,
                "credential_configuration_ids" to response.credential_configuration_ids,
                "grants" to mapOf(
                    "urn:ietf:params:oauth:grant-type:pre-authorized_code" to mapOf(
                        "pre-authorized_code" to response.grants.preAuthorizedCode.preAuthorizedCode,
                        "issuer_state" to response.grants.preAuthorizedCode.issuer_state,
                        "tx_code" to mapOf(
                            "length" to response.grants.preAuthorizedCode.tx_code.length,
                            "input_mode" to response.grants.preAuthorizedCode.tx_code.input_mode,
                            "description" to response.grants.preAuthorizedCode.tx_code.description
                        )
                    )
                )
            )
        )
        return "openid-credential-offer://credential_offer?credential_offer=" +
                Uri.encode(offerJson)
    }

    private fun base64UrlEncode(data: ByteArray): String {
        return Base64.encodeToString(data, Base64.URL_SAFE or Base64.NO_WRAP or Base64.NO_PADDING)
    }
}
