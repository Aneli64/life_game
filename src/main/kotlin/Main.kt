import java.util.concurrent.TimeUnit

class GameOfLife(val rows: Int, val cols: Int) {
    var board = Array(rows) { BooleanArray(cols) }

    // Inicializa el tablero con células vivas de manera aleatoria
    fun initializeRandomBoard() {
        for (i in 0 until rows) {
            for (j in 0 until cols) {
                board[i][j] = Math.random() < 0.5
            }
        }
    }

    // Calcula la siguiente generación del Juego de la Vida
    fun nextGeneration() {
        val newBoard = Array(rows) { BooleanArray(cols) }

        for (i in 0 until rows) {
            for (j in 0 until cols) {
                val aliveNeighbors = countAliveNeighbors(i, j)
                if (board[i][j]) {
                    // Célula viva con menos de 2 o más de 3 vecinos vivos muere (soledad o superpoblación)
                    newBoard[i][j] = aliveNeighbors == 2 || aliveNeighbors == 3
                } else {
                    // Célula muerta con exactamente 3 vecinos vivos se convierte en viva (reproducción)
                    newBoard[i][j] = aliveNeighbors == 3
                }
            }
        }

        // Actualiza el tablero con la nueva generación
        board = newBoard
    }

    // Cuenta el número de vecinos vivos alrededor de una célula
    private fun countAliveNeighbors(row: Int, col: Int): Int {
        var count = 0
        for (i in -1..1) {
            for (j in -1..1) {
                val newRow = (row + i + rows) % rows
                val newCol = (col + j + cols) % cols
                count += if (board[newRow][newCol]) 1 else 0
            }
        }
        // Restar la célula central ya que fue contada dos veces
        count -= if (board[row][col]) 1 else 0
        return count
    }

    // Imprime el tablero en la consola
    fun printBoard() {
        for (i in 0 until rows) {
            for (j in 0 until cols) {
                print(if (board[i][j]) "■ " else "□ ")
            }
            println()
        }
    }
}

fun main() {
    val game = GameOfLife(rows = 10, cols = 10)

    // Inicializa el tablero de manera aleatoria
    game.initializeRandomBoard()

    // Ejecuta el juego durante algunas generaciones
    repeat(10) {
        println("Generación: $it")
        game.printBoard()
        game.nextGeneration()
        TimeUnit.SECONDS.sleep(1) // Pausa de 1 segundo entre generaciones
    }
}
