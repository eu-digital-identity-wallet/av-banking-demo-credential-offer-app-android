/*
 * Copyright (c) 2026 European Commission
 *
 * Licensed under the EUPL, Version 1.2 or - as soon they will be approved by the European
 * Commission - subsequent versions of the EUPL (the "Licence"); You may not use this work
 * except in compliance with the Licence.
 *
 * You may obtain a copy of the Licence at:
 * https://joinup.ec.europa.eu/software/page/eupl
 *
 * Unless required by applicable law or agreed to in writing, software distributed under
 * the Licence is distributed on an "AS IS" basis, WITHOUT WARRANTIES OR CONDITIONS OF
 * ANY KIND, either express or implied. See the Licence for the specific language
 * governing permissions and limitations under the Licence.
 */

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
