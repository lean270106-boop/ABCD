import javax.swing.JComboBox;
import javax.swing.JPanel;
import java.awt.BorderLayout;

public class ComboBox extends JPanel {
    public ComboBox() {
        UIConstants.styleCard(this, "ComboBox");
        setLayout(new BorderLayout());
        String[] items = {"Java", "C#", "Python", "JavaScript"};
        add(new JComboBox<>(items), BorderLayout.CENTER);
    }
}
