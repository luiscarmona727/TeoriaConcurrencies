package p03

import cuina.Etiqueta
import cuina.Registre.log
import kotlinx.coroutines.delay
import kotlinx.coroutines.joinAll
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

fun main(): Unit = runBlocking {
    log("Inici", Etiqueta.RESUM)
    val jobs = (1..10000).map{
        launch {
            delay(1000)
            log("Job $it", Etiqueta.RESUM)
        }
    }
    jobs.joinAll()
    log("Han acabat tots els jobs", Etiqueta.RESUM)
}