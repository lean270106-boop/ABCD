import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingUtilities;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.GridLayout;

public class MainForm extends JFrame {
    public MainForm() {
        setTitle("MainForm - Swing Components Demo");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        initUI();
        setSize(860, 760);
        setLocationRelativeTo(null);
    }

    private void initUI() {
        JPanel root = new JPanel(new GridLayout(1, 3, 20, 0));
        root.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        root.setBackground(new Color(235, 240, 245));

        JPanel col1 = createColumn();
        JPanel col2 = createColumn();
        JPanel col3 = createColumn();

        addToColumn(col1, new Label(), new Button(), new Textbox(), new Table(), new Input(), new TextField());
        addToColumn(col2, new Menu(), new Frame(), new Output(), new ComboBox(), new ListBox(), new CheckBox());
        addToColumn(col3, new RichTextBox(), new Form(), new RadioButton(), new SearchBox(), new PictureBox());

        root.add(col1);
        root.add(col2);
        root.add(col3);

        JScrollPane scrollPane = new JScrollPane(root);
        scrollPane.setBorder(null);
        setContentPane(scrollPane);
    }

    private JPanel createColumn() {
        JPanel column = new JPanel();
        column.setOpaque(false);
        column.setLayout(new BoxLayout(column, BoxLayout.Y_AXIS));
        return column;
    }

    private void addToColumn(JPanel column, JPanel... panels) {
        for (int i = 0; i < panels.length; i++) {
            JPanel panel = panels[i];
            panel.setAlignmentX(Component.CENTER_ALIGNMENT);
            column.add(panel);
            if (i < panels.length - 1) {
                column.add(Box.createRigidArea(new Dimension(0, 14)));
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainForm().setVisible(true));
    }
}
