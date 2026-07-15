package pt.ipbeja.estig.po2.snowman.model;

public class Monster extends MobileElement {
    public Monster(int row, int col) {
        super(row, col);
    }

    /**
     * Reload the monster position consonant the direction
     * @param direction
     */
    public void moveTo(Direction direction) {
        int row = getRow();
        int col = getCol();

        if(direction == Direction.right) {
            col++;
        } else if (direction == Direction.left) {
            col--;
        } else if (direction == Direction.behind) {
            row--;
        } else if (direction == Direction.front) {
            row++;
        }
        this.setPosition(row, col);
    }

    public Monster clone() {
        return new Monster(getRow(), getCol());
    }
}
