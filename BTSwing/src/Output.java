import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import java.awt.BorderLayout;

public class Output extends JPanel {
    public Output() {
        UIConstants.styleCard(this, "Output");
        setLayout(new BorderLayout());
        JTextArea outputArea = new JTextArea("Ket qua se hien thi tai day...");
        outputArea.setEditable(false);
        add(new JScrollPane(outputArea), BorderLayout.CENTER);
    }
}
