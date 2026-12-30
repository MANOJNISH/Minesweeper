package Minesweeper;

public class Cell {
    private boolean mine;
    private boolean opened;
    private int count;

    public boolean hasMine() {
        return mine;
    }
    public void setMine() {
        mine = true;
    }
    public boolean isOpened() {
        return opened;
    }
    public void open() {
        opened = true;
    }
    public void setCount(int count) {
        this.count = count;
    }
    public int getCount() {
        return count;
    }
}