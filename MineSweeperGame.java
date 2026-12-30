package Minesweeper;

public class MineSweeperGame implements GameActions {

    private Board board = new Board();
    private Player player = new Player("Player");
    private GameDisplay display = new GameDisplay();

    public void startGame() {
        display.welcome();
        testCases();
    }

    public void openCell(int r, int c)
            throws InvalidMoveException {

        if (r < 1 || r > 5 || c < 1 || c > 5)
            throw new InvalidMoveException("Invalid position");

        Cell cell = board.getCell(r - 1, c - 1);

        if (cell.isOpened())
            throw new InvalidMoveException("Already opened");

        cell.open();

        if (cell.hasMine()) {
            display.gameOver();
            return;
        }

        player.increaseScore();
        display.showCount(countMines(r - 1, c - 1));
    }
    private int countMines(int r, int c) {
        int count = 0;
        for (int i = r - 1; i <= r + 1; i++)
            for (int j = c - 1; j <= c + 1; j++)
                if (i >= 0 && i < 5 && j >= 0 && j < 5)
                    if (board.getCell(i, j).hasMine())
                        count++;
        return count;
    }

    private void testCases() {
        testMove(1, 2);
        testMove(2, 1);
        testMove(5, 5);
        testMove(6, 2);
        testMove(2, 8);
    }
    private void testMove(int r, int c) {
        try {
            openCell(r, c);
        } catch (InvalidMoveException e) {
            System.out.println(e.getMessage());
        }
    }
}