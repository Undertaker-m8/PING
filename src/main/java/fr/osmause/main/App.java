package fr.osmause.main;

import javax.swing.SwingUtilities;
import fr.osmause.GUI.HomeFrame;

public class App {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new HomeFrame().setVisible(true);   // ← la première fenêtre affichée
        });
    }
}
