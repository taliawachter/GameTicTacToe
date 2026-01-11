package com.example.gametictactoe

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var statusTv: TextView
    private lateinit var resetBtn: Button
    private lateinit var buttons: Array<Array<Button>>

    private var board = Array(3) { CharArray(3) { ' ' } }
    private var currentPlayer = 'X'
    private var moves = 0
    private var gameOver = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        statusTv = findViewById(R.id.text_view_status)
        resetBtn = findViewById(R.id.btnReset)

        buttons = arrayOf(
            arrayOf(findViewById(R.id.bt00), findViewById(R.id.bt01), findViewById(R.id.bt02)),
            arrayOf(findViewById(R.id.bt10), findViewById(R.id.bt11), findViewById(R.id.bt12)),
            arrayOf(findViewById(R.id.bt20), findViewById(R.id.bt21), findViewById(R.id.bt22)),
        )

        for (r in 0..2) {
            for (c in 0..2) {
                buttons[r][c].setOnClickListener { onCellClick(r, c) }
            }
        }

        resetBtn.setOnClickListener { resetGame() }
        updateStatus()
    }

    private fun onCellClick(r: Int, c: Int) {
        if (gameOver) return
        if (board[r][c] != ' ') return

        board[r][c] = currentPlayer
        buttons[r][c].text = currentPlayer.toString()
        buttons[r][c].isEnabled = false
        moves++

        val winner = checkWinner()
        if (winner != null) {
            statusTv.text = "Player $winner wins"
            gameOver = true
            disableBoard()
            return
        }

        if (moves == 9) {
            statusTv.text = "I'ts a Draw"
            gameOver = true
            return
        }

        currentPlayer = if (currentPlayer == 'X') 'O' else 'X'
        updateStatus()
    }

    private fun updateStatus() {
        statusTv.text = "Player $currentPlayer turn"
    }

    private fun disableBoard() {
        for (r in 0..2) for (c in 0..2) buttons[r][c].isEnabled = false
    }

    private fun resetGame() {
        board = Array(3) { CharArray(3) { ' ' } }
        currentPlayer = 'X'
        moves = 0
        gameOver = false

        for (r in 0..2) {
            for (c in 0..2) {
                buttons[r][c].text = ""
                buttons[r][c].isEnabled = true
            }
        }
        updateStatus()
    }

    private fun checkWinner(): Char? {
        for (r in 0..2) {
            if (board[r][0] != ' ' && board[r][0] == board[r][1] && board[r][1] == board[r][2]) return board[r][0]
        }
        for (c in 0..2) {
            if (board[0][c] != ' ' && board[0][c] == board[1][c] && board[1][c] == board[2][c]) return board[0][c]
        }
        if (board[0][0] != ' ' && board[0][0] == board[1][1] && board[1][1] == board[2][2]) return board[0][0]
        if (board[0][2] != ' ' && board[0][2] == board[1][1] && board[1][1] == board[2][0]) return board[0][2]
        return null
    }
}
