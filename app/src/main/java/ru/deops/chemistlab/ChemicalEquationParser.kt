package ru.deops.chemistlab

data class EquationBalance(val balanced:Boolean,val left:Map<String,Int>,val right:Map<String,Int>,val message:String)

object ChemicalEquationParser {
    fun check(equationLeft:String,equationRight:String):EquationBalance {
        val left=parseSide(equationLeft)
        if(left.second!=null) return EquationBalance(false,left.first, emptyMap(), "Левая сторона: "+left.second)
        val right=parseSide(equationRight)
        if(right.second!=null) return EquationBalance(false,left.first,right.first,"Правая сторона: "+right.second)
        val keys=(left.first.keys+right.first.keys).toSortedSet()
        val balanced=keys.all { (left.first[it] ?: 0)==(right.first[it] ?: 0) }
        val details=keys.joinToString("; ") { it+": "+(left.first[it] ?: 0)+" → "+(right.first[it] ?: 0) }
        return EquationBalance(balanced,left.first,right.first,if(balanced) "Баланс атомов соблюдён. Это не доказывает, что реакция реально протекает." else "Атомный состав не сбалансирован: "+details)
    }

    private fun parseSide(side:String):Pair<Map<String,Int>,String?> {
        val total=linkedMapOf<String,Int>()
        val terms=side.split("+").map { it.trim() }
        if(terms.isEmpty() || terms.any { it.isBlank() }) return Pair(emptyMap(),"Добавь формулы веществ через знак +")
        for(term in terms) {
            val match=Regex("^([0-9]*)([A-Z].*)$").matchEntire(term)
                ?: return Pair(total,"Не удалось разобрать вещество: "+term)
            val coefficient=match.groupValues[1].ifEmpty { "1" }.toIntOrNull()
                ?: return Pair(total,"Слишком большой коэффициент")
            if(coefficient<=0 || coefficient>10000) return Pair(total,"Коэффициент должен быть от 1 до 10000")
            val parsed=FormulaParser.parse(match.groupValues[2])
            if(parsed.error!=null) return Pair(total,parsed.error)
            parsed.atoms.forEach { (symbol,count) -> total[symbol]=(total[symbol] ?: 0)+count*coefficient }
        }
        return Pair(total,null)
    }
}