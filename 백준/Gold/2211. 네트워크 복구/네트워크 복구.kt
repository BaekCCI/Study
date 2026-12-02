import java.util.*

fun main(){
    val (n, m) = readln().split(" ").map{it.toInt()}


    val linkedLines = Array(n){mutableListOf<Pair<Int,Int>>()} //node, weight

    repeat(m){
        val (a,b,c) = readln().split(" ").map{it.toInt()}

        linkedLines[a-1].add( b-1 to c )
        linkedLines[b-1].add( a-1 to c )
    }


    val parents = IntArray(n){0}

    val arr : IntArray = IntArray(n){Int.MAX_VALUE} //weight
    val pq = ArrayDeque<Pair<Int,Int>>() //node, weight

    arr[0] = 0
    pq.add(0 to 0)

    while(pq.isNotEmpty()){
        val (curN, curW) = pq.poll()

        if(arr[curN] < curW) continue

        for((nextN, nextW) in linkedLines[curN]){
            val newWeight = curW+nextW

            if(arr[nextN] <= newWeight) continue

            pq.add(nextN to newWeight)
            arr[nextN] = newWeight
            parents[nextN] = curN
        }
    }


    println(n-1)
    for(i in 1 until n){
        println("${i + 1} ${parents[i]+1}")
    }
}