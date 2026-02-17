package eu.europa.ec.banking.data.api

import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Url

interface IssuerApi {

    @GET
    suspend fun fetchCredentialOffer(@Url url: String): Response<String>
}
