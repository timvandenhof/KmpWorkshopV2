package org.workshop.ui.platformboard

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun PlatformBoard(
    items: List<PlatformBoardUiItem>,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(50.dp)
            .background(Color.Cyan)
            .padding(horizontal = 8.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxSize(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            items.forEach { item ->
                if (item.label.isBlank()) return

                val color = when (item.type) {
                    "PERRONBEGIN" -> Color.Yellow
                    "PERRONEINDE" -> Color.Red
                    "LETTERBORD" -> Color.Green
                    "LIFT", "TRAP", "ROLTRAP" -> Color.Gray
                    "BAKBORD" -> Color.Blue
                    "BAKBORDEINDE" -> Color.Magenta
                    else -> Color.Black
                }

                Box(
                    modifier = Modifier
                        .width((item.position * 1.5).dp)
                        .fillMaxHeight(),
                    contentAlignment = Alignment.Center
                ) {
                    Card(
                        shape = RoundedCornerShape(6.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = color,
                            contentColor = Color.White
                        ),
                        modifier = Modifier.padding(horizontal = 1.dp)
                    ) {
                        Text(
                            text = item.label,
                            style = MaterialTheme.typography.labelSmall,
                            modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp)
                        )
                    }
                }
            }
        }
    }
}