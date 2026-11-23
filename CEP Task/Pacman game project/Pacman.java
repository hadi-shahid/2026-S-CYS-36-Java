public class Pacman {
    private int row;
    private int col;
    private int score;

    public Pacman(int row, int col) {
        this.row = row;
        this.col = col;
        this.score = 0;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public int getScore() {
        return score;
    }

    public void addScore(int points) {
        score += points;
    }

    public boolean move(char direction, GameBoard board) {
        int newRow = row;
        int newCol = col;

        if (direction == 'W') {
            newRow--;
        } else if (direction == 'S') {
            newRow++;
        } else if (direction == 'A') {
            newCol--;
        } else if (direction == 'D') {
            newCol++;
        }

        if (board.isWall(newRow, newCol)) {
            return false;
        }

        row = newRow;
        col = newCol;
        return true;
    }
}
