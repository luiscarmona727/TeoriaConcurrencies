package p05

import cuina.Etiqueta
import cuina.Registre.log

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.joinAll
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import java.util.concurrent.atomic.AtomicInteger

@Volatile
var comptador = AtomicInteger(0)
var comptadorInsegur = 0

fun main():Unit = runBlocking{    (1..5).forEach {
        comptador.set(0)
        val corrutines = (1..10000).map {
            launch (Dispatchers.Default){
                for(i in 1..10000){
                    comptador.incrementAndGet()
                    comptadorInsegur++
                }
            }
        }
        corrutines.joinAll()
        log("El valor final de comptador es $comptador", Etiqueta.RESUM)
        log("El valor fnal del comptador insegur es $comptadorInsegur", Etiqueta.RESUM)
    }
}