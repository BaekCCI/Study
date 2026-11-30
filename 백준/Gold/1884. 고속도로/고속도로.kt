import java.util.*

fun main() {
    val K = readln().toInt()
    val N = readln().toInt()
    val R = readln().toInt()

    val loads = Array(N) { mutableListOf<IntArray>() }

    repeat(R) {
        val (s, d, l, t) = readln().split(" ").map { it.toInt() }.toIntArray()
        loads[s - 1].add(intArrayOf(d - 1, l, t))
    }

    val pq = PriorityQueue(compareBy<IntArray> { it[1] }.thenBy { it[2] }) // node, distance, cost

    pq.add(intArrayOf(0, 0, 0))

    while (pq.isNotEmpty()) {
        val (curN, curDistance, curCost) = pq.poll()

        if(curN == N-1) {
            println(curDistance)
            return
        }

        for ((to, distance, cost) in loads[curN]) {
            val newCost = cost + curCost
            val newDistance = curDistance + distance

            if (newCost > K) continue

            pq.add(intArrayOf(to, newDistance, newCost))
        }
    }

    println(-1)
}
