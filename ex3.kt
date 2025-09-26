package Tp10

class LettreRunnable : Runnable {
    override fun run() {
        for (lettre in 'A'..'Z') {
            println(lettre)
            Thread.sleep(500)
        }
    }
}

fun main() {
    val runnable = LettreRunnable()
    val thread = Thread(runnable)
    thread.start()
}