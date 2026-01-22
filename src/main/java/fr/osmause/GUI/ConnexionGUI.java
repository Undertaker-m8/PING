package fr.osmause.GUI;

import java.awt.*;
import java.awt.font.FontRenderContext;
import java.awt.font.TextLayout;
import java.awt.geom.Rectangle2D;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class ConnexionGUI extends JFrame {
    private static final long serialVersionUID = 1L;

    private JTextField txtIdentifiant;
    private JPasswordField txtMotDePasse;
    private JButton btnConnexion;
    private LoginListener listener;

    public ConnexionGUI(LoginListener listener) {
        this.listener = listener;
        initGUI();
    }

    private void initGUI() {
        Color vert = Color.decode("#09423E");
        Color blanc = Color.WHITE;

        setTitle("Page de connexion - Admin");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 380);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.setColor(vert);
                g.fillRect(0, 0, getWidth(), getHeight());

                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
                        RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

                Font font = new Font("Arial", Font.BOLD | Font.ITALIC, 72);
                g2.setFont(font);
                g2.setColor(new Color(255, 255, 255, 35));

                String text = "Administrator";
                FontRenderContext frc = g2.getFontRenderContext();
                TextLayout tl = new TextLayout(text, font, frc);
                Rectangle2D bounds = tl.getBounds();

                float x = (float) ((getWidth() - bounds.getWidth()) / 2);
                float y = (float) (getHeight() * 0.7);

                g2.drawString(text, x, y);
                g2.dispose();
            }
        };
        mainPanel.setOpaque(false);
        mainPanel.setLayout(new BorderLayout());
        setContentPane(mainPanel);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setOpaque(true);
        formPanel.setBackground(new Color(255, 255, 255, 220));
        formPanel.setPreferredSize(new Dimension(380, 260));
        formPanel.setBorder(new EmptyBorder(40, 30, 40, 30));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(12, 8, 12, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;

        JLabel titleLabel = new JLabel("Connexion Administrateur");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setForeground(vert);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(0, 0, 20, 0);
        gbc.anchor = GridBagConstraints.CENTER;
        formPanel.add(titleLabel, gbc);

        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(12, 8, 12, 8);

        JLabel userLabel = new JLabel("Identifiant:");
        userLabel.setFont(new Font("Arial", Font.BOLD, 14));
        userLabel.setForeground(vert);
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0;
        formPanel.add(userLabel, gbc);

        txtIdentifiant = new JTextField(18);
        txtIdentifiant.setFont(new Font("Arial", Font.PLAIN, 14));
        txtIdentifiant.setBackground(blanc);
        txtIdentifiant.setForeground(vert);
        txtIdentifiant.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(vert, 2),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)));
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.weightx = 1.0;
        formPanel.add(txtIdentifiant, gbc);

        JLabel passLabel = new JLabel("Mot de passe:");
        passLabel.setFont(new Font("Arial", Font.BOLD, 14));
        passLabel.setForeground(vert);
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0;
        formPanel.add(passLabel, gbc);

        txtMotDePasse = new JPasswordField(18);
        txtMotDePasse.setFont(new Font("Arial", Font.PLAIN, 14));
        txtMotDePasse.setBackground(blanc);
        txtMotDePasse.setForeground(vert);
        txtMotDePasse.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(vert, 2),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)));
        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.weightx = 1.0;
        formPanel.add(txtMotDePasse, gbc);

        btnConnexion = new JButton("Se connecter");
        btnConnexion.setBackground(vert);
        btnConnexion.setForeground(blanc);
        btnConnexion.setFont(new Font("Arial", Font.BOLD, 14));
        btnConnexion.setFocusPainted(false);
        btnConnexion.setBorder(BorderFactory.createEmptyBorder(12, 30, 12, 30));
        btnConnexion.setCursor(new Cursor(Cursor.HAND_CURSOR));
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(20, 0, 0, 0);
        gbc.anchor = GridBagConstraints.CENTER;
        formPanel.add(btnConnexion, gbc);

        mainPanel.add(formPanel, BorderLayout.CENTER);

        btnConnexion.addActionListener(e -> {
            String identifiant = txtIdentifiant.getText().trim();
            String motDePasse = new String(txtMotDePasse.getPassword());
            if (listener != null) {
                listener.onLoginAttempt(identifiant, motDePasse);
            }
        });
    }

    public void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Erreur", JOptionPane.ERROR_MESSAGE);
    }

    public void showSuccess(String message) {
        JOptionPane.showMessageDialog(this, message, "Succès", JOptionPane.INFORMATION_MESSAGE);
    }

    public void clearFields() {
        txtIdentifiant.setText("");
        txtMotDePasse.setText("");
        txtIdentifiant.requestFocus();
    }
}
