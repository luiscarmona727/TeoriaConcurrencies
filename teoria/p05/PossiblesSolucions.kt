package teoria.p05

import cuina.Etiqueta
import cuina.Registre.log
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.joinAll
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import java.util.concurrent.atomic.AtomicInteger


private const val NUMERO_DE_CORRUTINES=100
private const val NUMERO_DE_ITERACIONS=10000
fun main():Unit= runBlocking {
    suspend fun executaCorrutines(
        nom: String,
        funcio: suspend () -> Unit,
        resultat: () -> Any) {
        val corrutines = (1..NUMERO_DE_CORRUTINES).map {
            launch (Dispatchers.Default) {
                for(i in 1..NUMERO_DE_ITERACIONS) {
                    funcio()
                }
            }
        }
        corrutines.joinAll()
        log(nom + " ha acabat amb el resultat: ${resultat()}", Etiqueta.RESUM)
    }

    val atomic = AtomicInteger(0)
    executaCorrutines(
        "AtomicInteger",
        {atomic.incrementAndGet()},
        {atomic.get()})
    var sincronitzat=0
    executaCorrutines(
        "Sincronized",
        {
            synchronized(this)
            {
                sincronitzat++
            }
        },
        {sincronitzat})
    var ambMutex=0 //Esta es la mejor segun profe
    val mutex =Mutex()
    executaCorrutines("Mutex",
        {
            mutex.withLock{
                ambMutex++
            }
        },
        {ambMutex})
    var confinat=0
    var filUnic = Dispatchers.Default.limitedParallelism(1)
    executaCorrutines("Confinament",
        {
            withContext(filUnic){
                confinat++
            }
        },
        {confinat}
        )
}