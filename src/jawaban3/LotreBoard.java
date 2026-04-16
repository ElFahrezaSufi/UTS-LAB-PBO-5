package jawaban3;

import java.util.Random;

public class LotreBoard {
    private static final int ROWS = 4;
    private static final int COLS = 5;
    private static final int TOTAL_BOM = 2;
    private static final int TOTAL_AMAN = (ROWS * COLS) - TOTAL_BOM;

    private char[][] board;
    private boolean[][] revealed;
    private int[][] data;
    private boolean gameOver;
    private int totalAmanTerbuka;
    private Random random;

    public LotreBoard() {
        this.board = new char[ROWS][COLS];
        this.revealed = new boolean[ROWS][COLS];
        this.data = new int[ROWS][COLS];
        this.random = new Random();
        this.generateBoard();
    }

    public void generateBoard() {
        this.gameOver = false;
        this.totalAmanTerbuka = 0;

        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) {
                this.board[row][col] = '*';
                this.revealed[row][col] = false;
                this.data[row][col] = 0;
            }
        }

        int totalBomTerpasang = 0;
        while (totalBomTerpasang < TOTAL_BOM) {
            int rowBom = this.random.nextInt(ROWS);
            int colBom = this.random.nextInt(COLS);

            if (this.data[rowBom][colBom] == 0) {
                this.data[rowBom][colBom] = 1;
                totalBomTerpasang++;
            }
        }
    }

    public void displayBoard() {
        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) {
                System.out.print(this.board[row][col] + " ");
            }
            System.out.println();
        }
    }

    public boolean guess(int row, int col) {
        if (this.revealed[row][col]) {
            return true;
        }

        this.revealed[row][col] = true;

        if (this.data[row][col] == 1) {
            this.board[row][col] = 'X';
            this.gameOver = true;
            return false;
        }

        this.board[row][col] = 'O';
        this.totalAmanTerbuka++;

        if (this.totalAmanTerbuka == TOTAL_AMAN) {
            this.gameOver = true;
        }

        return true;
    }

    public boolean isGameOver() {
        return this.gameOver;
    }

    public boolean isKotakTerbuka(int row, int col) {
        return this.revealed[row][col];
    }

    public boolean isMenang() {
        return this.totalAmanTerbuka == TOTAL_AMAN;
    }

    public boolean isKoordinatValid(int row, int col) {
        return row >= 0 && row < ROWS && col >= 0 && col < COLS;
    }
}
