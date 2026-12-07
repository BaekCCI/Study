fun main() {
    val n = readln().toInt()

    //r,g,b
    val costs = Array(n) { readln().split(" ").map { it.toInt() } }

    var min = Int.MAX_VALUE

    for (finishColor in 0 until 3) {
        val dp = Array(n) { IntArray(3) { Int.MAX_VALUE } }
        dp[0][(finishColor + 1) % 3] = costs[0][(finishColor + 1) % 3]
        dp[0][(finishColor + 2) % 3] = costs[0][(finishColor + 2) % 3]

        for (j in 1 until n - 1) {
            for (c in 0 until 3) {
                dp[j][c] = minOf(dp[j - 1][(c + 1) % 3], dp[j - 1][(c + 2) % 3]) + costs[j][c]
            }
        }
        min = minOf(
            dp[n - 2][(finishColor + 1) % 3] + costs[n - 1][finishColor],
            dp[n - 2][(finishColor + 2) % 3] + costs[n - 1][finishColor],
            min
        )
    }

    println(min)

}
