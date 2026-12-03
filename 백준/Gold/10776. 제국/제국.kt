import java.util.*

fun main() {

    val (thickness,n,m) = readln().split(" ").map{it.toInt()}

    // to, time, height
    val sealoads: Array<MutableList<IntArray>> = Array(n){mutableListOf()}

    repeat(m){
        val (a,b,t,h) = readln().split(" ").map{it.toInt()}

        sealoads[a-1].add(intArrayOf(b-1,t,h))
        sealoads[b-1].add(intArrayOf(a-1,t,h))
    }

    val (start, end) = readln().split(" ").map{it.toInt()-1}

    val arr = IntArray(n){Int.MAX_VALUE}
    // node, time, height
    val pq = PriorityQueue(compareBy<IntArray>{it[1]}.thenBy{it[2]})

    pq.add(intArrayOf(start, 0,0))

    while(pq.isNotEmpty()){
        val (curN, curTime, curHeight) = pq.poll()

        if(curHeight >= arr[curN]) continue
        arr[curN] = curHeight

        if(curN == end){
            println(curTime)
            return
        }

        for((nextN, time, height) in sealoads[curN]){
            val nextTime = time + curTime
            val nextHeight = height + curHeight

            if(nextHeight >= arr[nextN] || nextHeight >= thickness) continue

            pq.add(intArrayOf(nextN, nextTime, nextHeight))
        }
    }

    println(-1)
}
