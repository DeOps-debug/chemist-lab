package ru.deops.chemistlab

data class Orbital(val label: String, val capacity: Int)

object AtomicStructure {
    private val order = listOf(
        Orbital("1s",2), Orbital("2s",2), Orbital("2p",6), Orbital("3s",2),
        Orbital("3p",6), Orbital("4s",2), Orbital("3d",10), Orbital("4p",6),
        Orbital("5s",2), Orbital("4d",10), Orbital("5p",6), Orbital("6s",2),
        Orbital("4f",14), Orbital("5d",10), Orbital("6p",6), Orbital("7s",2),
        Orbital("5f",14), Orbital("6d",10), Orbital("7p",6)
    )

    fun configuration(atomicNumber: Int, charge: Int = 0): String {
        var electrons = (atomicNumber - charge).coerceIn(0, 118)
        val result = mutableListOf<String>()
        order.forEach { orbital ->
            if (electrons <= 0) return@forEach
            val count = minOf(electrons, orbital.capacity)
            result += "${orbital.label}$count"
            electrons -= count
        }
        return result.joinToString(" ")
    }

    fun shellDistribution(atomicNumber: Int, charge: Int = 0): List<Int> {
        var electrons = (atomicNumber - charge).coerceIn(0, 118)
        val shells = MutableList(7) { 0 }
        order.forEach { orbital ->
            if (electrons <= 0) return@forEach
            val count = minOf(electrons, orbital.capacity)
            val principal = orbital.label.substringBefore('s').substringBefore('p').substringBefore('d').substringBefore('f').toInt()
            shells[principal - 1] += count
            electrons -= count
        }
        return shells.filter { it > 0 }
    }
}
