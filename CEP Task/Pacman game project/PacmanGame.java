import java.util.ArrayList;
import java.util.Scanner;

public class PacmanGame {
    private GameBoard board;
    private Pacman pacman;
    private ArrayList<Ghost> ghosts;
    private ArrayList<Food> foods;
    private int foodLeft;
    private String state;
    private int turn;

    public PacmanGame() {
        turn = 0;
        board = new GameBoard();
        pacman = new Pacman(9, 9);

        ghosts = new ArrayList<>();
        ghosts.add(new Ghost(1, 1));
        ghosts.add(new Ghost(1, 17));

        foods = new ArrayList<>();
        for (int i = 0; i < board.getRows(); i++) {
            for (int j = 0; j < board.getCols(); j++) {
                boolean isPacmanStart = (i == pacman.getRow() && j == pacman.getCol());
                if (!board.isWall(i, j) && !isPacmanStart) {
                    foods.add(new Food(i, j));
                }
            }
        }

        foodLeft = foods.size();
        state = "RUNNING";
    }

    private void showScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
        board.draw(pacman, ghosts, foods);
        System.out.println();
        System.out.println("Score: " + pacman.getScore() + "   Food left: " + foodLeft);
        System.out.println("State: " + state);
        System.out.println("P = Pacman, G = Ghost, . = Food, # = Wall");
    }

    private void eatFood() {
        for (Food food : foods) {
            if (!food.isEaten() && food.getRow() == pacman.getRow() && food.getCol() == pacman.getCol()) {
                food.eat();
                pacman.addScore(10);
                foodLeft--;
            }
        }
        if (foodLeft == 0) {
            state = "WON";
        }
    }

    private void checkGhosts() {
        for (Ghost ghost : ghosts) {
            if (ghost.caught(pacman)) {
                state = "GAME OVER";
            }
        }
    }

    public void play() {
        Scanner scanner = new Scanner(System.in);
        String message = "";

        while (state.equals("RUNNING")) {
            showScreen();
            System.out.println(message);
            System.out.print("Move (W/A/S/D then Enter, Q to quit): ");

            if (!scanner.hasNextLine()) {
                break;
            }

            String input = scanner.nextLine().trim().toUpperCase();
            message = "";

            if (input.equals("Q")) {
                state = "QUIT";
                break;
            }

            if (!(input.equals("W") || input.equals("A") || input.equals("S") || input.equals("D"))) {
                message = "Invalid input. Use W, A, S, D or Q.";
                continue;
            }

            if (!pacman.move(input.charAt(0), board)) {
                message = "Wall! You cannot go there.";
                continue;
            }

            turn++;
            eatFood();
            checkGhosts();

            if (state.equals("RUNNING") && turn % 2 == 0) {
                for (Ghost ghost : ghosts) {
                    ghost.move(board, pacman);
                }
                checkGhosts();
            }
        }

        showScreen();

        if (state.equals("WON")) {
            System.out.println("Congratulations! You ate all the food. Final score: " + pacman.getScore());
        } else if (state.equals("GAME OVER")) {
            System.out.println("A ghost caught you! Final score: " + pacman.getScore());
        } else {
            System.out.println("You quit the game. Final score: " + pacman.getScore());
        }
    }

    public static void main(String[] args) {
        PacmanGame game = new PacmanGame();
        game.play();
    }
}
