package pt.ipbeja.estig.po2.snowman.model;

public abstract class MobileElement {

    private int row;
    private int col;

    public MobileElement(int row, int col) {
        this.row = row;
        this.col = col;
    }

    public int getRow() {
        return this.row;
    }

    public int getCol() {
        return this.col;
    }

    public void setPosition(int newRow, int newCol) {
        this.row = newRow;
        this.col = newCol;
    }
}