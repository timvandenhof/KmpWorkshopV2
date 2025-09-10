@file:OptIn(ExperimentalTime::class)

package org.workshop.ui.arrivals

import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import org.workshop.data.http.ArrivalResponse
import kotlin.time.ExperimentalTime
import kotlin.time.Instant

data class ArrivalsUi(
    val source: String,
    val arrivals: List<ArrivalUi>
)

data class ArrivalUi(
    val origin: String,
    val name: String,
    val plannedTime: LocalDateTime,
    val actualTime: LocalDateTime,
    val delayMinutes: Long,
    val plannedTrack: String? = null,
    val actualTrack: String? = null,
    val trainCategory: String,
    val cancelled: Boolean,
    val messages: List<ArrivalMessageUi> = emptyList(),
    val arrivalStatus: String
)

data class ArrivalMessageUi(
    val message: String,
    val style: String
)

fun ArrivalResponse.toUi(): ArrivalsUi {
    val uiArrivals = payload.arrivals.map { arrival ->
        val planned = parseNsTime(arrival.plannedDateTime)
        val actual = parseNsTime(arrival.actualDateTime)

        val delayMinutes = (actual - planned)
            .inWholeMinutes

        ArrivalUi(
            origin = arrival.origin,
            name = arrival.name,
            plannedTime = planned.toLocalDateTime(TimeZone.currentSystemDefault()),
            actualTime = actual.toLocalDateTime(TimeZone.currentSystemDefault()),
            delayMinutes = delayMinutes,
            plannedTrack = arrival.plannedTrack,
            actualTrack = arrival.actualTrack,
            trainCategory = arrival.trainCategory,
            cancelled = arrival.cancelled,
            messages = arrival.messages.map { ArrivalMessageUi(it.message, it.style) },
            arrivalStatus = arrival.arrivalStatus
        )
    }

    return ArrivalsUi(
        source = payload.source,
        arrivals = uiArrivals
    )
}

fun parseNsTime(value: String): Instant {
    val fixed = value.replace(Regex("([+-]\\d{2})(\\d{2})$"), "$1:$2")
    return Instant.parse(fixed)
}
