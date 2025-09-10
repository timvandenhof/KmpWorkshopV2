package org.workshop.data.http

import io.ktor.client.HttpClient
import io.ktor.client.engine.okhttp.OkHttp
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

actual fun getApi(): NsApi = JvmNsApi

object JvmNsApi : NsApi {
    private val client = HttpClient(OkHttp) {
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

//    override suspend fun getPlatforminformation(
//        station: String,
//        platform: String
//    ): PlatformInformationResponse =
//        client.getPlatforminformationWithClient(
//            station = station,
//            platform = platform
//        )
}
