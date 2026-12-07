val direction = arrayOf(intArrayOf(0, 1), intArrayOf(0, -1), intArrayOf(1, 0), intArrayOf(-1, 0))

fun main() {
    val (n, m, p) = readln().split(" ").map { it.toInt() }
    val playerMoves = readln().split(" ").map { it.toInt() }

    val board = Array(n) { CharArray(m) { ' ' } }

    val que = Array(p){ArrayDeque<IntArray>()}
    val visited = Array(n) { BooleanArray(m) { false } }
    val visitCount = IntArray(p) { 0 }

    repeat(n) { it ->
        val input = readln().toCharArray()
        board[it] = input

        for (i in input.indices) {
            val cur = input[i]
            if (cur != '#' && cur != '.') {
                val playerN = cur.digitToInt() - 1
                que[playerN].add(intArrayOf(it,i))
                visited[it][i] = true
                visitCount[playerN]++
            }
        }
    }

    fun canMove(r: Int, c: Int): Boolean {
        return if (
            r !in 0 until n
            || c !in 0 until m
            || board[r][c] != '.'
            || visited[r][c]
        ) false else true
    }

    var moved = true
    while(moved){
        moved = false

        for(player in 0 until p){
            var count = 0
            val playerQue = que[player]

            while(count < playerMoves[player] && playerQue.isNotEmpty()){
                val size = playerQue.size
                repeat(size){
                    val (r,c) = playerQue.removeFirst()

                    for(dir in direction){
                        val nr = r + dir[0]
                        val nc = c + dir[1]
                        if(!canMove(nr,nc)) continue

                        playerQue.add(intArrayOf(nr,nc))
                        visited[nr][nc] = true
                        visitCount[player]++
                        moved = true
                    }
                }
                count++
            }
        }
    }

    println(visitCount.joinToString(" "))
}
