package p04

import cuina.Etiqueta
import cuina.Registre.log
import kotlinx.coroutines.Deferred
import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking

private suspend fun calculaPreu(): Int{
    for (i in 1..5){
        log("Caculant preu... ${i*20}%", Etiqueta.RESUM)
        delay(200)
    }

    return 10;
}

private suspend fun calculaStock(): Int{
    for (i in 1..5){
        log("Caculant stock... ${i*20}%", Etiqueta.RESUM)
        delay(200)
    }

    return 20;
}

fun main(): Unit = runBlocking {
    log("Inici", Etiqueta.RESUM)

    val preu: Deferred<Int> = async { calculaPreu() }
    val stock: Deferred<Int> = async { calculaStock() }

    log("Càlculs llençats", Etiqueta.RESUM)

//    val preuFinal=preu.await()
//    val stockFinal=stock.await()
//    val resultat = preuFinal * stockFinal

    val resultat = preu.await() * stock.await()

    log("Total: $resultat", Etiqueta.RESUM)

}