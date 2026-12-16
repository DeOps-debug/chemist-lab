package ru.deops.chemistlab

/**
 * Parses neutral molecular formulae with element symbols, integer subscripts
 * and nested parentheses, e.g. Ca(OH)2 or Al2(SO4)3.
 * Hydrates, charges, dot notation and reaction conditions are intentionally
 * rejected rather than silently misinterpreted.
 */
object FormulaParser {
    data class ParseResult(val atoms: Map<String, Int>, val error: String? = null)

    fun parse(formula: String): ParseResult {
        if (formula.isBlank()) return ParseResult(emptyMap(), "Формула пустая")
        return try {
            val parser = Parser(formula)
            val atoms = parser.group(false)
            if (!parser.finished()) throw IllegalArgumentException("Лишние символы в формуле")
            ParseResult(atoms)
        } catch (e: IllegalArgumentException) {
            ParseResult(emptyMap(), e.message ?: "Не удалось разобрать формулу")
        }
    }

    private class Parser(private val source: String) {
        private var index = 0

        fun finished() = index == source.length

        fun group(nested: Boolean): Map<String, Int> {
            val result = linkedMapOf<String, Int>()
            while (index < source.length) {
                when (val c = source[index]) {
                    ')' -> {
                        if (!nested) throw IllegalArgumentException("Лишняя закрывающая скобка")
                        index++
                        return result
                    }
                    '(' -> {
                        index++
                        val inner = group(true)
                        if (inner.isEmpty()) throw IllegalArgumentException("Пустые скобки недопустимы")
                        val multiplier = number()
                        inner.forEach { (symbol, count) -> result[symbol] = safeAdd(result[symbol] ?: 0, safeMultiply(count, multiplier)) }
                    }
                    in 'A'..'Z' -> {
                        val symbol = buildString {
                            append(source[index++])
                            while (index < source.length && source[index] in 'a'..'z') append(source[index++])
                        }
                        if (elements.none { it.symbol == symbol }) throw IllegalArgumentException("Неизвестный символ элемента: $symbol")
                        result[symbol] = safeAdd(result[symbol] ?: 0, number())
                    }
                    else -> throw IllegalArgumentException("Недопустимый символ: $c")
                }
            }
            if (nested) throw IllegalArgumentException("Не закрыта скобка")
            return result
        }

        private fun safeMultiply(a: Int, b: Int): Int = try {
            Math.multiplyExact(a, b)
        } catch (_: ArithmeticException) {
            throw IllegalArgumentException("Слишком большое количество атомов")
        }

        private fun safeAdd(a: Int, b: Int): Int = try {
            Math.addExact(a, b)
        } catch (_: ArithmeticException) {
            throw IllegalArgumentException("Слишком большое количество атомов")
        }

        private fun number(): Int {
            val start = index
            while (index < source.length && source[index].isDigit()) index++
            if (start == index) return 1
            val value = source.substring(start, index).toIntOrNull()
                ?: throw IllegalArgumentException("Слишком большое число атомов")
            if (value <= 0 || value > 10000) throw IllegalArgumentException("Индекс должен быть от 1 до 10000")
            return value
        }
    }

    fun compare(left: String, right: String): ParseResult {
        val a = parse(left)
        if (a.error != null) return a
        val b = parse(right)
        if (b.error != null) return b
        return if (a.atoms == b.atoms) ParseResult(a.atoms)
        else ParseResult(emptyMap(), "Состав не совпадает: слева ${a.atoms}, справа ${b.atoms}")
    }
}
