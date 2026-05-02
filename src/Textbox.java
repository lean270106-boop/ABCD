import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import java.awt.BorderLayout;

public class Textbox extends JPanel {
    public Textbox() {
        UIConstants.styleCard(this, "Textbox");
        setLayout(new BorderLayout());
        JTextArea textArea = new JTextArea("Textbox demo\nNhap noi dung tai day...");
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        add(new JScrollPane(textArea), BorderLayout.CENTER);
    }
}
