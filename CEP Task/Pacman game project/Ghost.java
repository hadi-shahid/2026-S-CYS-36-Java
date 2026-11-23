import java.util.ArrayList;
import java.util.Random;

public class Ghost {
    private int row;
    private int col;
    private Random random;

    public Ghost(int row, int col) {
        this.row = row;
        this.col = col;
        this.random = new Random();
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public void move(GameBoard board, Pacman pacman) {
        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        ArrayList<Integer> options = new ArrayList<>();
        int best = -1;
        int bestDistance = Integer.MAX_VALUE;

        for (int i = 0; i < 4; i++) {
            int newRow = row + dr[i];
            int newCol = col + dc[i];

            if (!board.isWall(newRow, newCol)) {
                options.add(i);
                int distance = Math.abs(newRow - pacman.getRow()) + Math.abs(newCol - pacman.getCol());
                if (distance < bestDistance) {
                    bestDistance = distance;
                    best = i;
                }
            }
        }

        if (options.isEmpty()) {
            return;
        }

        int choice;
        if (random.nextInt(100) < 60) {
            choice = best;
        } else {
            choice = options.get(random.nextInt(options.size()));
        }

        row += dr[choice];
        col += dc[choice];
    }

    public boolean caught(Pacman pacman) {
        return row == pacman.getRow() && col == pacman.getCol();
    }
}
