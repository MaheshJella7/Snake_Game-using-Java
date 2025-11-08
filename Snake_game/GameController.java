import javax.swing.*;
import java.awt.event.*;

public class GameController implements ActionListener, KeyListener {
    private final GameModel model;
    private final GamePanel view;
    private final Timer timer;
    private final Runnable showMenu;

    public GameController(GameModel model, GamePanel view, Runnable showMenu) {
        this.model = model;
        this.view = view;
        this.showMenu = showMenu;
        this.timer = new Timer(100, this);
        this.view.addKeyListener(this);
    }

    public void startGame() {
        timer.start();
        view.requestFocusInWindow();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        model.update();
        view.repaint();
        if (model.isGameOver()) timer.stop();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_UP    -> model.setDirection(GameModel.Direction.UP);
            case KeyEvent.VK_DOWN  -> model.setDirection(GameModel.Direction.DOWN);
            case KeyEvent.VK_LEFT  -> model.setDirection(GameModel.Direction.LEFT);
            case KeyEvent.VK_RIGHT -> model.setDirection(GameModel.Direction.RIGHT);

            case KeyEvent.VK_R -> {
                if (model.isGameOver()) {
                    model.restartGame();
                    timer.start();
                    view.repaint();
                }
            }

            case KeyEvent.VK_M -> {
                timer.stop();
                showMenu.run();
            }
        }
    }

    @Override public void keyReleased(KeyEvent e) {}
    @Override public void keyTyped(KeyEvent e) {}
}
