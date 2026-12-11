import javax.swing.JPanel;
import java.awt.*;

public class GamePanel extends JPanel {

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
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.white);
        g.fillRect(paddleX,paddleY,paddleWidth,paddleHeight);
        g.fillRect(paddle2X,paddle2Y,paddleWidth,paddleHeight);
        g.fillOval(ballX,ballY,ballSize,ballSize);
    }

}
