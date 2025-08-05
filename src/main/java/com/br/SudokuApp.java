/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.br;

import java.util.Scanner;
/**
 *
 * @author mcner
 */
import java.util.Scanner;

public class SudokuApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SudokuGenerator generator = new SudokuGenerator();
        // Gera um puzzle com 30 pistas (ajuste para mais fácil/difícil)
        SudokuBoard puzzle = generator.generatePuzzle(30);
        SudokuSolver solver = new SudokuSolver();

        System.out.println("Bem-vindo ao Sudoku!");
        System.out.println("Comandos: set R C V | print | solve | reset | exit");
        System.out.println("R, C, V são inteiros de 1 a 9 (linha, coluna, valor).");
        System.out.println();

        SudokuBoard current = new SudokuBoard(puzzle.getCopy());

        while (true) {
            current.print();
            System.out.print("> ");
            String line = sc.nextLine().trim();
            if (line.isEmpty()) continue;
            String[] parts = line.split("\\s+");
            String cmd = parts[0].toLowerCase();

            switch (cmd) {
                case "set":
                    if (parts.length != 4) {
                        System.out.println("Uso: set R C V (ex: set 3 5 9)");
                        break;
                    }
                    try {
                        int r = Integer.parseInt(parts[1]) - 1;
                        int c = Integer.parseInt(parts[2]) - 1;
                        int v = Integer.parseInt(parts[3]);
                        if (r < 0 || r >= 9 || c < 0 || c >= 9 || v < 1 || v > 9) {
                            System.out.println("Valores devem estar entre 1 e 9.");
                            break;
                        }
                        if (!puzzle.isSafe(r, c, v) && current.get(r, c) != v) {
                            System.out.println("A jogada viola as regras do Sudoku.");
                        } else {
                            current.set(r, c, v);
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Entrada inválida. Use números inteiros.");
                    }
                    break;

                case "print":
                    // já é impresso no topo do loop; apenas continua
                    break;

                case "solve":
                    SudokuBoard copy = new SudokuBoard(current.getCopy());
                    if (solver.solve(copy)) {
                        System.out.println("Solução encontrada:");
                        copy.print();
                    } else {
                        System.out.println("Não foi possível resolver o tabuleiro atual.");
                    }
                    break;

                case "reset":
                    current = new SudokuBoard(puzzle.getCopy());
                    System.out.println("Tabuleiro resetado para o puzzle original.");
                    break;

                case "exit":
                    System.out.println("Saindo. Até mais!");
                    sc.close();
                    return;

                default:
                    System.out.println("Comando desconhecido. Use: set, print, solve, reset, exit.");
            }
        }
    }
}

