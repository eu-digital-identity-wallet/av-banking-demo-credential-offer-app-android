package eu.europa.ec.banking.data.repository

import eu.europa.ec.banking.data.api.IssuerApi
import eu.europa.ec.banking.data.model.CredentialOfferResponse

class IssuerRepository(private val api: IssuerApi) {

    suspend fun fetchCredentialOffer(url: String): Result<String> {
        return try {
            val response = api.fetchCredentialOffer(url)
            if (response.isSuccessful) {
                val body = response.body()
                if (body != null) {
                    Result.success(body)
                } else {
                    Result.failure(Exception("Empty response body"))
                }
            } else {
                Result.failure(Exception("HTTP ${response.code()}: ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun requestCredentialOffer(signedJwt: String): Result<CredentialOfferResponse> {
        return try {
            val response = api.requestCredentialOffer(signedJwt)
            if (response.isSuccessful) {
                val body = response.body()
                if (body != null) {
                    Result.success(body)
                } else {
                    Result.failure(Exception("Empty response body"))
                }
            } else {
                Result.failure(Exception("HTTP ${response.code()}: ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
