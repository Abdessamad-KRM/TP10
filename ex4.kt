package Tp10

fun additionner(a: Int, b: Int, callback: (Int) -> Unit) {
    val resultat = a + b
    callback(resultat)
}

fun main() {
    additionner(5, 3) { resultat ->
        println("Le résultat est: $resultat")
    }
}