import java.awt.*;
import java.util.*;
import java.util.prefs.Preferences;

public class GameModel {
    public enum Direction { UP, DOWN, LEFT, RIGHT }

    private ArrayList<Point> snake;
    private Point food;
    private Direction direction = Direction.RIGHT;
    private boolean gameOver = false;
    private int score = 0;
    private int bestScore = 0;

    private final int gridWidth, gridHeight, blockSize;
    private final Random random = new Random();
    private final Preferences prefs = Preferences.userRoot().node(this.getClass().getName());

    public GameModel(int gridWidth, int gridHeight, int blockSize) {
        this.gridWidth = gridWidth;
        this.gridHeight = gridHeight;
        this.blockSize = blockSize;
        this.bestScore = prefs.getInt("bestScore", 0);
        initializeGame();
    }

    private void initializeGame() {
        snake = new ArrayList<>();
        for (int i = 0; i < 5; i++) snake.add(new Point(5 - i, 5));
        spawnFood();
        score = 0;
        gameOver = false;
        direction = Direction.RIGHT;
    }

    public void restartGame() {
        if (score > bestScore) {
            bestScore = score;
            prefs.putInt("bestScore", bestScore);
        }
        initializeGame();
    }

    public void update() {
        if (gameOver) return;

        Point head = snake.get(0);
        Point newHead = new Point(head);

        switch (direction) {
            case UP -> newHead.y--;
            case DOWN -> newHead.y++;
            case LEFT -> newHead.x--;
            case RIGHT -> newHead.x++;
        }

        // Wall collision
        if (newHead.x < 0 || newHead.x >= gridWidth || newHead.y < 0 || newHead.y >= gridHeight) {
            finishGame();
            return;
        }

        // Self-collision
        for (Point seg : snake) {
            if (seg.equals(newHead)) {
                finishGame();
                return;
            }
        }

        snake.add(0, newHead);

        if (newHead.equals(food)) {
            score++;
            spawnFood();
        } else {
            snake.remove(snake.size() - 1);
        }
    }

    private void finishGame() {
        gameOver = true;
        if (score > bestScore) {
            bestScore = score;
            prefs.putInt("bestScore", bestScore);
        }
    }

    private void spawnFood() {
        while (true) {
            Point p = new Point(random.nextInt(gridWidth), random.nextInt(gridHeight));
            if (!snake.contains(p)) {
                food = p;
                break;
            }
        }
    }

    // Getters
    public ArrayList<Point> getSnake() { return snake; }
    public Point getFood() { return food; }
    public int getBlockSize() { return blockSize; }
    public boolean isGameOver() { return gameOver; }
    public int getScore() { return score; }
    public int getBestScore() { return bestScore; }
    public int getWidth() { return gridWidth * blockSize; }
    public int getHeight() { return gridHeight * blockSize; }
    public Direction getDirection() { return direction; }

    public void setDirection(Direction dir) {
        // prevent direct reversal
        if ((direction == Direction.UP && dir != Direction.DOWN) ||
            (direction == Direction.DOWN && dir != Direction.UP) ||
            (direction == Direction.LEFT && dir != Direction.RIGHT) ||
            (direction == Direction.RIGHT && dir != Direction.LEFT)) {
            direction = dir;
        }
    }
}
