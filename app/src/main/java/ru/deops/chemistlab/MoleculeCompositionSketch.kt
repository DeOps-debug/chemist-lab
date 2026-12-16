package ru.deops.chemistlab

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * A composition-only sketch. Circle positions and colors are illustrative;
 * they do not represent bonds, molecular geometry, or a simulated structure.
 */
@Composable
fun MoleculeCompositionSketch(composition: Map<String, Int>) {
    val palette = mapOf(
        "H" to Color(0xFFE8F1FF),
        "C" to Color(0xFF596579),
        "N" to Color(0xFF4D83E6),
        "O" to Color(0xFFE45B62),
        "S" to Color(0xFFE4C34E),
        "P" to Color(0xFFE58B43),
        "Cl" to Color(0xFF53B978),
        "Na" to Color(0xFF9B79D6),
        "Fe" to Color(0xFFB87955)
    )
    val atoms = composition.toSortedMap().flatMap { (symbol, count) ->
        List(count.coerceAtMost(24)) { symbol }
    }.take(24)
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF101D30)),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text("Схема элементного состава", color = Color(0xFF43D9C3), fontWeight = FontWeight.Bold)
            Text(
                "Каждый кружок — условное обозначение атома. Связи и реальные расстояния не моделируются.",
                color = Color.LightGray,
                fontSize = 11.sp
            )
            atoms.chunked(6).forEach { line ->
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    line.forEach { symbol ->
                        Box(
                            modifier = Modifier
                                .size(if (symbol == "H") 34.dp else 42.dp)
                                .background(palette[symbol] ?: Color(0xFF6F8DAA), CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                symbol,
                                color = if (symbol == "H" || symbol == "S") Color(0xFF172338) else Color.White,
                                fontWeight = FontWeight.Bold,
                                fontSize = 12.sp
                            )
                        }
                    }
                }
            }
            if (composition.values.sum() > atoms.size) {
                Text(
                    "Показаны первые " + atoms.size + " атомов; остальные учтены в числовом составе.",
                    color = Color.LightGray,
                    fontSize = 10.sp
                )
            }
            Spacer(Modifier.size(2.dp))
            Text(
                composition.toSortedMap().entries.joinToString("   ") { it.key + ": " + it.value },
                color = Color.White,
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
}
