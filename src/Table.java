import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import java.awt.BorderLayout;

public class Table extends JPanel {
    public Table() {
        UIConstants.styleCard(this, "Table");
        setLayout(new BorderLayout());
        String[] columns = {"ID", "Ten", "Tuoi"};
        Object[][] data = {
                {1, "An", 20},
                {2, "Binh", 21},
                {3, "Chi", 19}
        };
        JTable table = new JTable(data, columns);
        add(new JScrollPane(table), BorderLayout.CENTER);
    }
}
