package ru.deops.chemistlab
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun EquationBalanceScreen() {
    var left by remember { mutableStateOf("2H2 + O2") }
    var right by remember { mutableStateOf("2H2O") }
    var result by remember { mutableStateOf("Введи левую и правую стороны реакции.") }
    var valid by remember { mutableStateOf<Boolean?>(null) }
    Text("Проверка уравнения",fontSize=20.sp)
    Text("Считается количество атомов каждого элемента с учётом коэффициентов и индексов.",fontSize=12.sp,color=Color.LightGray)
    OutlinedTextField(value=left,onValueChange={left=it},label={Text("Левая сторона")},modifier=Modifier.fillMaxWidth())
    OutlinedTextField(value=right,onValueChange={right=it},label={Text("Правая сторона")},modifier=Modifier.fillMaxWidth())
    Button(onClick={
        val check=ChemicalEquationParser.check(left,right)
        result=check.message
        valid=check.balanced
    },modifier=Modifier.fillMaxWidth()) { Text("Проверить сохранение атомов") }
    Card(colors=CardDefaults.cardColors(containerColor=Color(0xFF172338)),modifier=Modifier.fillMaxWidth()) {
        Column(Modifier.padding(14.dp)) {
            Text(result,color=when(valid){true->Color(0xFF43D9C3);false->Color(0xFFFF8A80);else->Color.White})
            Text("Пример: 2H2 + O2 → 2H2O",fontSize=12.sp,color=Color.LightGray)
            Text("Проверка баланса не подтверждает, что реакция возможна при выбранных условиях.",fontSize=11.sp,color=Color.LightGray)
        }
    }
}