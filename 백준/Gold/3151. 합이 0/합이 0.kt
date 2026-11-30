fun main() {
    val n = readln().toInt()
    val skills = readln().split(" ").map { it.toInt() }.sorted()

    var answer = 0L

    if (n < 3) {
        println(0)
        return
    }

    for (mid in 1 until n) {
        var s = 0
        var e = n - 1

        while (s < mid && e > mid) {
            val sum = skills[s] + skills[e] + skills[mid]

            if (sum == 0) {
                val sSkill = skills[s]
                var sCount = 0
                while (s < mid && sSkill == skills[s]) {
                    sCount++
                    s++
                }
                val eSkill = skills[e]
                var eCount = 0
                while (e > mid && eSkill == skills[e]) {
                    eCount++
                    e--
                }
                answer += sCount * eCount
            } else if (sum < 0) {
                s++
            } else {
                e--
            }
        }
    }

    println(answer)
}
