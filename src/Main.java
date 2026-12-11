import javax.swing.JFrame;
import java.awt.Color;

public class Main {

    public static void main(String[] args) {

        GamePanel window = new GamePanel();
        JFrame f = new JFrame();
        f.setTitle("Pong");
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setResizable(false);
        f.add(window);
        f.pack();
        f.setVisible(true);


    }
}
