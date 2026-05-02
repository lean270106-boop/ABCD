import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import java.awt.BorderLayout;

public class Label extends JPanel {
    public Label() {
        UIConstants.styleCard(this, "Label");
        setLayout(new BorderLayout());
        JLabel label = new JLabel("Hello World", SwingConstants.CENTER);
        add(label, BorderLayout.CENTER);
    }
}
