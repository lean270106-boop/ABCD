import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import java.awt.BorderLayout;

public class Frame extends JPanel {
    public Frame() {
        UIConstants.styleCard(this, "Frame");
        setLayout(new BorderLayout());
        JPanel inner = new JPanel(new BorderLayout());
        inner.setBorder(javax.swing.BorderFactory.createTitledBorder("JFrame Preview"));
        inner.add(new JLabel("Noi dung cua Frame", SwingConstants.CENTER), BorderLayout.CENTER);
        add(inner, BorderLayout.CENTER);
    }
}
