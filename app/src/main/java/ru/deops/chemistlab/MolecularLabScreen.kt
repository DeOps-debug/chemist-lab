package ru.deops.chemistlab

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun MolecularLabScreen(
    journal: List<Experiment>,
    onSave: (Experiment) -> Unit
) {
    var formula by remember { mutableStateOf("Ca(OH)2") }
    var first by remember { mutableStateOf("H2O2") }
    var second by remember { mutableStateOf("H2O") }
    var report by remember { mutableStateOf<LabAnalyzer.Report?>(null) }
    var comparison by remember { mutableStateOf<LabAnalyzer.Report?>(null) }

    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text("Молекулярная лаборатория", fontSize = 20.sp, fontWeight = FontWeight.Bold)
        Text(
            "Вводи формулы, проверяй состав и ищи похожие записи в журнале. Это анализ состава, а не предсказание реакции.",
            fontSize = 12.sp, color = Color.LightGray
        )
        OutlinedTextField(
            value = formula, onValueChange = { formula = it },
            label = { Text("Формула вещества") }, modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )
        Button(
            onClick = { report = LabAnalyzer.analyzeFormula(formula) },
            modifier = Modifier.fillMaxWidth()
        ) { Text("Разобрать формулу") }

        report?.let { result ->
            Card(colors = CardDefaults.cardColors(containerColor = Color(0xFF172338))) {
                Column(Modifier.fillMaxWidth().padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(result.message, color = if (result.status == LabAnalyzer.Status.INVALID_FORMULA) Color(0xFFFF8A80) else Color(0xFF43D9C3), fontWeight = FontWeight.Bold)
                    if (result.composition.isNotEmpty()) {
                        MoleculeCompositionSketch(result.composition)
                        Text("Состав:", fontWeight = FontWeight.Bold)
                        result.composition.toSortedMap().forEach { (symbol, count) ->
                            Text("$symbol — $count атом(ов)")
                        }
                        Text("Всего атомов: ${result.atomCount}; элементов: ${result.elementCount}")
                    }
                    result.limitations.forEach { Text("• $it", fontSize = 11.sp, color = Color.LightGray) }
                    Button(
                        onClick = {
                            onSave(Experiment(result.formula, result.message, "Локальный анализатор состава. ${result.limitations.joinToString(" ")}"))
                        },
                        enabled = result.status != LabAnalyzer.Status.INVALID_FORMULA,
                        modifier = Modifier.fillMaxWidth()
                    ) { Text("Сохранить анализ в журнал") }
                }
            }
        }

        Divider(color = Color(0xFF40536A))
        Text("Сравнение двух формул", fontWeight = FontWeight.Bold)
        OutlinedTextField(value = first, onValueChange = { first = it }, label = { Text("Первая формула / состав") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = second, onValueChange = { second = it }, label = { Text("Вторая формула / состав") }, modifier = Modifier.fillMaxWidth())
        Button(onClick = { comparison = LabAnalyzer.compareCompositions(first, second) }, modifier = Modifier.fillMaxWidth()) {
            Text("Сравнить количество атомов")
        }
        comparison?.let { result ->
            Card(colors = CardDefaults.cardColors(containerColor = Color(0xFF172338))) {
                Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(result.message, color = if (result.status == LabAnalyzer.Status.SAME_ATOM_COMPOSITION) Color(0xFF43D9C3) else Color.White)
                    result.limitations.forEach { Text("• $it", fontSize = 11.sp, color = Color.LightGray) }
                    Button(
                        onClick = { onSave(Experiment(result.formula, result.message, "Сравнение элементного состава. ${result.limitations.joinToString(" ")}")) },
                        enabled = result.status == LabAnalyzer.Status.SAME_ATOM_COMPOSITION || result.status == LabAnalyzer.Status.DIFFERENT_ATOM_COMPOSITION,
                        modifier = Modifier.fillMaxWidth()
                    ) { Text("Сохранить сравнение") }
                }
            }
        }

        Divider(color = Color(0xFF40536A))
        Text("Совпадения в журнале", fontWeight = FontWeight.Bold)
        val matches = LabAnalyzer.findCompositionMatches(formula, journal)
        if (matches.isEmpty()) {
            Text("Для текущей формулы совпадений пока нет.", color = Color.LightGray, fontSize = 12.sp)
        } else {
            matches.forEach { item ->
                Card(colors = CardDefaults.cardColors(containerColor = Color(0xFF172338)), modifier = Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(10.dp)) {
                        Text(item.formula, color = Color(0xFF43D9C3), fontWeight = FontWeight.Bold)
                        Text(item.result, fontSize = 12.sp)
                    }
                }
            }
        }
        Text("Примеры: H2O, Ca(OH)2, Al2(SO4)3, Fe2O3.", color = Color.LightGray, fontSize = 11.sp)
    }
}
