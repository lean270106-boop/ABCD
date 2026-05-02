import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import java.awt.BorderLayout;

public class ListBox extends JPanel {
    public ListBox() {
        UIConstants.styleCard(this, "ListBox");
        setLayout(new BorderLayout());
        String[] items = {"Item 1", "Item 2", "Item 3", "Item 4"};
        add(new JScrollPane(new JList<>(items)), BorderLayout.CENTER);
    }
}
