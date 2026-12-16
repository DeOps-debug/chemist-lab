package ru.deops.chemistlab

import android.os.Bundle
import android.content.Context
import android.util.Base64
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class Element(val z:Int, val symbol:String, val name:String, val mass:Int, val family:String) {
    val neutrons:Int get() = (mass-z).coerceAtLeast(0)
}
data class Experiment(val formula:String, val result:String, val note:String)

val elements = listOf(
"Водород|H|1|Неметалл","Гелий|He|4|Инертный газ","Литий|Li|7|Щелочной металл","Бериллий|Be|9|Щелочноземельный металл","Бор|B|11|Металлоид","Углерод|C|12|Неметалл","Азот|N|14|Неметалл","Кислород|O|16|Неметалл","Фтор|F|19|Галоген","Неон|Ne|20|Инертный газ",
"Натрий|Na|23|Щелочной металл","Магний|Mg|24|Щелочноземельный металл","Алюминий|Al|27|Постпереходный металл","Кремний|Si|28|Металлоид","Фосфор|P|31|Неметалл","Сера|S|32|Неметалл","Хлор|Cl|35|Галоген","Аргон|Ar|40|Инертный газ","Калий|K|39|Щелочной металл","Кальций|Ca|40|Щелочноземельный металл",
"Скандий|Sc|45|Переходный металл","Титан|Ti|48|Переходный металл","Ванадий|V|51|Переходный металл","Хром|Cr|52|Переходный металл","Марганец|Mn|55|Переходный металл","Железо|Fe|56|Переходный металл","Кобальт|Co|59|Переходный металл","Никель|Ni|59|Переходный металл","Медь|Cu|64|Переходный металл","Цинк|Zn|65|Переходный металл",
"Галлий|Ga|70|Постпереходный металл","Германий|Ge|73|Металлоид","Мышьяк|As|75|Металлоид","Селен|Se|79|Неметалл","Бром|Br|80|Галоген","Криптон|Kr|84|Инертный газ","Рубидий|Rb|85|Щелочной металл","Стронций|Sr|88|Щелочноземельный металл","Иттрий|Y|89|Переходный металл","Цирконий|Zr|91|Переходный металл",
"Ниобий|Nb|93|Переходный металл","Молибден|Mo|96|Переходный металл","Технеций|Tc|98|Переходный металл","Рутений|Ru|101|Переходный металл","Родий|Rh|103|Переходный металл","Палладий|Pd|106|Переходный металл","Серебро|Ag|108|Переходный металл","Кадмий|Cd|112|Переходный металл","Индий|In|115|Постпереходный металл","Олово|Sn|119|Постпереходный металл",
"Сурьма|Sb|122|Металлоид","Теллур|Te|128|Металлоид","Йод|I|127|Галоген","Ксенон|Xe|131|Инертный газ","Цезий|Cs|133|Щелочной металл","Барий|Ba|137|Щелочноземельный металл","Лантан|La|139|Лантаноид","Церий|Ce|140|Лантаноид","Празеодим|Pr|141|Лантаноид","Неодим|Nd|144|Лантаноид",
"Прометий|Pm|145|Лантаноид","Самарий|Sm|150|Лантаноид","Европий|Eu|152|Лантаноид","Гадолиний|Gd|157|Лантаноид","Тербий|Tb|159|Лантаноид","Диспрозий|Dy|163|Лантаноид","Гольмий|Ho|165|Лантаноид","Эрбий|Er|167|Лантаноид","Тулий|Tm|169|Лантаноид","Иттербий|Yb|173|Лантаноид",
"Лютеций|Lu|175|Лантаноид","Гафний|Hf|178|Переходный металл","Тантал|Ta|181|Переходный металл","Вольфрам|W|184|Переходный металл","Рений|Re|186|Переходный металл","Осмий|Os|190|Переходный металл","Иридий|Ir|192|Переходный металл","Платина|Pt|195|Переходный металл","Золото|Au|197|Переходный металл","Ртуть|Hg|201|Переходный металл",
"Таллий|Tl|204|Постпереходный металл","Свинец|Pb|207|Постпереходный металл","Висмут|Bi|209|Постпереходный металл","Полоний|Po|209|Постпереходный металл","Астат|At|210|Галоген","Радон|Rn|222|Инертный газ","Франций|Fr|223|Щелочной металл","Радий|Ra|226|Щелочноземельный металл","Актиний|Ac|227|Актиноид","Торий|Th|232|Актиноид",
"Протактиний|Pa|231|Актиноид","Уран|U|238|Актиноид","Нептуний|Np|237|Актиноид","Плутоний|Pu|244|Актиноид","Америций|Am|243|Актиноид","Кюрий|Cm|247|Актиноид","Берклий|Bk|247|Актиноид","Калифорний|Cf|251|Актиноид","Эйнштейний|Es|252|Актиноид","Фермий|Fm|257|Актиноид",
"Менделевий|Md|258|Актиноид","Нобелий|No|259|Актиноид","Лоуренсий|Lr|266|Актиноид","Резерфордий|Rf|267|Переходный металл","Дубний|Db|268|Переходный металл","Сиборгий|Sg|269|Переходный металл","Борий|Bh|270|Переходный металл","Хассий|Hs|277|Переходный металл","Мейтнерий|Mt|278|Неизвестные свойства","Дармштадтий|Ds|281|Неизвестные свойства",
"Рентгений|Rg|282|Неизвестные свойства","Коперниций|Cn|285|Неизвестные свойства","Нихоний|Nh|286|Неизвестные свойства","Флеровий|Fl|289|Неизвестные свойства","Московий|Mc|290|Неизвестные свойства","Ливерморий|Lv|293|Неизвестные свойства","Теннессин|Ts|294|Галоген","Оганесон|Og|294|Инертный газ"
).mapIndexed { index, row -> val p=row.split("|"); Element(index+1,p[1],p[0],p[2].toInt(),p[3]) }

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) { super.onCreate(savedInstanceState); setContent { ChemistApp(this@MainActivity) } }
}

