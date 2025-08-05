# Sudoku Java - Santader 2025

Uma aplicação de Sudoku feita em Java com interface gráfica (Swing) e modo console, com funcionalidades como geração de tabuleiro, resolução automática, validações de jogadas e reinício do jogo.

## 🎯 Funcionalidades

- ✅ Geração automática de tabuleiros válidos
- 🎮 Interface gráfica com Swing
- 👨‍💻 Versão console para interação direta por texto
- 🧠 Resolução automática via backtracking
- 🔄 Reiniciar tabuleiro para o estado inicial
- 🛑 Prevenção de alterações nas casas fixas
- ✅ Validação de jogadas conforme as regras do Sudoku

## 💻 Requisitos

- Java JDK 8 ou superior
- IDE como IntelliJ, Eclipse, VS Code com suporte Java (opcional)

## 📁 Estrutura do Projeto

```
src/
├── SudokuApp.java          # Versão console
├── SudokuAppSwing.java     # Versão Swing (gráfica)
├── SudokuBoard.java        # Representação e operações do tabuleiro
├── SudokuSolver.java       # Algoritmo de resolução (backtracking)
└── SudokuGenerator.java    # Geração de tabuleiro completo e puzzle
```

## ▶️ Como Executar

### ✅ Modo Console

1. Compile os arquivos:
    ```bash
    javac src/*.java
    ```

2. Execute:
    ```bash
    java -cp src SudokuApp
    ```

3. Comandos disponíveis:
    ```
    set [linha] [coluna] [valor]  → Ex: set 1 3 9
    print                         → Imprime o tabuleiro
    solve                         → Resolve o jogo automaticamente
    reset                         → Restaura o tabuleiro inicial
    exit                          → Encerra o jogo
    ```

---

### 🖼️ Modo Gráfico (Swing)

1. Compile:
    ```bash
    javac src/*.java
    ```

2. Execute:
    ```bash
    java -cp src SudokuAppSwing
    ```

3. Interface:
    - Clique nas células para inserir números (1 a 9)
    - Botões:
        - **Resolver**: preenche a solução
        - **Resetar**: volta ao estado original
        - **Novo Jogo**: gera um novo puzzle
        - **Limpar**: zera as células não fixas

## 📸 Capturas de Tela

> _(Adicione aqui capturas da interface Swing, se desejar)_

## 📦 Melhorias Futuras

- [ ] Validação em tempo real com destaque de erros
- [ ] Dificuldades configuráveis (fácil, médio, difícil)
- [ ] Suporte a mouse + teclado
- [ ] Análise de tempo do jogador
- [ ] Suporte para "dicas" e candidatos

## 📄 Licença

Este projeto é de código aberto sob a licença MIT.