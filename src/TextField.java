import javax.swing.JPanel;
import javax.swing.JTextField;
import java.awt.BorderLayout;

public class TextField extends JPanel {
    public TextField() {
        UIConstants.styleCard(this, "TextField");
        setLayout(new BorderLayout());
        add(new JTextField("TextField"), BorderLayout.CENTER);
    }
}
