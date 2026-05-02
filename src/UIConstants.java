import javax.swing.BorderFactory;
import javax.swing.JPanel;
import javax.swing.border.Border;
import java.awt.Color;
import java.awt.Dimension;

public final class UIConstants {
    public static final Dimension CARD_SIZE = new Dimension(230, 120);
    public static final Color CARD_BG = new Color(245, 247, 250);
    public static final Color BORDER_COLOR = new Color(180, 190, 200);

    private UIConstants() {
    }

    public static void styleCard(JPanel panel, String title) {
        panel.setPreferredSize(CARD_SIZE);
        panel.setMaximumSize(CARD_SIZE);
        panel.setMinimumSize(CARD_SIZE);
        panel.setBackground(CARD_BG);
        Border outer = BorderFactory.createLineBorder(BORDER_COLOR, 1, true);
        Border inner = BorderFactory.createEmptyBorder(10, 10, 10, 10);
        panel.setBorder(BorderFactory.createTitledBorder(BorderFactory.createCompoundBorder(outer, inner), title));
    }
}
