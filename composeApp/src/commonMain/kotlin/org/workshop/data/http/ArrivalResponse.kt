package org.workshop.data.http

import kotlinx.serialization.Serializable

@Serializable
data class ArrivalResponse(
    val payload: ArrivalPayload
)

@Serializable
data class ArrivalPayload(
    val source: String,
    val arrivals: List<Arrival>
)

@Serializable
data class Arrival(
    val origin: String,
    val name: String,
    val plannedDateTime: String,
    val plannedTimeZoneOffset: Int,
    val actualDateTime: String,
    val actualTimeZoneOffset: Int,
    val plannedTrack: String? = null,
    val actualTrack: String? = null,
    val product: Product,
    val trainCategory: String,
    val cancelled: Boolean,
    val messages: List<ArrivalMessage> = emptyList(),
    val arrivalStatus: String
)

@Serializable
data class ArrivalMessage(
    val message: String,
    val style: String
)

@Serializable
data class Product(
    val number: String,
    val categoryCode: String,
    val shortCategoryName: String,
    val longCategoryName: String,
    val operatorName: String,
    val operatorCode: String,
    val type: String
)
