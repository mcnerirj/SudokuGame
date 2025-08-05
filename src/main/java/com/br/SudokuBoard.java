/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.br;

/**
 *
 * @author mcner
 */
public class SudokuBoard {
    public static final int SIZE = 9;
    private final int[][] board;

    public SudokuBoard() {
        board = new int[SIZE][SIZE];
    }

    public SudokuBoard(int[][] initial) {
        board = new int[SIZE][SIZE];
        for (int i = 0; i < SIZE; i++)
            System.arraycopy(initial[i], 0, board[i], 0, SIZE);
    }

    public int get(int row, int col) {
        return board[row][col];
    }

    public void set(int row, int col, int val) {
        board[row][col] = val;
    }

    public boolean isSafe(int row, int col, int num) {
        // Linha
        for (int c = 0; c < SIZE; c++)
            if (board[row][c] == num) return false;
        // Coluna
        for (int r = 0; r < SIZE; r++)
            if (board[r][col] == num) return false;
        // Subgrade 3x3
        int startRow = (row / 3) * 3;
        int startCol = (col / 3) * 3;
        for (int r = startRow; r < startRow + 3; r++)
            for (int c = startCol; c < startCol + 3; c++)
                if (board[r][c] == num) return false;

        return true;
    }

    public void print() {
        for (int r = 0; r < SIZE; r++) {
            if (r % 3 == 0) System.out.println("+-------+-------+-------+");
            for (int c = 0; c < SIZE; c++) {
                if (c % 3 == 0) System.out.print("| ");
                System.out.print(board[r][c] == 0 ? ". " : board[r][c] + " ");
            }
            System.out.println("|");
        }
        System.out.println("+-------+-------+-------+");
    }

    public int[][] getCopy() {
        int[][] copy = new int[SIZE][SIZE];
        for (int i = 0; i < SIZE; i++)
            System.arraycopy(board[i], 0, copy[i], 0, SIZE);
        return copy;
    }
}
