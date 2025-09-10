package org.workshop.data.http

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.headers
import io.ktor.client.request.parameter
import io.ktor.http.HttpHeaders

expect fun getApi(): NsApi

interface NsApi {
    suspend fun getArrivals(station: String, maxJourneys: Int = 30): ArrivalResponse
}

suspend fun HttpClient.getArrivalsWithClient(
    station: String,
    maxJourneys: Int
): ArrivalResponse {
    val response =
        get("https://gateway.apiportal.ns.nl/reisinformatie-api/api/v2/arrivals") {
            parameter("station", station)
            parameter("maxJourneys", maxJourneys)

            headers {
                append("Ocp-Apim-Subscription-Key", "6e0a6528271a434cb310159b78b05ef2")
                append(HttpHeaders.Accept, "application/json")
            }
        }
    return response.body()
}