@Composable
fun ChemistApp(context: Context) {
    var page by remember { mutableStateOf(0) }
    var selected by remember { mutableStateOf<Element?>(null) }
    var search by remember { mutableStateOf("") }
    var left by remember { mutableStateOf(elements[0]) }
    var right by remember { mutableStateOf(elements[7]) }
    var nucleusProtons by remember { mutableIntStateOf(6) }
    var nucleusNeutrons by remember { mutableIntStateOf(6) }
    var cloudElectrons by remember { mutableIntStateOf(6) }
    val prefs = remember { context.getSharedPreferences("chemist_lab", Context.MODE_PRIVATE) }
    val journal = remember {
        mutableStateListOf<Experiment>().apply {
            prefs.getString("journal", "")!!.split("\n").filter { it.isNotBlank() }.forEach { line ->
                runCatching {
                    val p = line.split("|")
                    add(Experiment(
                        String(Base64.decode(p[0], Base64.NO_WRAP), Charsets.UTF_8),
                        String(Base64.decode(p[1], Base64.NO_WRAP), Charsets.UTF_8),
                        String(Base64.decode(p[2], Base64.NO_WRAP), Charsets.UTF_8)
                    ))
                }
            }
        }
    }
    fun persistJournal() {
        val encoded = journal.joinToString("\n") { item ->
            listOf(item.formula, item.result, item.note).joinToString("|") {
                Base64.encodeToString(it.toByteArray(Charsets.UTF_8), Base64.NO_WRAP)
            }
        }
        prefs.edit().putString("journal", encoded).apply()
    }
    val bg = Color(0xFF0B1220)
    val panel = Color(0xFF172338)
    val accent = Color(0xFF43D9C3)
    MaterialTheme(colorScheme = darkColorScheme(primary=accent, background=bg, surface=panel)) {
        Scaffold(containerColor=bg, bottomBar={
            NavigationBar(containerColor=panel) {
                listOf("Таблица","Лаборатория","Открытия","Атом","Уравнения","Молекулы").forEachIndexed { i, label ->
                    NavigationBarItem(selected=page==i,onClick={page=i;selected=null},icon={},label={Text(label,fontSize=11.sp)})
                }
            }
        }) { pad ->
            Column(Modifier.fillMaxSize().padding(pad).padding(14.dp)) {
                Text("ХИМИК",fontSize=28.sp,fontWeight=FontWeight.Black,color=accent)
                Text("Виртуальная научная лаборатория • версия 0.1",color=Color.LightGray,fontSize=12.sp)
                Spacer(Modifier.height(12.dp))
                when(page) {
                    0 -> {
                        OutlinedTextField(value=search,onValueChange={search=it},label={Text("Найти элемент по названию или символу")},modifier=Modifier.fillMaxWidth(),singleLine=true)
                        Spacer(Modifier.height(8.dp))
                        Text("118 элементов • выбери атом для изучения",color=Color.LightGray,fontSize=12.sp)
                        LazyVerticalGrid(columns=GridCells.Fixed(5),contentPadding=PaddingValues(vertical=8.dp),horizontalArrangement=Arrangement.spacedBy(6.dp),verticalArrangement=Arrangement.spacedBy(6.dp),modifier=Modifier.weight(1f)) {
                            items(elements.filter { it.name.contains(search,true)||it.symbol.contains(search,true)||it.z.toString()==search }) { e ->
                                Card(colors=CardDefaults.cardColors(containerColor=if(selected==e) accent else panel),modifier=Modifier.fillMaxWidth().clickable { selected=e }) {
                                    Column(Modifier.padding(7.dp),horizontalAlignment=Alignment.CenterHorizontally) {
                                        Text(e.z.toString(),fontSize=9.sp,color=if(selected==e) bg else Color.LightGray)
                                        Text(e.symbol,fontSize=22.sp,fontWeight=FontWeight.Bold,color=if(selected==e) bg else Color.White)
                                        Text(e.name,fontSize=8.sp,color=if(selected==e) bg else Color.LightGray,maxLines=1)
                                    }
                                }
                            }
                        }
                        selected?.let { ElementInfo(it) }
                    }
                    1 -> {
                        Text("Сборка виртуального эксперимента",fontSize=18.sp,fontWeight=FontWeight.Bold)
                        Spacer(Modifier.height(10.dp))
                        ElementPicker("Первый элемент",left){left=it}
                        ElementPicker("Второй элемент",right){right=it}
                        Card(colors=CardDefaults.cardColors(containerColor=panel),modifier=Modifier.fillMaxWidth()) {
                            Column(Modifier.padding(14.dp)) {
                                Text("${left.symbol} + ${right.symbol}",fontSize=26.sp,fontWeight=FontWeight.Bold,color=accent)
                                Text("Атомные номера: ${left.z} и ${right.z}")
                                Text("Ядерные заряды: +${left.z} и +${right.z}")
                                Text("Сумма протонов двух ядер: ${left.z+right.z}")
                                Spacer(Modifier.height(8.dp))
                                Text("Важно: смешивание атомов не складывает их в новый элемент. Химические реакции перестраивают электронные связи, а ядерные превращения требуют отдельных физических процессов.",fontSize=12.sp,color=Color.LightGray)
                            }
                        }
                        Spacer(Modifier.height(10.dp))
                        Button(onClick={
                            val same=left==right
                            val text=if(same) "Выбраны два атома одного элемента. Это модель пары частиц, а не новая реакция." else "Обычная химическая смесь ${left.name} и ${right.name}. Без заданных условий нельзя утверждать, что образуется конкретное соединение."
                            val formula="${left.symbol} + ${right.symbol}"
                            journal.add(0,Experiment(formula,text,"Автоматический анализ: нужны агрегатное состояние, температура, давление и среда. Результат гипотеза, не доказательство нового элемента.")); persistJournal()
                        },modifier=Modifier.fillMaxWidth()) { Text("Провести анализ ИИ") }
                        Text("Модель пока выполняет безопасный качественный анализ; численное моделирование реакций и ядерных сечений будет отдельным модулем.",fontSize=11.sp,color=Color.LightGray)
                    }
                    2 -> {
                        Text("Журнал исследований",fontSize=20.sp,fontWeight=FontWeight.Bold)
                        if(journal.isEmpty()) Text("Пока экспериментов нет. Перейди в лабораторию и запусти первый анализ.",color=Color.LightGray)
                        journal.forEach { item ->
                            Card(colors=CardDefaults.cardColors(containerColor=panel),modifier=Modifier.fillMaxWidth().padding(vertical=4.dp)) {
                                Column(Modifier.padding(12.dp)) { Text(item.formula,color=accent,fontWeight=FontWeight.Bold);Text(item.result);Text(item.note,fontSize=11.sp,color=Color.LightGray) }
                            }
                        }
                    }
                    3 -> {
                        Column(Modifier.weight(1f).verticalScroll(rememberScrollState())) {
                            AtomBuilderScreen(nucleusProtons,nucleusNeutrons,cloudElectrons,
                                { nucleusProtons=it },{ nucleusNeutrons=it },{ cloudElectrons=it },{
                                    val item=elements.firstOrNull { it.z==nucleusProtons }
                                    journal.add(0,Experiment((item?.symbol ?: "Z"+nucleusProtons)+"-"+(nucleusProtons+nucleusNeutrons),
                                        "Модель атома: "+nucleusProtons+" протонов, "+nucleusNeutrons+" нейтронов, "+cloudElectrons+" электронов. Заряд "+(nucleusProtons-cloudElectrons)+".",
                                        "Существование и стабильность такого нуклида не проверены."))
                                    persistJournal()
                                })
                        }
                    }
                    4 -> {
                        EquationBalanceScreen()
                    }
                    else -> {
                        MolecularLabScreen(journal) { item ->
                            journal.add(0, item)
                            persistJournal()
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ElementInfo(e:Element) {
    Card(colors=CardDefaults.cardColors(containerColor=Color(0xFF20344A)),modifier=Modifier.fillMaxWidth().padding(top=8.dp)) {
        Column(Modifier.padding(12.dp)) {
            Text("${e.name} (${e.symbol}) • № ${e.z}",fontSize=18.sp,fontWeight=FontWeight.Bold,color=Color(0xFF43D9C3))
            Text("Протоны: ${e.z}    Электроны нейтрального атома: ${e.z}")
            Text("Нейтроны: примерно ${e.neutrons} (для указанного массового числа ${e.mass})")
            Text("Массовое число модели: ${e.mass}")
            Text("Семейство: ${e.family}")
            Text("Электронная конфигурация (приближённая):")
            Text(AtomicStructure.configuration(e.z), fontSize=12.sp)
            Text("Электронные оболочки: ${AtomicStructure.shellDistribution(e.z).joinToString(" · ")}")
            Text("Изотопы: у элемента могут существовать разные числа нейтронов; здесь показан один ориентировочный нуклид.")
            PeriodicData.selected[e.symbol]?.let { data ->
                Text("Известные изотопы (массовое число):",fontWeight=FontWeight.Bold)
                data.commonIsotopes.forEach { isotope ->
                    Text("• ${e.symbol}-${isotope.massNumber}: нейтронов ${isotope.massNumber-e.z}; "+(isotope.abundancePercent?.let { "распространённость ${it}%" } ?: "распространённость не указана")+"; "+if(isotope.stable) "стабилен" else "радиоактивен/стабильность не подтверждена"),fontSize=11.sp)
                }
                Text("Степени окисления: ${data.oxidationStates}",fontSize=12.sp)
                Text("Справочная конфигурация: ${data.electronConfiguration}",fontSize=12.sp)
                if(data.caveat.isNotBlank()) Text(data.caveat,fontSize=11.sp,color=Color.LightGray)
            }
        }
    }
}

@Composable
fun ElementPicker(label:String,value:Element,onPick:(Element)->Unit) {
    var expanded by remember { mutableStateOf(false) }
    Column {
        Text(label,color=Color.LightGray,fontSize=12.sp)
        Box {
            OutlinedButton(onClick={expanded=true},modifier=Modifier.fillMaxWidth()) { Text("${value.name} (${value.symbol}) — №${value.z}") }
            DropdownMenu(expanded=expanded,onDismissRequest={expanded=false},modifier=Modifier.heightIn(max=360.dp)) {
                elements.forEach { e -> DropdownMenuItem(text={Text("${e.z}. ${e.name} (${e.symbol})")},onClick={onPick(e);expanded=false}) }
            }
        }
    }
}
