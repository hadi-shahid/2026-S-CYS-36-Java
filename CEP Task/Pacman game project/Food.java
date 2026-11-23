public class Food {
    private int row;
    private int col;
    private boolean eaten;

    public Food(int row, int col) {
        this.row = row;
        this.col = col;
        this.eaten = false;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public boolean isEaten() {
        return eaten;
    }

    public void eat() {
        eaten = true;
    }
}
