fun main() {
    val M = readln().toInt()

    val lines = mutableMapOf<Int, Int>()

    while (true) {
        var (l, r) = readln().split(" ").map { it.toInt() }

        if (l == 0 && r == 0) break

        if (l < 0) {
            if (r <= 0) continue
            l = 0
        }

        if (r > M) {
            if (l >= M) continue
            r = M
        }
        lines[l] = maxOf(lines.getOrDefault(l, 0), r)
    }
    if (lines[0] == null) {
        println(0)
        return
    }
    val sorted = lines.toSortedMap()

    var prevR = 0
    var answer = 0

    for ((l, r) in sorted) {
        if (l > prevR) {
            println(0)
            return
        }
        if (r <= prevR) continue

        var tag = false
        for (i in l..prevR) {
            val nextR = sorted[i] ?: continue
            if (nextR <= prevR) continue
            tag = true
            prevR = maxOf(prevR, nextR)
        }
        if (tag) answer++

        if (prevR >= M) break
    }

    if (prevR < M) {
        println(0)
        return
    }
    println(answer)
}