import javax.swing.JButton;
import javax.swing.JPanel;
import java.awt.GridBagLayout;

public class Button extends JPanel {
    public Button() {
        UIConstants.styleCard(this, "Button");
        setLayout(new GridBagLayout());
        add(new JButton("Button"));
    }
}
