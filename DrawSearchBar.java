import org.kohsuke.github.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DrawSearchBar extends JPanel {
    DrawArea drawArea;
    public DrawSearchBar(DrawArea drawArea) {
        JPanel searchBar = new JPanel();
        JLabel placeholderText = new JLabel("GitHub Repo URL: ");
        JTextField repoURL = new JTextField();
        JButton okButton = new JButton("OK");
        okButton.setPreferredSize(new Dimension(300, 25));

        searchBar.add(placeholderText);
        searchBar.add(repoURL);
        searchBar.add(okButton);

        add(searchBar, BorderLayout.CENTER);

        okButton.addActionListener((ActionEvent e) -> {
            String url = repoURL.getText().trim();
            if (!url.isEmpty()) {
                displayFiles(url);
            }
        });
    }

    private void displayFiles(String repoUrl) {
        drawArea.clearFiles();
        drawArea.appendText("Fetching files...\n");

        new Thread(() -> {
            try {
                String[] parts = repoUrl.split("/");
                String owner = parts[parts.length - 2];
                String repoName = parts[parts.length - 1].replace(".git", "");

                GitHub github = GitHub.connectAnonymously();
                GHRepository repository = github.getRepository(owner + "/" + repoName);

                for (GHContent content : repository.getDirectoryContent("")) {
                    if (content.isFile()) {
                        SwingUtilities.invokeLater(() -> drawArea.appendFiles(content.getName()));
                    }
                }

            } catch (Exception ex) {
                SwingUtilities.invokeLater(() ->
                        drawArea.appendText("Error: " + ex.getMessage() + "\n")
                );
            }
        }).start();
    }
}
