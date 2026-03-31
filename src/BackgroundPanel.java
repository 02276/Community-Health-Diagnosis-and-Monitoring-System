import javax.swing.*;
import java.awt.*;
import java.net.URL;

public class BackgroundPanel extends JPanel {

    private Image image;

    public BackgroundPanel(String path) {
        URL imgURL = getClass().getResource("/" + path);

        if (imgURL != null) {
            image = new ImageIcon(imgURL).getImage();
        } else {
            System.out.println("Image not found: " + path);
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (image != null) {
            g.drawImage(image, 0, 0, getWidth(), getHeight(), this);
        }
    }

    public static void main(String[] args) {

        JFrame frame = new JFrame("Background Image Test");

        BackgroundPanel panel = new BackgroundPanel("background.jpg");

        frame.setContentPane(panel);
        frame.setSize(600, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        frame.setVisible(true);
    }
}