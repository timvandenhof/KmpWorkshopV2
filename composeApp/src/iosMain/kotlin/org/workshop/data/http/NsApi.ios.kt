package org.workshop.data.http

import io.ktor.client.HttpClient
import io.ktor.client.engine.darwin.Darwin
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

actual fun getApi(): NsApi = IosNsApi

object IosNsApi : NsApi {
    private val client = HttpClient(Darwin) {
        install(ContentNegotiation) {
            json(Json { ignoreUnknownKeys = true })
        }
    }

    override suspend fun getArrivals(
        station: String,
        maxJourneys: Int
    ): ArrivalResponse =
        client.getArrivalsWithClient(
            station = station,
            maxJourneys = maxJourneys
        )

    override suspend fun getPlatforminformation(
        station: String,
        platform: String
    ): PlatformInformationResponse =
        client.getPlatforminformationWithClient(
            station = station,
            platform = platform
        )
}
