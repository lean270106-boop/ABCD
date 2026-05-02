import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.awt.BorderLayout;

public class SearchBox extends JPanel {
    public SearchBox() {
        UIConstants.styleCard(this, "SearchBox");
        setLayout(new BorderLayout(8, 0));
        add(new JTextField("Tim kiem..."), BorderLayout.CENTER);
        add(new JButton("Search"), BorderLayout.EAST);
    }
}
