import javax.swing.ButtonGroup;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import java.awt.GridLayout;

public class RadioButton extends JPanel {
    public RadioButton() {
        UIConstants.styleCard(this, "RadioButton");
        setLayout(new GridLayout(3, 1, 5, 5));
        JRadioButton r1 = new JRadioButton("Nam", true);
        JRadioButton r2 = new JRadioButton("Nu");
        JRadioButton r3 = new JRadioButton("Khac");
        ButtonGroup group = new ButtonGroup();
        group.add(r1);
        group.add(r2);
        group.add(r3);
        add(r1);
        add(r2);
        add(r3);
    }
}
