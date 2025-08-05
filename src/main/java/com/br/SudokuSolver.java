/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.br;

/**
 *
 * @author mcner
 */
public class SudokuSolver {

    public boolean solve(SudokuBoard board) {
        for (int row = 0; row < SudokuBoard.SIZE; row++) {
            for (int col = 0; col < SudokuBoard.SIZE; col++) {
                if (board.get(row, col) == 0) {
                    for (int num = 1; num <= 9; num++) {
                        if (board.isSafe(row, col, num)) {
                            board.set(row, col, num);
                            if (solve(board)) return true;
                            board.set(row, col, 0); // backtrack
                        }
                    }
                    return false; // sem número válido aqui
                }
            }
        }
        return true; // preenchido
    }
}
