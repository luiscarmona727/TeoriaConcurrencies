package p04

import cuina.Etiqueta
import cuina.Registre.log
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.runBlocking

private suspend fun feinaDeCpu(nom: String):Long{
    log ("Començo feina de CPU: $nom", Etiqueta.RESUM)
    var suma = 0L
    for(i in 1..1500_000_000){
        suma+=i%7
    }
    log("Finalitzo feina de CPU: $nom, resultado: $suma", Etiqueta.RESUM)

    return suma
}

fun main(): Unit = runBlocking {
    log("Inici", Etiqueta.RESUM)

    val resultat1 = async{feinaDeCpu("Filla 1")}
    val resultat2 = async{feinaDeCpu("Filla 2")}
    val total = resultat1.await()+resultat2.await()

    log("Ja han acabat i el total és $total", Etiqueta.RESUM)

    val resultat3 = async(Dispatchers.Default){feinaDeCpu("Filla 3")}
    val resultat4 = async(Dispatchers.Default){feinaDeCpu("Filla 4")}
    val total2 = resultat3.await()+resultat4.await()

    log("Ja han acabat i el total és $total2", Etiqueta.RESUM)

}