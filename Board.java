package Minesweeper;

public class Board {
    private Cell[][] cells = new Cell[5][5];

    public Board() {
        for (int i = 0; i < 5; i++)
            for (int j = 0; j < 5; j++)
                cells[i][j] = new Cell();
        cells[0][0].setMine();
        cells[1][2].setMine();
        cells[2][4].setMine();
        cells[3][1].setMine();
        cells[4][3].setMine();
    }

    public Cell getCell(int r, int c) {
        return cells[r][c];
    }
}