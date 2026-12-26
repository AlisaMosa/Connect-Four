package org.example

class Board {
    lateinit var boards: Array<Array<String>>
    private var row: Int = 0
    private var col: Int = 0
    fun trueFalseSize() {
        while (true) {
            println(
                "Set the board dimensions (Rows x Columns)\n" +
                        "Press Enter for default (6 x 7)"
            )
            val size = readln().replace("\\s".toRegex(), "")

            if (size.isEmpty()) {
                row = 6
                col = 7
                break
            }
            val regex = Regex("(\\d+)\\s*[xX]\\s*(\\d+)")
            val matchResult = regex.matchEntire(size)

            if (matchResult != null) {
                val (rowStr, colStr) = matchResult.destructured
                val rowInt = rowStr.toInt()
                val colInt = colStr.toInt()
                if (rowInt !in 5..9) {
                    println("Board rows should be from 5 to 9")
                    continue
                }
                if (colInt !in 5..9) {
                    println("Board columns should be from 5 to 9")
                    continue
                }
                row = rowInt
                col = colInt
                break
            } else {
                println("Invalid input")
            }
        }
        boards = Array(row) { Array(col) { " " } }
    }

    fun printBoard() {
        for (i in 1..col) print(" $i")
        println()
        for (r in 0 until row) {
            for (c in 0 until col) {
                print("║${boards[r][c]}")
            }
            print("║")
            println()
        }

        print("╚═")
        for (c in 1 until col) {
            print("╩═")
        }
        println("╝")
    }

    fun addElement(walk: Int, move: String): Pair<Int, Int> {
        var index = 0
        for (rowIndex in boards.size - 1 downTo 0) {
            if (boards[rowIndex][walk] == " ") {
                index = rowIndex
                break
            }
        }
        boards[index][walk] = move
        return Pair(index, walk)
    }

    fun reset() {
        boards.forEach { row ->
            row.fill(" ") // заполняет всю строку пустыми строками
        }
    }
}