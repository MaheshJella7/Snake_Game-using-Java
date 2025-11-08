import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class MenuPanel extends JPanel {
    public MenuPanel(Runnable onStart, Runnable onInstructions, Runnable onExit) {
        setPreferredSize(Toolkit.getDefaultToolkit().getScreenSize());
        setLayout(new GridBagLayout());

        JButton startBtn = createButton("Start Game", e -> onStart.run());
        JButton helpBtn  = createButton("Instructions", e -> onInstructions.run());
        JButton exitBtn  = createButton("Exit", e -> onExit.run());

        JLabel title = new JLabel("S N A K E");
        title.setFont(new Font("Montserrat", Font.BOLD, 48));
        title.setForeground(new Color(240, 240, 240));
        title.setHorizontalAlignment(SwingConstants.CENTER);

        JPanel buttons = new JPanel();
        buttons.setOpaque(false);
        buttons.setLayout(new GridLayout(3, 1, 0, 14));
        buttons.add(startBtn);
        buttons.add(helpBtn);
        buttons.add(exitBtn);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0; gbc.gridy = 0; gbc.insets = new Insets(0, 0, 24, 0);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;
        add(title, gbc);

        gbc.gridy = 1; gbc.insets = new Insets(0, 120, 0, 120);
        add(buttons, gbc);
    }

    private JButton createButton(String text, ActionListener action) {
        JButton b = new JButton(text);
        b.addActionListener(action);
        b.setFocusPainted(false);
        b.setFont(new Font("Consolas", Font.BOLD, 18));
        b.setBackground(new Color(60, 60, 60));
        b.setForeground(new Color(240, 240, 240));
        b.setBorder(BorderFactory.createEmptyBorder(10, 16, 10, 16));
        return b;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        // Nice gradient bg
        Graphics2D g2 = (Graphics2D) g;
        GradientPaint gp = new GradientPaint(
                0, 0, new Color(30, 30, 30),
                0, getHeight(), new Color(80, 80, 80)
        );
        g2.setPaint(gp);
        g2.fillRect(0, 0, getWidth(), getHeight());
    }
}
