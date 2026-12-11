import javax.swing.JPanel;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class GamePanel extends JPanel implements KeyListener {

    int paddleX = 50;
    int paddleY = 250;
    int paddleWidth = 15;
    int paddleHeight = 100;

    int paddle2X = 735;
    int paddle2Y = 250;

    int ballX = 390;
    int ballY = 290;
    int ballSize = 20;

    GamePanel(){
        this.setPreferredSize(new Dimension(800,600));
        this.setBackground(Color.black);
        this.setFocusable(true);
        this.addKeyListener(this);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.white);
        g.fillRect(paddleX,paddleY,paddleWidth,paddleHeight);
        g.fillRect(paddle2X,paddle2Y,paddleWidth,paddleHeight);
        g.fillOval(ballX,ballY,ballSize,ballSize);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int tecla = e.getKeyCode();
        if (tecla == KeyEvent.VK_W) {
            paddleY = paddleY - 10;
        } else if (tecla == KeyEvent.VK_S) {
            paddleY = paddleY + 10;
        } else if (tecla == KeyEvent.VK_DOWN) {
            paddle2Y = paddle2Y + 10;
        } else if (tecla == KeyEvent.VK_UP) {
            paddle2Y = paddle2Y - 10;
        }
        repaint();
    }

    @Override
    public void keyReleased(KeyEvent e) { }

    @Override
    public void keyTyped(KeyEvent e) { }

}
