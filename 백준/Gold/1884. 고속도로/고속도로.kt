import java.io.BufferedReader
import java.io.InputStreamReader
import java.util.PriorityQueue

fun main() {
    val br = BufferedReader(InputStreamReader(System.`in`))

    val K = br.readLine().trim().toInt()
    val N = br.readLine().trim().toInt()
    val R = br.readLine().trim().toInt()

    val graph = HashMap<Int, MutableList<IntArray>>()
    repeat(R) {
        val (a, b, l, t) = br.readLine().trim().split(" ").map { it.toInt() }
        graph.getOrPut(a) { mutableListOf() }.add(intArrayOf(b, l, t))
    }

    // [city, distance, used_cost]
    val pq = PriorityQueue<IntArray> { a, b -> a[1] - b[1] }
    pq.add(intArrayOf(1, 0, 0))

    val INF = Int.MAX_VALUE
    val dist = Array(N + 1) { IntArray(K + 1) { INF } }

    dist[1][0] = 0

    while (pq.isNotEmpty()) {
        val (city, distance, usedCost) = pq.poll()

        if (distance > dist[city][usedCost]) continue

        if (city == N) {
            println(distance)
            return
        }

        for (next in graph[city] ?: emptyList<IntArray>()) {
            val (adjacentCity, length, toll) = next
            val accumulatedDistance = distance + length

            if (usedCost + toll <= K) {
                if (accumulatedDistance < dist[adjacentCity][usedCost + toll]) {
                    dist[adjacentCity][usedCost + toll] = accumulatedDistance
                    pq.add(intArrayOf(adjacentCity, accumulatedDistance, usedCost + toll))
                }
            }
        }
    }

    println(-1)
}