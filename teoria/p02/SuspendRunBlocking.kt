package p02

import cuina.Etiqueta
import cuina.Registre.log
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking
import kotlin.time.Duration.Companion.milliseconds

private suspend fun descarregaFitxer (url: String):String{
    log ("Inici descàrrega de $url", Etiqueta.RESUM)
    delay(1000.milliseconds)
    log("Final de la descàrrega de $url", Etiqueta.RESUM)
    return "Contingut de $url"
}

private suspend fun descarregaDosFitxers():List<String>{
    val primer = descarregaFitxer("google.com")
    val segon = descarregaFitxer("kotlinlang.com")
    return listOf(primer, segon)
}

fun main(){
    log("Inici del programa", Etiqueta.RESUM)
    runBlocking {
        log("Dins del runBlocking", Etiqueta.RESUM)
        descarregaDosFitxers()
    }
    log("He sortit de runBlocking", Etiqueta.RESUM)
}