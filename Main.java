import javax.swing.*;
import java.awt.*;

public class Main extends JFrame {
    public Main() {
        JFrame assignmentFrame = new JFrame("Lab 08");
        assignmentFrame.setSize(600, 400);
        assignmentFrame.setLayout(new BorderLayout());

        DrawArea drawArea = new DrawArea();
        assignmentFrame.add(drawArea, BorderLayout.CENTER);

        DrawSearchBar drawSearchBar = new DrawSearchBar(drawArea);
        assignmentFrame.add(drawSearchBar, BorderLayout.NORTH);

        assignmentFrame.setVisible(true);
    }

    public static void main(String[] args) {
        new Main();
    }
}
