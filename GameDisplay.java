package Minesweeper;

public class GameDisplay {
    private String message;

    public void welcome() {
        System.out.println("Welcome to Minesweeper!");
    }
    public void showCount(int count) {
        message = "Nearby Mines: " + count;
        System.out.println(message);
    }

    public void gameOver() {
        System.out.println("Game Over!");
    }
    public void showWin() {
        System.out.println("You Win!");
    }
}