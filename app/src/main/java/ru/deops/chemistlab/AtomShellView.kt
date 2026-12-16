package ru.deops.chemistlab

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/** Educational Bohr-style sketch; not a quantum-mechanical orbital model. */
@Composable
fun AtomShellView(protons: Int, electrons: Int) {
    val shells = AtomicStructure.shellDistribution(protons, protons - electrons)
    Card(colors = CardDefaults.cardColors(containerColor = Color(0xFF101D30)), modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
        Column(Modifier.fillMaxWidth().padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text("Электронные оболочки", color = Color(0xFF43D9C3), fontWeight = FontWeight.Bold)
            Text("Условная модель Бора: заполнение уровней рассчитано приближённо.", color = Color.LightGray, fontSize = 10.sp)
            Canvas(Modifier.fillMaxWidth().height(260.dp)) {
                val center = Offset(size.width / 2f, size.height / 2f)
                val maxRadius = minOf(size.width * 0.43f, size.height * 0.43f)
                val ringGap = maxRadius / 7f
                for (shellIndex in shells.indices) {
                    val radius = ringGap * (shellIndex + 1)
                    drawCircle(Color(0xFF52657C), radius, center, style = androidx.compose.ui.graphics.drawscope.Stroke(width = 1.5.dp.toPx()))
                    val count = shells[shellIndex]
                    for (electronIndex in 0 until count) {
                        val angle = -PI / 2.0 + (2.0 * PI * electronIndex / count.coerceAtLeast(1))
                        val point = Offset(center.x + radius * cos(angle).toFloat(), center.y + radius * sin(angle).toFloat())
                        drawCircle(Color(0xFF43D9C3), 4.5.dp.toPx(), point)
                    }
                }
                drawCircle(Color(0xFFE56B6F), 19.dp.toPx(), center)
            }
            Text("Ядро: $protons p⁺   •   Электроны: $electrons e⁻", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
            Text(shells.mapIndexed { index, count -> "${index + 1}-й уровень: $count" }.joinToString("   •   "), color = Color.LightGray, fontSize = 11.sp)
            Text("Схема не показывает реальные орбитали, вероятностные облака и масштабы расстояний.", color = Color.LightGray, fontSize = 10.sp)
        }
    }
}
