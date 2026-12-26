package org.example

class Game(
    private val player1: Player,
    private val player2: Player,
    private val board: Board
) {
    private fun multiOrSingleGame(): Int {
        while (true) {
            println(
                "Do you want to play single or multiple games?\n" +
                        "For a single game, input 1 or press Enter\n" +
                        "Input a number of games:"
            )
            val input = readln()
            if (input.isEmpty()) return 1
            val number = input.toIntOrNull()
            if (number != null && number > 0) return number
            println("Invalid input")
        }
    }

    fun start() {
        board.trueFalseSize()
        val totalGames = multiOrSingleGame()
        println("${player1.name} VS ${player2.name}\n${board.boards.size} X ${board.boards[0].size} board")
        if (totalGames == 1) println("Single game") else println("Total $totalGames games")

        var starterPlayer = player1
        for (gameNumber in 1..totalGames) {
            if (totalGames > 1) println("Game #$gameNumber")
            board.printBoard()
            var currentPlayer = starterPlayer

            while (true) {
                println("${currentPlayer.name}'s turn:")
                val input = readln()
                if (input == "end") {
                    println("Game over!")
                    return
                }

                val column = correctMove(input)
                if (column == -1) continue

                val symbol = if (currentPlayer == player1) "o" else "*"
                board.addElement(column - 1, symbol)
                board.printBoard()

                if (handleRoundEnd(currentPlayer, symbol, totalGames)) {
                    board.reset()
                    break
                }

                currentPlayer = if (currentPlayer == player1) player2 else player1
            }

            starterPlayer = if (starterPlayer == player1) player2 else player1
        }
        println("Game over!")
    }

    private fun handleRoundEnd(currentPlayer: Player, symbol: String, totalGames: Int): Boolean {
        when {
            checkWin(symbol) -> {
                println("Player ${currentPlayer.name} won")
                if (totalGames > 1) {
                    currentPlayer.check += 2
                    printScore()
                }
                return true
            }

            checkDraw() -> {
                println("It is a draw")
                if (totalGames > 1) {
                    player1.check += 1
                    player2.check += 1
                    printScore()
                }
                return true
            }

            else -> return false
        }
    }

    private fun printScore() {
        println("Score\n${player1.name}: ${player1.check} ${player2.name}: ${player2.check}")
    }

    private fun correctMove(walk: String): Int {
        val colNumber = walk.toIntOrNull()
        val maxCols = board.boards[0].size
        return when {
            colNumber == null -> {
                println("Incorrect column number")
                -1
            }
            colNumber !in 1..maxCols -> {
                println("The column number is out of range (1 - $maxCols)")
                -1
            }
            board.boards[0][colNumber - 1] != " " -> {
                println("Column $colNumber is full")
                -1
            }
            else -> colNumber
        }
    }

    private fun checkWin(symbol: String): Boolean {
        val rows = board.boards.size
        val cols = board.boards[0].size
        for (r in 0 until rows) {
            for (c in 0 until cols) {
                if (board.boards[r][c] != symbol) continue
                if (c + 3 < cols && (1..3).all { board.boards[r][c + it] == symbol }) return true
                if (r + 3 < rows && (1..3).all { board.boards[r + it][c] == symbol }) return true
                if (r + 3 < rows && c + 3 < cols && (1..3).all { board.boards[r + it][c + it] == symbol }) return true
                if (r + 3 < rows && c - 3 >= 0 && (1..3).all { board.boards[r + it][c - it] == symbol }) return true
            }
        }
        return false
    }

    private fun checkDraw(): Boolean {
        return board.boards.all { row -> row.none { it == " " } }
    }
}
