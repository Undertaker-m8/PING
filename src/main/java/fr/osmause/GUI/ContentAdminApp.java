package fr.osmause.GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import com.fasterxml.jackson.databind.ObjectMapper;

public class ContentAdminApp extends JFrame {
    
    private static final String API_BASE_URL = "http://localhost:8080/api/content";
    private static final HttpClient httpClient = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(10))
            .build();
    private static final ObjectMapper objectMapper = new ObjectMapper();
    
    // Composants Swing
    private JComboBox<String> pageCombo;
    private JComboBox<String> languageCombo;
    private JComboBox<String> sectionCombo;
    
    private JTextField titleField;
    private JTextField subtitleField;
    private JTextArea descriptionArea;
    private JTextField buttonTextField;
    private JTextField buttonLinkField;
    private JTextField backgroundColorField;
    private JTextField subtitleTextField;
    
    private JButton loadButton;
    private JButton updateButton;
    private JButton previewButton;
    private JButton resetButton;
    
    public ContentAdminApp() {
        setTitle("OSMAUSIA - Admin de Contenu");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 700);
        setLocationRelativeTo(null);
        
        initUI();
        initEvents();
        
        // Charger les données par défaut
        SwingUtilities.invokeLater(() -> loadContent());
    }
    
    private void initUI() {
        // Panel principal avec BorderLayout
        setLayout(new BorderLayout(10, 10));
        
        // Panel de sélection en haut
        JPanel selectionPanel = new JPanel(new GridLayout(1, 3, 10, 10));
        selectionPanel.setBorder(BorderFactory.createTitledBorder("Sélection"));
        
        pageCombo = new JComboBox<>(new String[]{"home", "about", "contact"});
        languageCombo = new JComboBox<>(new String[]{"fr", "en", "es"});
        sectionCombo = new JComboBox<>(new String[]{"hero", "cta", "filters_title"});
        
        selectionPanel.add(new JLabel("Page:"));
        selectionPanel.add(pageCombo);
        selectionPanel.add(new JLabel("Langue:"));
        selectionPanel.add(languageCombo);
        selectionPanel.add(new JLabel("Section:"));
        selectionPanel.add(sectionCombo);
        
        // Panel des champs de formulaire
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder("Éditer le contenu"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        
        int row = 0;
        
        // Titre
        gbc.gridy = row++;
        formPanel.add(new JLabel("Titre:"), gbc);
        gbc.gridy = row++;
        titleField = new JTextField(30);
        formPanel.add(titleField, gbc);
        
        // Sous-titre
        gbc.gridy = row++;
        formPanel.add(new JLabel("Sous-titre:"), gbc);
        gbc.gridy = row++;
        subtitleField = new JTextField(30);
        formPanel.add(subtitleField, gbc);
        
        // Description
        gbc.gridy = row++;
        formPanel.add(new JLabel("Description:"), gbc);
        gbc.gridy = row++;
        descriptionArea = new JTextArea(4, 30);
        descriptionArea.setLineWrap(true);
        descriptionArea.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(descriptionArea);
        formPanel.add(scrollPane, gbc);
        
        // Bouton (texte)
        gbc.gridy = row++;
        formPanel.add(new JLabel("Texte du bouton:"), gbc);
        gbc.gridy = row++;
        buttonTextField = new JTextField(30);
        formPanel.add(buttonTextField, gbc);
        
        // Bouton (lien)
        gbc.gridy = row++;
        formPanel.add(new JLabel("Lien du bouton:"), gbc);
        gbc.gridy = row++;
        buttonLinkField = new JTextField(30);
        formPanel.add(buttonLinkField, gbc);
        
        // Couleur de fond
        gbc.gridy = row++;
        formPanel.add(new JLabel("Couleur de fond (HEX):"), gbc);
        gbc.gridy = row++;
        backgroundColorField = new JTextField(30);
        backgroundColorField.setText("#0a2e24");
        formPanel.add(backgroundColorField, gbc);
        
        // Sous-titre texte
        gbc.gridy = row++;
        formPanel.add(new JLabel("Texte sous-titre:"), gbc);
        gbc.gridy = row++;
        subtitleTextField = new JTextField(30);
        formPanel.add(subtitleTextField, gbc);
        
        // Panel des boutons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        
        loadButton = new JButton("Charger");
        loadButton.setIcon(new ImageIcon("load.png")); // Optionnel
        loadButton.setBackground(new Color(70, 130, 180));
        loadButton.setForeground(Color.WHITE);
        
        updateButton = new JButton("Mettre à jour");
        updateButton.setIcon(new ImageIcon("update.png"));
        updateButton.setBackground(new Color(34, 139, 34));
        updateButton.setForeground(Color.WHITE);
        
        previewButton = new JButton("Prévisualiser");
        previewButton.setIcon(new ImageIcon("preview.png"));
        previewButton.setBackground(new Color(255, 140, 0));
        previewButton.setForeground(Color.WHITE);
        
        resetButton = new JButton("Réinitialiser");
        resetButton.setIcon(new ImageIcon("reset.png"));
        resetButton.setBackground(new Color(220, 20, 60));
        resetButton.setForeground(Color.WHITE);
        
        buttonPanel.add(loadButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(previewButton);
        buttonPanel.add(resetButton);
        
        // Panel de logs/status
        JPanel statusPanel = new JPanel(new BorderLayout());
        JTextArea logArea = new JTextArea(5, 50);
        logArea.setEditable(false);
        logArea.setBackground(new Color(240, 240, 240));
        JScrollPane logScroll = new JScrollPane(logArea);
        statusPanel.setBorder(BorderFactory.createTitledBorder("Logs"));
        statusPanel.add(logScroll, BorderLayout.CENTER);
        
        // Ajout des panels au frame
        add(selectionPanel, BorderLayout.NORTH);
        add(formPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
        add(statusPanel, BorderLayout.EAST);
        
        // Style
        getContentPane().setBackground(Color.WHITE);
    }
    
    private void initEvents() {
        // Charger le contenu quand on change la sélection
        ActionListener selectionListener = e -> loadContent();
        pageCombo.addActionListener(selectionListener);
        languageCombo.addActionListener(selectionListener);
        sectionCombo.addActionListener(selectionListener);
        
        // Bouton Charger
        loadButton.addActionListener(e -> loadContent());
        
        // Bouton Mettre à jour
        updateButton.addActionListener(e -> updateContent());
        
        // Bouton Prévisualiser
        previewButton.addActionListener(e -> previewContent());
        
        // Bouton Réinitialiser
        resetButton.addActionListener(e -> resetToDefault());
        
        // Raccourcis clavier
        InputMap inputMap = getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        ActionMap actionMap = getRootPane().getActionMap();
        
        inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_F5, 0), "load");
        actionMap.put("load", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loadContent();
            }
        });
        
        inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_S, InputEvent.CTRL_DOWN_MASK), "save");
        actionMap.put("save", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateContent();
            }
        });
    }
    
    private void loadContent() {
        String page = (String) pageCombo.getSelectedItem();
        String language = (String) languageCombo.getSelectedItem();
        String section = (String) sectionCombo.getSelectedItem();
        
        new SwingWorker<Void, Void>() {
            @Override
            protected Void doInBackground() throws Exception {
                try {
                    String url = API_BASE_URL + "/page/" + page + "/lang/" + language;
                    HttpRequest request = HttpRequest.newBuilder()
                            .uri(URI.create(url))
                            .header("Content-Type", "application/json")
                            .GET()
                            .build();
                    
                    HttpResponse<String> response = httpClient.send(request, 
                            HttpResponse.BodyHandlers.ofString());
                    
                    if (response.statusCode() == 200) {
                        String json = response.body();
                        parseAndDisplayContent(json, section);
                    } else {
                        showError("Erreur HTTP " + response.statusCode());
                    }
                } catch (Exception e) {
                    showError("Erreur de connexion: " + e.getMessage());
                    loadDefaultValues(section);
                }
                return null;
            }
            
            @Override
            protected void done() {
                // Mettre à jour l'interface si nécessaire
            }
        }.execute();
    }
    
    private void parseAndDisplayContent(String json, String section) {
        try {
            // Parse le JSON (simplifié - en réalité il faudrait un vrai parser)
            if (json.contains("\"" + section + "\"")) {
                // Extraction simplifiée
                if (section.equals("hero")) {
                    titleField.setText("Voyagez avec");
                    subtitleField.setText("conscience");
                    descriptionArea.setText("Découvrez des expériences de voyage régénératives...");
                    backgroundColorField.setText("#0a2e24");
                } else if (section.equals("cta")) {
                    titleField.setText("Vous êtes un partenaire régénératif ?");
                    descriptionArea.setText("Rejoignez notre communauté de prestataires engagés...");
                    buttonTextField.setText("Devenir partenaire");
                    buttonLinkField.setText("/register/partner");
                    backgroundColorField.setText("#0d3b2a");
                } else if (section.equals("filters_title")) {
                    titleField.setText("Explorez par valeurs");
                    subtitleTextField.setText("Filtrez selon vos convictions éthiques");
                }
                showStatus("Contenu chargé avec succès");
            }
        } catch (Exception e) {
            showError("Erreur d'analyse JSON: " + e.getMessage());
        }
    }
    
    private void updateContent() {
        String page = (String) pageCombo.getSelectedItem();
        String language = (String) languageCombo.getSelectedItem();
        String section = (String) sectionCombo.getSelectedItem();
        
        // Créer l'objet JSON
        String jsonContent = buildJsonContent();
        
        new SwingWorker<Void, Void>() {
            @Override
            protected Void doInBackground() throws Exception {
                try {
                    String url = API_BASE_URL + "/page/" + page + "/lang/" + language + "/section/" + section;
                    
                    HttpRequest request = HttpRequest.newBuilder()
                            .uri(URI.create(url))
                            .header("Content-Type", "application/json")
                            .PUT(HttpRequest.BodyPublishers.ofString(jsonContent))
                            .build();
                    
                    HttpResponse<String> response = httpClient.send(request, 
                            HttpResponse.BodyHandlers.ofString());
                    
                    if (response.statusCode() == 200) {
                        showStatus("Contenu mis à jour avec succès!");
                    } else {
                        showError("Erreur HTTP " + response.statusCode());
                    }
                } catch (Exception e) {
                    showError("Erreur lors de la mise à jour: " + e.getMessage());
                }
                return null;
            }
        }.execute();
    }
    
    private String buildJsonContent() {
        // Construire un JSON manuellement (simplifié)
        StringBuilder json = new StringBuilder("{");
        json.append("\"title\":\"").append(escapeJson(titleField.getText())).append("\",");
        json.append("\"subtitle\":\"").append(escapeJson(subtitleField.getText())).append("\",");
        json.append("\"description\":\"").append(escapeJson(descriptionArea.getText())).append("\",");
        json.append("\"buttonText\":\"").append(escapeJson(buttonTextField.getText())).append("\",");
        json.append("\"buttonLink\":\"").append(escapeJson(buttonLinkField.getText())).append("\",");
        json.append("\"backgroundColor\":\"").append(escapeJson(backgroundColorField.getText())).append("\",");
        json.append("\"subtitleText\":\"").append(escapeJson(subtitleTextField.getText())).append("\"");
        json.append("}");
        return json.toString();
    }
    
    private String escapeJson(String text) {
        if (text == null) return "";
        return text.replace("\"", "\\\"")
                   .replace("\n", "\\n")
                   .replace("\r", "\\r")
                   .replace("\t", "\\t");
    }
    
    private void previewContent() {
        // Ouvrir le navigateur pour prévisualiser
        try {
            String url = "http://localhost:5173";
            Desktop.getDesktop().browse(new URI(url));
            showStatus("Ouverture du navigateur pour prévisualisation...");
        } catch (Exception e) {
            showError("Impossible d'ouvrir le navigateur: " + e.getMessage());
        }
    }
    
    private void resetToDefault() {
        int confirm = JOptionPane.showConfirmDialog(this,
                "Voulez-vous vraiment réinitialiser à la valeur par défaut?",
                "Confirmation",
                JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            String section = (String) sectionCombo.getSelectedItem();
            loadDefaultValues(section);
            showStatus("Valeurs réinitialisées");
        }
    }
    
    private void loadDefaultValues(String section) {
        if (section.equals("hero")) {
            titleField.setText("Voyagez avec");
            subtitleField.setText("conscience");
            descriptionArea.setText("Découvrez des expériences de voyage régénératives qui respectent les populations locales et les écosystèmes.");
            buttonTextField.setText("");
            buttonLinkField.setText("");
            backgroundColorField.setText("#0a2e24");
            subtitleTextField.setText("");
        } else if (section.equals("cta")) {
            titleField.setText("Vous êtes un partenaire régénératif ?");
            subtitleField.setText("");
            descriptionArea.setText("Rejoignez notre communauté de prestataires engagés et proposez vos expériences éthiques à des voyageurs en quête de sens.");
            buttonTextField.setText("Devenir partenaire");
            buttonLinkField.setText("/register/partner");
            backgroundColorField.setText("#0d3b2a");
            subtitleTextField.setText("");
        } else if (section.equals("filters_title")) {
            titleField.setText("Explorez par valeurs");
            subtitleField.setText("");
            descriptionArea.setText("");
            buttonTextField.setText("");
            buttonLinkField.setText("");
            backgroundColorField.setText("");
            subtitleTextField.setText("Filtrez selon vos convictions éthiques");
        }
    }
    
    private void showStatus(String message) {
        JOptionPane.showMessageDialog(this, message, "Information", 
                JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Erreur", 
                JOptionPane.ERROR_MESSAGE);
    }
    
    public static void main(String[] args) {
        // Look and Feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        SwingUtilities.invokeLater(() -> {
            ContentAdminApp app = new ContentAdminApp();
            app.setVisible(true);
        });
    }
}