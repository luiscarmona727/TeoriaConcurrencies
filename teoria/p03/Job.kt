package p03

import cuina.Etiqueta
import cuina.Registre.log

import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

fun main(): Unit = runBlocking {
    log("Inici", Etiqueta.RESUM)

    val job1: Job = launch{
        log("Filla 1: començo (trigaré 1000 ms)", Etiqueta.RESUM)
        delay(1000)
        log("Filla 1: acabo", Etiqueta.RESUM)
    }

    val job2: Job = launch(start= CoroutineStart.LAZY) {
        log("Filla 2: començo (trigaré 1000 ms)", Etiqueta.RESUM)
        delay(1000)
        log("Filla 2: acabo", Etiqueta.RESUM)
    }

    job2.start() //Inicia la corrutina quan tu li dius. De manera explicita
    //job1.cancel() Nomes si la corrutina té la funció de cancelar, si no no fa re
    //job1.is ha acabat?

    log("Espero primer al job 2",Etiqueta.ESPERA)
    job2.join() //Espera a que acabi la corrutina
    log("El job 2 ha acabat, i espero al job1",Etiqueta.ESPERA)
    job1.join()
    log("Ja han acabat tots", Etiqueta.RESUM)
}