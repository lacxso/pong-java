import javax.swing.JPanel;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import javax.swing.Timer;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GamePanel extends JPanel implements KeyListener, ActionListener {

    Timer timer;
    int ballSpeedX = 4;
    int ballSpeedY = 4;

    int score1 = 0;
    int score2 = 0;

    boolean wPressed = false;
    boolean sPressed = false;
    boolean upPressed = false;
    boolean downPressed = false;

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
        timer = new Timer(16, this);
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.white);
        g.fillRect(paddleX,paddleY,paddleWidth,paddleHeight);
        g.fillRect(paddle2X,paddle2Y,paddleWidth,paddleHeight);
        g.fillOval(ballX,ballY,ballSize,ballSize);
        g.setFont(new Font("Arial", Font.BOLD, 40));
        g.drawString(score1 + "", 300, 60);
        g.drawString(score2 + "", 480, 60);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int tecla = e.getKeyCode();

        if (tecla == KeyEvent.VK_W) {
            wPressed = true;
        }
        if (tecla == KeyEvent.VK_S) {
            sPressed = true;
        }
        if (tecla == KeyEvent.VK_DOWN) {
            downPressed = true;
        }
        if (tecla == KeyEvent.VK_UP) {
            upPressed = true;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int tecla = e.getKeyCode();

        if (tecla == KeyEvent.VK_W) {
            wPressed = false;
        }
        if (tecla == KeyEvent.VK_S) {
            sPressed = false;
        }
        if (tecla == KeyEvent.VK_DOWN) {
            downPressed = false;
        }
        if (tecla == KeyEvent.VK_UP) {
            upPressed = false;
        }
    }

    @Override
    public void keyTyped(KeyEvent e) { }

    @Override
    public void actionPerformed(ActionEvent e) {
        ballX = ballX + ballSpeedX;
        ballY = ballY + ballSpeedY;
        if (ballY < 0 || ballY > (600-ballSize)){
            ballSpeedY = ballSpeedY*-1;
        }
        if (ballX < 0){
            score2 = score2 + 1;
            ballX = 390;
            ballY = 290;
            ballSpeedX = ballSpeedX*-1;
        }
        if (ballX > 800 - ballSize){
            score1 = score1 + 1;
            ballX = 390;
            ballY = 290;
            ballSpeedX = ballSpeedX*-1;
        }
        if (ballX <= paddleX + paddleWidth && ballX >= paddleX && ballY + ballSize >= paddleY && ballY <= paddleY + paddleHeight && ballSpeedX < 0){
            ballSpeedX = ballSpeedX*-1;
        }
        if (ballX + ballSize >= paddle2X && ballX + ballSize <= paddle2X + paddleWidth && ballY + ballSize >= paddle2Y && ballY <= paddle2Y + paddleHeight && ballSpeedX > 0){
            ballSpeedX = ballSpeedX*-1;
        }
        if (wPressed){
            paddleY = paddleY - 5;
        }
        if (sPressed){
            paddleY = paddleY + 5;
        }
        if (upPressed){
            paddle2Y = paddle2Y - 5;
        }
        if (downPressed){
            paddle2Y = paddle2Y + 5;
        }

        if (paddleY < 0){
            paddleY = 0;
        } else if (paddleY > (600-paddleHeight)){
            paddleY = (600-paddleHeight);
        }
        if (paddle2Y < 0){
            paddle2Y = 0;
        } else if (paddle2Y > (600-paddleHeight)){
            paddle2Y = (600-paddleHeight);
        }
        repaint();
    }
}
