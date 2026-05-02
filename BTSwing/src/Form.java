import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.awt.GridLayout;

public class Form extends JPanel {
    public Form() {
        UIConstants.styleCard(this, "Form");
        setLayout(new GridLayout(2, 2, 8, 8));
        add(new JLabel("Ho ten:"));
        add(new JTextField());
        add(new JLabel("Email:"));
        add(new JTextField());
    }
}
