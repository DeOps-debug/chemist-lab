package ru.deops.chemistlab

/**
 * Deterministic local chemistry checks. This is a rule-based analyzer, not an AI
 * model and not a reaction predictor. A valid formula is not proof that a
 * substance exists or can be synthesized.
 */
object LabAnalyzer {
    enum class Status { VALID_FORMULA, INVALID_FORMULA, SAME_ATOM_COMPOSITION, DIFFERENT_ATOM_COMPOSITION }

    data class Report(
        val status: Status,
        val formula: String,
        val atomCount: Int,
        val elementCount: Int,
        val composition: Map<String, Int>,
        val message: String,
        val limitations: List<String>
    )

    fun analyzeFormula(formula: String): Report {
        val parsed = FormulaParser.parse(formula.trim())
        if (parsed.error != null) {
            return Report(
                Status.INVALID_FORMULA, formula, 0, 0, emptyMap(),
                "Формула не распознана: ${parsed.error}",
                listOf("Проверь регистр символов элементов и индексы.", "Заряды, гидраты и точечная нотация пока не поддерживаются.")
            )
        }

        val total = parsed.atoms.values.fold(0L) { sum, count -> sum + count.toLong() }
        return Report(
            Status.VALID_FORMULA, formula, total.coerceAtMost(Int.MAX_VALUE.toLong()).toInt(),
            parsed.atoms.size, parsed.atoms,
            "Синтаксис формулы корректен. Найдено атомов: $total; элементов: ${parsed.atoms.size}.",
            listOf(
                "Проверка формулы не подтверждает, что вещество реально существует.",
                "Не рассчитываются структура, энергия, устойчивость, токсичность и способ получения вещества."
            )
        )
    }

    /** Compares atom counts only; it does not assert that a reaction occurs. */
    fun compareCompositions(first: String, second: String): Report {
        val a = FormulaParser.parse(first.trim())
        if (a.error != null) return invalidComparison(first, "Первая формула: ${a.error}")
        val b = FormulaParser.parse(second.trim())
        if (b.error != null) return invalidComparison(second, "Вторая формула: ${b.error}")

        val same = a.atoms == b.atoms
        val combined = (a.atoms.keys + b.atoms.keys).toSortedSet()
        val detail = combined.joinToString("; ") { symbol ->
            "$symbol: ${a.atoms[symbol] ?: 0} → ${b.atoms[symbol] ?: 0}"
        }
        val count = a.atoms.values.sum()
        return Report(
            if (same) Status.SAME_ATOM_COMPOSITION else Status.DIFFERENT_ATOM_COMPOSITION,
            "$first ⇄ $second", count, a.atoms.size, a.atoms,
            if (same) "Количество атомов каждого элемента совпадает. Это только совпадение состава, не доказательство превращения." else "Составы различаются: $detail",
            listOf("Сравниваются только количества атомов.", "Не учитываются заряды, энергия, условия реакции и кинетика.")
        )
    }

    private fun invalidComparison(formula: String, message: String) = Report(
        Status.INVALID_FORMULA,
        formula,
        0,
        0,
        emptyMap(),
        message,
        listOf("Исправь обе формулы и повтори сравнение.", "Сравниваются только количества атомов, а не возможность реакции.")
    )

    /** Finds journal entries with exactly the same parsed elemental composition. */
    fun findCompositionMatches(formula: String, journal: List<Experiment>): List<Experiment> {
        val target = FormulaParser.parse(formula.trim())
        if (target.error != null) return emptyList()
        return journal.filter { item ->
            // Comparison records contain two formulas separated by ⇄, not one parseable formula.
            if (item.formula.contains(" ⇄ ")) return@filter false
            val candidate = FormulaParser.parse(item.formula.trim())
            candidate.error == null && candidate.atoms == target.atoms
        }
    }
}
