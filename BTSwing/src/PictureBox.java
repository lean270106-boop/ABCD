import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;

public class PictureBox extends JPanel {
    public PictureBox() {
        UIConstants.styleCard(this, "PictureBox");
        setLayout(new BorderLayout());
        JLabel imageLabel = new JLabel(new ImageIcon(createImage()), SwingConstants.CENTER);
        add(imageLabel, BorderLayout.CENTER);
    }

    private BufferedImage createImage() {
        BufferedImage image = new BufferedImage(150, 70, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = image.createGraphics();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(new Color(210, 230, 255));
        g2.fillRoundRect(0, 0, 150, 70, 20, 20);
        g2.setColor(new Color(70, 120, 200));
        g2.fillOval(18, 18, 34, 34);
        g2.drawString("Image Demo", 65, 40);
        g2.dispose();
        return image;
    }
}
