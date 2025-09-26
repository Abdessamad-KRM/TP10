package Tp10

class MaClasse {
    lateinit var name: String
    val description: String by lazy { "Nom: $name" }
}

fun main() {
    val objet = MaClasse()

    try {
        println(objet.description)
    } catch (e: Exception) {
        println("Erreur: name pas initialisé")
    }

    objet.name = "Jean"
    println(objet.description)
}