package org.example

fun main() {
    turn()

}

fun turn() {
    println("Connect Four\nFirst player's name:")
    val player1 = Player(readln())
    println("Second player's name:")
    val player2 = Player(readln())
    val board = Board()
    val game = Game(player1, player2, board)
    game.start()
}





