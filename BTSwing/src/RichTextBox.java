import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextPane;
import javax.swing.text.BadLocationException;
import javax.swing.text.Style;
import javax.swing.text.StyleConstants;
import javax.swing.text.StyledDocument;
import java.awt.BorderLayout;
import java.awt.Color;

public class RichTextBox extends JPanel {
    public RichTextBox() {
        UIConstants.styleCard(this, "RichTextBox");
        setLayout(new BorderLayout());

        JTextPane textPane = new JTextPane();
        StyledDocument doc = textPane.getStyledDocument();

        Style normal = textPane.addStyle("normal", null);
        Style bold = textPane.addStyle("bold", null);
        StyleConstants.setBold(bold, true);
        StyleConstants.setForeground(bold, new Color(30, 80, 170));

        try {
            doc.insertString(doc.getLength(), "Rich ", normal);
            doc.insertString(doc.getLength(), "Text", bold);
            doc.insertString(doc.getLength(), " Box demo", normal);
        } catch (BadLocationException e) {
            textPane.setText("RichTextBox demo");
        }

        add(new JScrollPane(textPane), BorderLayout.CENTER);
    }
}
