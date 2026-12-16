package ru.deops.chemistlab
import androidx.compose.foundation.layout.*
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