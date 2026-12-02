package p03

import cuina.Etiqueta
import cuina.Registre.log
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

fun main(): Unit = runBlocking {
    log("Inici", Etiqueta.RESUM)

    launch{
        log("Filla 1: començo (trigaré 1000 ms)", Etiqueta.RESUM)
        delay(1000)
        log("Filla 1: acabo", Etiqueta.RESUM)
    }

    launch {
        log("Filla 2: començo (trigaré 1000 ms)", Etiqueta.RESUM)
        delay(1000)
        log("Filla 2: acabo", Etiqueta.RESUM)
    }
}