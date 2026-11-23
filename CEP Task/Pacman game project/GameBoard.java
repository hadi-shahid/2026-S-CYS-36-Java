import java.util.ArrayList;

public class GameBoard {
    private char[][] grid;
    private int rows;
    private int cols;

    public GameBoard() {
        String[] layout = {
            "###################",
            "#        #        #",
            "# ## ### # ### ## #",
            "#                 #",
            "# ## # ##### # ## #",
            "#    #       #    #",
            "#### # ## ## # ####",
            "#    #       #    #",
            "# ## # ##### # ## #",
            "#                 #",
            "# ## ### # ### ## #",
            "#        #        #",
            "###################"
        };

        rows = layout.length;
        cols = layout[0].length();
        grid = new char[rows][cols];

        for (int i = 0; i < rows; i++) {
            grid[i] = layout[i].toCharArray();
        }
    }

    public int getRows() {
        return rows;
    }

    public int getCols() {
        return cols;
    }

    public boolean isWall(int row, int col) {
        if (row < 0 || col < 0 || row >= rows || col >= cols) {
            return true;
        }
        return grid[row][col] == '#';
    }

    public void draw(Pacman pacman, ArrayList<Ghost> ghosts, ArrayList<Food> foods) {
        char[][] view = new char[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                view[i][j] = grid[i][j];
            }
        }

        for (Food food : foods) {
            if (!food.isEaten()) {
                view[food.getRow()][food.getCol()] = '.';
            }
        }

        for (Ghost ghost : ghosts) {
            view[ghost.getRow()][ghost.getCol()] = 'G';
        }

        view[pacman.getRow()][pacman.getCol()] = 'P';

        for (int i = 0; i < rows; i++) {
            System.out.println(new String(view[i]));
        }
    }
}
