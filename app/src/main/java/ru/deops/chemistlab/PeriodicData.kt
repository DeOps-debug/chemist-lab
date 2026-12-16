package ru.deops.chemistlab

data class Isotope(val massNumber:Int,val abundancePercent:Double?,val stable:Boolean,val note:String="") {
    val neutrons:Int get() = massNumber
}

data class ElementScientificData(
    val symbol:String,
    val commonIsotopes:List<Isotope>,
    val oxidationStates:String,
    val electronConfiguration:String,
    val caveat:String=""
)

/**
 * Carefully scoped starter dataset. Isotope entries list mass numbers (not neutron counts);
 * neutron count is mass number minus proton number and is computed by isotopeFor().
 * Abundances are omitted unless the entry is intended as a simple teaching reference.
 */
object PeriodicData {
    val selected = mapOf(
        "H" to ElementScientificData("H",listOf(Isotope(1,99.985,true,"Протий"),Isotope(2,0.015,true,"Дейтерий"),Isotope(3,null,false,"Тритий, радиоактивен")),"+1, −1","1s¹"),
        "He" to ElementScientificData("He",listOf(Isotope(3,0.000137,true),Isotope(4,99.999863,true)),"0","1s²"),
        "Li" to ElementScientificData("Li",listOf(Isotope(6,7.59,true),Isotope(7,92.41,true)),"+1","[He] 2s¹"),
        "C" to ElementScientificData("C",listOf(Isotope(12,98.93,true),Isotope(13,1.07,true),Isotope(14,null,false,"Радиоактивен")),"−4, +2, +4","[He] 2s² 2p²"),
        "N" to ElementScientificData("N",listOf(Isotope(14,99.636,true),Isotope(15,0.364,true)),"−3, +1, +2, +3, +4, +5","[He] 2s² 2p³"),
        "O" to ElementScientificData("O",listOf(Isotope(16,99.757,true),Isotope(17,0.038,true),Isotope(18,0.205,true)),"−2, −1, +1, +2","[He] 2s² 2p⁴"),
        "Na" to ElementScientificData("Na",listOf(Isotope(23,100.0,true)),"+1","[Ne] 3s¹"),
        "Mg" to ElementScientificData("Mg",listOf(Isotope(24,78.99,true),Isotope(25,10.00,true),Isotope(26,11.01,true)),"+2","[Ne] 3s²"),
        "Al" to ElementScientificData("Al",listOf(Isotope(27,100.0,true)),"+3","[Ne] 3s² 3p¹"),
        "Si" to ElementScientificData("Si",listOf(Isotope(28,92.223,true),Isotope(29,4.685,true),Isotope(30,3.092,true)),"−4, +2, +4","[Ne] 3s² 3p²"),
        "P" to ElementScientificData("P",listOf(Isotope(31,100.0,true)),"−3, +3, +5","[Ne] 3s² 3p³"),
        "S" to ElementScientificData("S",listOf(Isotope(32,94.99,true),Isotope(33,0.75,true),Isotope(34,4.25,true),Isotope(36,0.01,true)),"−2, +2, +4, +6","[Ne] 3s² 3p⁴"),
        "Cl" to ElementScientificData("Cl",listOf(Isotope(35,75.76,true),Isotope(37,24.24,true)),"−1, +1, +3, +5, +7","[Ne] 3s² 3p⁵"),
        "Fe" to ElementScientificData("Fe",listOf(Isotope(54,5.845,true),Isotope(56,91.754,true),Isotope(57,2.119,true),Isotope(58,0.282,true)),"+2, +3","[Ar] 3d⁶ 4s²"),
        "Cu" to ElementScientificData("Cu",listOf(Isotope(63,69.15,true),Isotope(65,30.85,true)),"+1, +2","[Ar] 3d¹⁰ 4s¹"),
        "Zn" to ElementScientificData("Zn",listOf(Isotope(64,49.17,true),Isotope(66,27.73,true),Isotope(67,4.04,true),Isotope(68,18.45,true),Isotope(70,0.61,true)),"+2","[Ar] 3d¹⁰ 4s²"),
        "Br" to ElementScientificData("Br",listOf(Isotope(79,50.69,true),Isotope(81,49.31,true)),"−1, +1, +3, +5, +7","[Ar] 3d¹⁰ 4s² 4p⁵"),
        "Ag" to ElementScientificData("Ag",listOf(Isotope(107,51.839,true),Isotope(109,48.161,true)),"+1","[Kr] 4d¹⁰ 5s¹"),
        "I" to ElementScientificData("I",listOf(Isotope(127,100.0,true)),"−1, +1, +3, +5, +7","[Kr] 4d¹⁰ 5s² 5p⁵"),
        "Au" to ElementScientificData("Au",listOf(Isotope(197,100.0,true)),"+1, +3","[Xe] 4f¹⁴ 5d¹⁰ 6s¹"),
        "Pb" to ElementScientificData("Pb",listOf(Isotope(204,1.4,true),Isotope(206,24.1,true),Isotope(207,22.1,true),Isotope(208,52.4,true)),"+2, +4","[Xe] 4f¹⁴ 5d¹⁰ 6s² 6p²"),
        "U" to ElementScientificData("U",listOf(Isotope(234,0.0055,false),Isotope(235,0.72,false),Isotope(238,99.2745,false)),"+3, +4, +5, +6","[Rn] 5f³ 6d¹ 7s²","Все природные изотопы радиоактивны.")
    )

    fun isotopeFor(symbol:String,massNumber:Int,atomicNumber:Int):Isotope? {
        if(massNumber<atomicNumber) return null
        val known=selected[symbol]?.commonIsotopes?.firstOrNull { it.massNumber==massNumber }
        return known ?: Isotope(massNumber,null,false,"Нуклид не найден в кратком встроенном наборе; существование и стабильность не подтверждены.")
    }

    fun neutronCount(atomicNumber:Int,massNumber:Int):Int? = if(massNumber>=atomicNumber) massNumber-atomicNumber else null
}