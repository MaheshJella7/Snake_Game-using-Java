import javax.swing.*;
import java.awt.*;

public class SnakeGame {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // Create full-screen frame
            JFrame frame = new JFrame("Snake Game - 4K Edition");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setUndecorated(true);
            frame.setExtendedState(JFrame.MAXIMIZED_BOTH);

            // Get screen size
            Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
            int screenWidth = screen.width;
            int screenHeight = screen.height;

            // Determine dynamic grid size
            int blockSize = Math.max(screenWidth, screenHeight) / 80;
            int gridWidth = screenWidth / blockSize;
            int gridHeight = (screenHeight - 40) / blockSize;

            // Card layout for switching between menu and game
            CardLayout layout = new CardLayout();
            JPanel root = new JPanel(layout);

            // MVC setup
            GameModel model = new GameModel(gridWidth, gridHeight, blockSize);
            GamePanel gameView = new GamePanel(model);

            Runnable showMenu = () -> {
                layout.show(root, "MENU");
                gameView.setFocusable(false);
            };

            Runnable showGame = () -> {
                layout.show(root, "GAME");
                gameView.setFocusable(true);
                gameView.requestFocusInWindow();
            };

            GameController controller = new GameController(model, gameView, showMenu);

            // Menu Panel
            MenuPanel menu = new MenuPanel(
                () -> { showGame.run(); controller.startGame(); },
                () -> JOptionPane.showMessageDialog(
                        frame,
                        """
                        Controls:
                          • Arrow Keys  : Move
                          • R           : Restart (after Game Over)
                          • M           : Return to Menu
                          • ESC         : Quit
                        
                        Rules:
                          • Eat yellow food to grow
                          • Don’t hit yourself or the walls
                          • Grid scales automatically for your screen
                        """,
                        "How to Play",
                        JOptionPane.INFORMATION_MESSAGE),
                () -> System.exit(0)
            );

            // Add menu + game
            root.add(menu, "MENU");
            root.add(gameView, "GAME");

            frame.setContentPane(root);
            frame.setVisible(true);

            // Start on menu
            layout.show(root, "MENU");
        });
    }
}
