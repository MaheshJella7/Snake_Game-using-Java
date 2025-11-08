import javax.swing.*;
import java.awt.*;

public class GamePanel extends JPanel {
    private final GameModel model;
    private JButton exitButton;

    public GamePanel(GameModel model) {
        this.model = model;
        setFocusable(true);
        setDoubleBuffered(true);
        setLayout(null);

        exitButton = new JButton("Exit Game");
        exitButton.setBackground(new Color(200, 50, 50));
        exitButton.setForeground(Color.BLACK);
        exitButton.setFont(new Font("Consolas", Font.BOLD, 20));
        exitButton.setFocusPainted(false);
        exitButton.setVisible(false);
        exitButton.addActionListener(e -> System.exit(0));
        add(exitButton);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;

        // Render settings
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);

        // Background
        GradientPaint gp = new GradientPaint(0, 0, new Color(20, 20, 20),
                                             0, getHeight(), new Color(50, 50, 50));
        g2.setPaint(gp);
        g2.fillRect(0, 0, getWidth(), getHeight());

        int block = model.getBlockSize();
        int gridWidth = model.getWidth();
        int gridHeight = model.getHeight();

        // ✅ Visible grid lines (4K crisp)
        g2.setColor(new Color(90, 90, 90));
        Stroke oldStroke = g2.getStroke();
        g2.setStroke(new BasicStroke(1.0f));

        for (int x = 0; x <= gridWidth; x += block)
            g2.drawLine(x, 40, x, gridHeight + 40);
        for (int y = 40; y <= gridHeight + 40; y += block)
            g2.drawLine(0, y, gridWidth, y);

        g2.setStroke(oldStroke);

        // Snake
        for (int i = 0; i < model.getSnake().size(); i++) {
            Point p = model.getSnake().get(i);
            g2.setColor(i == 0 ? new Color(255, 70, 70) : new Color(80, 220, 120));
            g2.fillRoundRect(p.x * block, p.y * block + 40, block, block, 10, 10);
        }

        // Food
        Point f = model.getFood();
        g2.setColor(Color.YELLOW);
        g2.fillOval(f.x * block, f.y * block + 40, block, block);

        // Score bar
        g2.setColor(new Color(25, 25, 25));
        g2.fillRect(0, 0, getWidth(), 40);
        g2.setColor(Color.WHITE);
        g2.setFont(new Font("Consolas", Font.BOLD, Math.max(20, block / 2)));
        g2.drawString("Score: " + model.getScore(), 20, 25);
        g2.drawString("Best: " + model.getBestScore(), getWidth() - 150, 25);

        // Game Over
        if (model.isGameOver()) {
            exitButton.setVisible(true);
            exitButton.setBounds(getWidth() / 2 - 100, getHeight() / 2 + 100, 200, 50);

            g2.setFont(new Font("Arial", Font.BOLD, 60));
            g2.setColor(Color.RED);
            String msg = "GAME OVER";
            int w = g2.getFontMetrics().stringWidth(msg);
            g2.drawString(msg, (getWidth() - w) / 2, getHeight() / 2);

            g2.setFont(new Font("Arial", Font.PLAIN, 26));
            g2.setColor(Color.WHITE);
            String restart = "Press 'R' to Restart  |  'M' for Menu  |  'ESC' or Button to Exit";
            int w2 = g2.getFontMetrics().stringWidth(restart);
            g2.drawString(restart, (getWidth() - w2) / 2, getHeight() / 2 + 50);
        } else {
            exitButton.setVisible(false);
        }
    }
}
