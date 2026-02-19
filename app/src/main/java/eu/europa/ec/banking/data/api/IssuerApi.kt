package eu.europa.ec.banking.data.api

import eu.europa.ec.banking.data.model.CredentialOfferResponse
import retrofit2.Response
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Url

interface IssuerApi {

    @GET
    suspend fun fetchCredentialOffer(@Url url: String): Response<String>

    @FormUrlEncoded
    @POST("credentialOfferReq2")
    suspend fun requestCredentialOffer(
        @Field("request") signedJwt: String
    ): Response<CredentialOfferResponse>
}
