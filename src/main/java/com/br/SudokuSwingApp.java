/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.br;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.*;
import java.util.List;
/**
 *
 * @author mcner
 */

public class SudokuSwingApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SudokuFrame(30)); // 30 pistas: ajuste dificuldade
    }
}

class SudokuFrame extends JFrame {
    private final JTextField[][] cells = new JTextField[9][9];
    private SudokuBoard original;
    private SudokuBoard current;
    private final SudokuSolver solver = new SudokuSolver();
    private final SudokuGenerator generator = new SudokuGenerator();

    public SudokuFrame(int clues) {
        setTitle("Sudoku Swing");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));
        JPanel grid = new JPanel(new GridLayout(9, 9));
        grid.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        Font cellFont = new Font(Font.SANS_SERIF, Font.BOLD, 20);
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                JTextField tf = new JTextField();
                tf.setHorizontalAlignment(JTextField.CENTER);
                tf.setFont(cellFont);
                tf.setBorder(new CellBorder(r, c));
                tf.setDocument(new JTextFieldLimit(1)); // um dígito
                cells[r][c] = tf;
                grid.add(tf);
            }
        }

        add(grid, BorderLayout.CENTER);

        JPanel controls = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton btnNew = new JButton("Novo Puzzle");
        JButton btnSolve = new JButton("Resolver");
        JButton btnValidate = new JButton("Validar");
        JButton btnReset = new JButton("Resetar");

        controls.add(btnNew);
        controls.add(btnSolve);
        controls.add(btnValidate);
        controls.add(btnReset);
        add(controls, BorderLayout.SOUTH);

        btnNew.addActionListener(e -> loadNew(clues));
        btnSolve.addActionListener(this::doSolve);
        btnValidate.addActionListener(this::doValidate);
        btnReset.addActionListener(e -> resetToOriginal());

        loadNew(clues);
        pack();
        setResizable(false);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void loadNew(int clues) {
        original = generator.generatePuzzle(clues);
        current = new SudokuBoard(original.getCopy());
        refreshGrid();
    }

    private void refreshGrid() {
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                int val = current.get(r, c);
                JTextField tf = cells[r][c];
                if (original.get(r, c) != 0) {
                    tf.setText(String.valueOf(val));
                    tf.setEditable(false);
                    tf.setBackground(new Color(220, 220, 220));
                } else {
                    tf.setText(val == 0 ? "" : String.valueOf(val));
                    tf.setEditable(true);
                    tf.setBackground(Color.WHITE);
                }
            }
        }
    }

    private void syncFromUI() {
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                String text = cells[r][c].getText().trim();
                if (text.isEmpty()) {
                    current.set(r, c, 0);
                } else {
                    try {
                        int v = Integer.parseInt(text);
                        if (v >= 1 && v <= 9) current.set(r, c, v);
                        else current.set(r, c, 0);
                    } catch (NumberFormatException ex) {
                        current.set(r, c, 0);
                    }
                }
            }
        }
    }

    private void doSolve(ActionEvent e) {
        syncFromUI();
        SudokuBoard copy = new SudokuBoard(current.getCopy());
        if (solver.solve(copy)) {
            // preenche toda a solução, mantendo originais bloqueadas
            current = copy;
            refreshGrid();
            JOptionPane.showMessageDialog(this, "Solução exibida.");
        } else {
            JOptionPane.showMessageDialog(this, "Não foi possível resolver o tabuleiro atual.", "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void doValidate(ActionEvent e) {
        syncFromUI();
        List<String> errors = new ArrayList<>();
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                int val = current.get(r, c);
                if (val != 0) {
                    // Temporariamente zera para testar validade
                    current.set(r, c, 0);
                    if (!original.isSafe(r, c, val) && original.get(r, c) == 0) {
                        // Checa se repete na linha/coluna/bloco
                        if (!current.isSafe(r, c, val)) {
                            errors.add(String.format("Conflito em (%d,%d) com valor %d", r+1, c+1, val));
                        }
                    }
                    current.set(r, c, val);
                }
            }
        }
        if (errors.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Tudo válido até agora.");
        } else {
            JOptionPane.showMessageDialog(this, String.join("\n", errors), "Erros", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void resetToOriginal() {
        current = new SudokuBoard(original.getCopy());
        refreshGrid();
    }

    // Limita a 1 caractere
    static class JTextFieldLimit extends javax.swing.text.PlainDocument {
        private final int limit;
        public JTextFieldLimit(int limit) { this.limit = limit; }

        @Override
        public void insertString(int offs, String str, javax.swing.text.AttributeSet a) throws javax.swing.text.BadLocationException {
            if (str == null) return;
            if ((getLength() + str.length()) <= limit && str.matches("[1-9]")) {
                super.insertString(offs, str, a);
            }
        }
    }

    // Desenha bordas mais grossas entre blocos 3x3
    static class CellBorder extends LineBorder {
        private final int row, col;
        public CellBorder(int row, int col) {
            super(Color.BLACK, 1);
            this.row = row;
            this.col = col;
        }

        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setColor(getLineColor());
            int thickness = 1;

            // bordas internas
            if (col % 3 == 0) {
                g2.setStroke(new BasicStroke(2));
                g2.drawLine(x, y, x, y + height);
            } else {
                g2.setStroke(new BasicStroke(1));
                g2.drawLine(x, y, x, y + height);
            }
            if (row % 3 == 0) {
                g2.setStroke(new BasicStroke(2));
                g2.drawLine(x, y, x + width, y);
            } else {
                g2.setStroke(new BasicStroke(1));
                g2.drawLine(x, y, x + width, y);
            }

            // direita e inferior para completar grade
            if ((col + 1) % 3 == 0) {
                g2.setStroke(new BasicStroke(2));
                g2.drawLine(x + width - 1, y, x + width - 1, y + height);
            } else {
                g2.setStroke(new BasicStroke(1));
                g2.drawLine(x + width - 1, y, x + width - 1, y + height);
            }
            if ((row + 1) % 3 == 0) {
                g2.setStroke(new BasicStroke(2));
                g2.drawLine(x, y + height - 1, x + width, y + height - 1);
            } else {
                g2.setStroke(new BasicStroke(1));
                g2.drawLine(x, y + height - 1, x + width, y + height - 1);
            }
        }
    }
}
