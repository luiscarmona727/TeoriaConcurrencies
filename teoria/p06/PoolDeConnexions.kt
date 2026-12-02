package teoria.p06

import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.joinAll
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.Semaphore
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.sync.withPermit
import kotlin.random.Random

const val maxConcurrentConnections = 3
data class Deute(val idClient:Int,val import: Int)
sealed class Resultat{ //Es un enum que asegura que es una opcion de dentro. Depende de cuantas tenga
    data class Exit(val deute: Deute): Resultat()
    data class Error(val idError: Int, val motiu: String): Resultat()
}

private class ProcessadorDeConnexions {
    private val semafor = Semaphore(maxConcurrentConnections)
    private val mutex = Mutex()
    private val resultats = mutableListOf<Deute>()

    suspend fun processaLotDeClients(ids:List<Int>):List<Deute> {
        mutex.withLock { resultats.clear() }
        coroutineScope{
            ids.map{
                launch{
                    processaClient(it)
                }
            }.joinAll()
        }
        return mutex.withLock { resultats.toList() }
    }
    suspend fun processaClient(id:Int){
        var import =
            semafor.withPermit {
                ConsultaDeute(id)
            }
        if(import is Resultat.Exit){
            mutex.withLock {
                resultats.add(import.deute)
            }
        }
    }
}

private fun ConsultaDeute(id:Int):Resultat{
    if(Random.nextBoolean()){
        return Resultat.Exit(
            Deute(id,Random.nextInt(0,1000))
        )
    }
     else{
         return Resultat.Error(404,"ha sortit false")
    }
}

fun main() = runBlocking {
    val processador = ProcessadorDeConnexions()
    val deutes =
        processador.processaLotDeClients((1..10).toList())
    println("Deutes obtinguts (${deutes.size}): $deutes")
}
