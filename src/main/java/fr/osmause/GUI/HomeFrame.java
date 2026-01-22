package fr.osmause.GUI;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class HomeFrame extends JFrame {

    private static final long serialVersionUID = 1L;

    private JButton btnConnexion;
    private JButton btnInscription;

    public HomeFrame() {
        initGUI();
    }

    private void initGUI() {
        Color vert = Color.decode("#09423E");
        Color blanc = Color.WHITE;

        setTitle("Accueil");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 450);
        setLocationRelativeTo(null);
        setResizable(false);

        // Fond principal vert
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(vert);
        setContentPane(mainPanel);

        // Panel centre (logo + boutons)
        JPanel centerPanel = new JPanel();
        centerPanel.setOpaque(false);
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setBorder(new EmptyBorder(40, 40, 40, 40));
        mainPanel.add(centerPanel, BorderLayout.CENTER);

        // ===== LOGO =====
        JLabel logoLabel = new JLabel();                 // ← création du label
        logoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        logoLabel.setHorizontalAlignment(SwingConstants.CENTER);

        
        String path = "C:/Users/enzoj/Downloads/logo-osmausia.png";

        ImageIcon icon = new ImageIcon(path);
        Image img = icon.getImage().getScaledInstance(180, 180, Image.SCALE_SMOOTH);
        logoLabel.setIcon(new ImageIcon(img));
        logoLabel.setText(""); // image seule

        centerPanel.add(logoLabel);
        centerPanel.add(Box.createVerticalStrut(40)); // espace entre logo et boutons

        // Panel des boutons
        JPanel buttonsPanel = new JPanel();
        buttonsPanel.setOpaque(false);
        buttonsPanel.setLayout(new BoxLayout(buttonsPanel, BoxLayout.Y_AXIS));
        centerPanel.add(buttonsPanel);

        // Bouton Connexion
        btnConnexion = new JButton("Connexion");
        btnConnexion.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnConnexion.setBackground(blanc);
        btnConnexion.setForeground(vert);
        btnConnexion.setFont(new Font("Arial", Font.BOLD, 16));
        btnConnexion.setFocusPainted(false);
        btnConnexion.setBorder(BorderFactory.createEmptyBorder(12, 40, 12, 40));
        buttonsPanel.add(btnConnexion);

        buttonsPanel.add(Box.createVerticalStrut(15)); // espace entre boutons

        // Bouton Inscription
        btnInscription = new JButton("Inscription");
        btnInscription.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnInscription.setBackground(blanc);
        btnInscription.setForeground(vert);
        btnInscription.setFont(new Font("Arial", Font.BOLD, 16));
        btnInscription.setFocusPainted(false);
        btnInscription.setBorder(BorderFactory.createEmptyBorder(12, 40, 12, 40));
        buttonsPanel.add(btnInscription);

        // Actions
        btnConnexion.addActionListener(e -> {
            new ConnexionGUI(null).setVisible(true); // ton écran de connexion
            dispose();
        });

        btnInscription.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Écran inscription à implémenter.");
        });
    }

    public JButton getBtnConnexion() {
        return btnConnexion;
    }

    public JButton getBtnInscription() {
        return btnInscription;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new HomeFrame().setVisible(true);
        });
    }
}
