package org.workshop.ui.platformboard

//import org.workshop.data.http.PlatformInformationResponse

data class PlatformBoardUiItem(
    val position: Double,
    val label: String,
    val type: String,
    val fase: String,
    val description: String
)

//fun PlatformInformationResponse.toBoardItems(): List<PlatformBoardUiItem> {
//    val mainItems = platformItems.map {
//        PlatformBoardUiItem(
//            position = it.position,
//            label = it.platformLetter.ifEmpty { it.type },
//            type = it.type,
//            fase = it.fase,
//            description = it.description
//        )
//    }
//
//    val directionalItems = platformDirections.flatMap { (_, dir) ->
//        dir.directionalPlatformItems.map {
//            PlatformBoardUiItem(
//                position = it.position,
//                label = it.platformLetter.ifEmpty { it.type },
//                type = it.type,
//                fase = it.fase,
//                description = it.description
//            )
//        }
//    }
//
//    return (mainItems + directionalItems).sortedBy { it.position }
//}
