import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.awt.BorderLayout;

public class Input extends JPanel {
    public Input() {
        UIConstants.styleCard(this, "Input");
        setLayout(new BorderLayout(8, 8));
        add(new JLabel("Nhap du lieu:"), BorderLayout.NORTH);
        add(new JTextField("Gia tri dau vao"), BorderLayout.CENTER);
    }
}
