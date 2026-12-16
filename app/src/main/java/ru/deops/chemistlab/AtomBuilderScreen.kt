package ru.deops.chemistlab
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.background
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun AtomBuilderScreen(protons:Int, neutrons:Int, electrons:Int, onProtons:(Int)->Unit, onNeutrons:(Int)->Unit, onElectrons:(Int)->Unit, onSave:()->Unit) {
    Text("Конструктор атома", fontSize=20.sp, fontWeight=FontWeight.Bold)
    Text("Изменяй количество частиц и наблюдай за элементом, изотопом и зарядом.", fontSize=12.sp, color=Color.LightGray)
    NucleusSketch(protons, neutrons)
    AtomShellView(protons = protons, electrons = electrons)
    ParticleCounter("Протоны",protons,1,118,onProtons)
    ParticleCounter("Нейтроны",neutrons,0,180,onNeutrons)
    ParticleCounter("Электроны",electrons,0,118,onElectrons)
    val element=elements.firstOrNull { it.z==protons }
    Card(colors=CardDefaults.cardColors(containerColor=Color(0xFF172338)), modifier=Modifier.fillMaxWidth().padding(top=8.dp)) {
        Column(Modifier.padding(14.dp)) {
            Text(element?.let { it.name+" ("+it.symbol+")" } ?: "Элемент не определён",fontSize=18.sp,fontWeight=FontWeight.Bold,color=Color(0xFF43D9C3))
            Text("Атомный номер: "+protons)
            Text("Массовое число модели: "+(protons+neutrons))
            Text("Заряд иона: "+(protons-electrons))
            Text(if(protons==electrons) "Нейтральная частица" else if(protons>electrons) "Положительный ион (катион)" else "Отрицательный ион (анион)")
            Text("Смена числа протонов означает другой химический элемент, а не обычную химическую реакцию.",fontSize=12.sp,color=Color.LightGray)
            Button(onClick=onSave,modifier=Modifier.fillMaxWidth()) { Text("Сохранить модель в журнал") }
        }
    }
}

@Composable
fun ParticleCounter(label:String,value:Int,min:Int,max:Int,onChange:(Int)->Unit) {
    Card(colors=CardDefaults.cardColors(containerColor=Color(0xFF172338)), modifier=Modifier.fillMaxWidth().padding(vertical=4.dp)) {
        Row(Modifier.fillMaxWidth().padding(horizontal=10.dp,vertical=4.dp),verticalAlignment=androidx.compose.ui.Alignment.CenterVertically) {
            Text(label,modifier=Modifier.weight(1f))
            TextButton(onClick={onChange((value-1).coerceAtLeast(min))}) { Text("−",fontSize=20.sp) }
            Text(value.toString(),fontSize=18.sp,fontWeight=FontWeight.Bold)
            TextButton(onClick={onChange((value+1).coerceAtMost(max))}) { Text("+",fontSize=20.sp) }
        }
    }
}

@Composable
fun NucleusSketch(protons: Int, neutrons: Int) {
    val total = protons + neutrons
    val shownProtons = protons.coerceAtMost(24)
    val shownNeutrons = neutrons.coerceAtMost(24)
    val particles = List(shownProtons) { true } + List(shownNeutrons) { false }

    Card(
        colors = CardDefaults.cardColors(containerColor = Color(0xFF101D30)),
        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)
    ) {
        Column(Modifier.fillMaxWidth().padding(12.dp)) {
            Text("Схема ядра", color = Color(0xFF43D9C3), fontWeight = FontWeight.Bold)
            Text(
                "Протоны и нейтроны показаны условными частицами; размеры, расстояния и порядок расположения не соответствуют реальному масштабу.",
                color = Color.LightGray,
                fontSize = 10.sp
            )
            Spacer(Modifier.height(8.dp))
            particles.chunked(8).forEach { line ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center
                ) {
                    line.forEach { proton ->
                        Box(
                            modifier = Modifier
                                .padding(2.dp)
                                .size(22.dp)
                                .background(
                                    if (proton) Color(0xFFE56B6F) else Color(0xFF71849B),
                                    CircleShape
                                ),
                            contentAlignment = androidx.compose.ui.Alignment.Center
                        ) {
                            Text(
                                if (proton) "+" else "0",
                                color = Color.White,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
            if (total > particles.size) {
                Text(
                    "Показано ${particles.size} из ${total} нуклонов. Полное количество: ${protons} протонов и ${neutrons} нейтронов.",
                    color = Color.LightGray,
                    fontSize = 10.sp
                )
            } else {
                Text(
                    "Всего нуклонов: ${total}",
                    color = Color.LightGray,
                    fontSize = 10.sp
                )
            }
            Row(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                Text("● Протоны: ${protons}", color = Color(0xFFE98B8E), fontSize = 11.sp)
                Text("● Нейтроны: ${neutrons}", color = Color(0xFF9AADC2), fontSize = 11.sp)
            }
        }
    }
}
