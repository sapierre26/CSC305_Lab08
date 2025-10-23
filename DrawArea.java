import javax.swing.*;
import java.awt.*;

public class DrawArea extends JPanel {
    JTextArea fileListArea;
    public DrawArea() {
        setLayout(new BorderLayout());
        fileListArea = new JTextArea();
        fileListArea.setEditable(false);
        JScrollPane verticalScroll = new JScrollPane(fileListArea);

        add(verticalScroll, BorderLayout.CENTER);
    }

    public void appendFiles(String filename) {
        fileListArea.append(filename + "\n");
    }

    public void appendText(String text) {
        fileListArea.append(text);
    }

    public void clearFiles() {
        fileListArea.setText("");
    }
}
