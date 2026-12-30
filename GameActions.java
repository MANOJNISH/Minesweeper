package Minesweeper;

public interface GameActions {
    void startGame();

    void openCell(int row, int column)
            throws InvalidMoveException;
}