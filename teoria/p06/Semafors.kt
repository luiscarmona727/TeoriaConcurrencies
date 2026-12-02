package teoria.p06

import cuina.Etiqueta
import cuina.Registre.log
import kotlinx.coroutines.delay
import kotlinx.coroutines.joinAll
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.sync.Semaphore
import kotlinx.coroutines.sync.withPermit
import kotlin.time.Duration.Companion.milliseconds

private val fogons = Semaphore(3) //fogons

suspend fun cuinaPlat(id: Int){
    log("El plat $id espera un fogó lliure",
        Etiqueta.ESPERA)
    fogons.withPermit {
        log("El plat $id s'està cuinant (hi ha ${fogons.availablePermits} fogons lliures)",
            Etiqueta.RESUM)
        delay(2000.milliseconds)
    }
    log("El plat $id està cuinat",
        Etiqueta.EMPLATAT)
}

fun main():Unit = runBlocking {
    log("Inici", Etiqueta.RESUM)
    (1..10).map {
        launch {
            cuinaPlat(it)
        }
    }.joinAll()
    log("Final", Etiqueta.COMANDA)
}