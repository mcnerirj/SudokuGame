/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.br;

import java.util.*;

/**
 *
 * @author mcner
 */
public class SudokuGenerator {
    private final SudokuSolver solver = new SudokuSolver();
    private final Random random = new Random();

    public SudokuBoard generatePuzzle(int cluesToKeep) {
        // 1. Começa com um tabuleiro vazio e gera uma solução completa
        SudokuBoard board = new SudokuBoard();
        fillDiagonalBlocks(board);
        solver.solve(board); // agora tem uma solução completa

        // 2. Remove células até sobrar 'cluesToKeep' pistas
        List<int[]> cells = new ArrayList<>();
        for (int r = 0; r < 9; r++)
            for (int c = 0; c < 9; c++)
                cells.add(new int[]{r, c});
        Collections.shuffle(cells, random);

        int removed = 81 - cluesToKeep;
        for (int i = 0; i < removed; i++) {
            int[] cell = cells.get(i);
            int r = cell[0], c = cell[1];
            int backup = board.get(r, c);
            board.set(r, c, 0);
            // (Opcional) Aqui você pode verificar unicidade reinvocando solver em cópia
            // para manter apenas puzzles com solução única. Para simplicidade, pulamos.
        }

        return board;
    }

    private void fillDiagonalBlocks(SudokuBoard board) {
        for (int k = 0; k < 9; k += 3) {
            fillBlock(board, k, k);
        }
    }

    private void fillBlock(SudokuBoard board, int row, int col) {
        List<Integer> nums = new ArrayList<>();
        for (int i = 1; i <= 9; i++) nums.add(i);
        Collections.shuffle(nums, random);
        int idx = 0;
        for (int r = row; r < row + 3; r++) {
            for (int c = col; c < col + 3; c++) {
                board.set(r, c, nums.get(idx++));
            }
        }
    }
}
