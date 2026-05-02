import javax.swing.JCheckBox;
import javax.swing.JPanel;
import java.awt.GridLayout;

public class CheckBox extends JPanel {
    public CheckBox() {
        UIConstants.styleCard(this, "CheckBox");
        setLayout(new GridLayout(3, 1, 5, 5));
        add(new JCheckBox("Java", true));
        add(new JCheckBox("C#"));
        add(new JCheckBox("Python"));
    }
}
