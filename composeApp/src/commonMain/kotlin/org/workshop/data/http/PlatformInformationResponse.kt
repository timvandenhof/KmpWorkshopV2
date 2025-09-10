package org.workshop.data.http

import kotlinx.serialization.Serializable

@Serializable
data class PlatformInformationResponse(
    val station: String,
    val platform: String,
    val directionFromLeftToRight: String,
    val platformItems: List<PlatformItem>,
    val platformDirections: Map<String, DirectionalPlatform> = emptyMap()
)

@Serializable
data class PlatformItem(
    val position: Double,
    val type: String,
    val platformLetter: String = "",
    val bakBord: Double? = null,
    val bakBordKrom: Double? = null,
    val fase: String = "",
    val description: String = "",
    val bakBordKromOrElseBakBord: Double? = null
)

@Serializable
data class DirectionalPlatform(
    val directionalPlatformItems: List<PlatformItem>
)