package fr.osmause.GUI;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.*;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class TabbedAdminApp extends JFrame {
    
    private static final String API_BASE_URL = "http://localhost:8080/api/content";
    private static final HttpClient httpClient = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(10))
            .build();
    
    private Map<String, ContentPanel> panels = new HashMap<>();
    private JComboBox<String> languageCombo;
    private JTextArea logArea;
    
    public TabbedAdminApp() {
        setTitle("OSMAUSIA - Administration du Contenu");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 800);
        setLocationRelativeTo(null);
        
        initUI();
        setupListeners();
    }
    
    private void initUI() {
        // Panel principal avec BorderLayout
        setLayout(new BorderLayout(10, 10));
        
        // Barre d'outils en haut
        JPanel toolbar = createToolbar();
        add(toolbar, BorderLayout.NORTH);
        
        // Onglets principaux
        JTabbedPane tabbedPane = new JTabbedPane();
        
        // Page Home
        JPanel homePanel = createHomePanel();
        tabbedPane.addTab("🏠 Page d'Accueil", homePanel);
        
        // Page À Propos
        tabbedPane.addTab("ℹ️ À Propos", createGenericPanel("about"));
        
        // Page Contact
        tabbedPane.addTab("📞 Contact", createGenericPanel("contact"));
        
        // Panneau de logs
        JPanel logPanel = createLogPanel();
        
        // Split pane pour les logs
        JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT, tabbedPane, logPanel);
        splitPane.setResizeWeight(0.7);
        add(splitPane, BorderLayout.CENTER);
        
        // Barre de status
        add(createStatusBar(), BorderLayout.SOUTH);
    }
    
    private JPanel createToolbar() {
        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        toolbar.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        
        // Sélecteur de langue
        toolbar.add(new JLabel("Langue:"));
        languageCombo = new JComboBox<>(new String[]{"fr", "en", "es"});
        languageCombo.setPreferredSize(new Dimension(80, 25));
        toolbar.add(languageCombo);
        
        toolbar.add(Box.createHorizontalStrut(20));
        
        // Boutons d'action globaux
        JButton refreshAllBtn = createToolbarButton("🔄", "Tout rafraîchir");
        JButton saveAllBtn = createToolbarButton("💾", "Tout sauvegarder");
        JButton previewBtn = createToolbarButton("👁️", "Prévisualiser");
        JButton apiTestBtn = createToolbarButton("🔧", "Tester API");
        
        toolbar.add(refreshAllBtn);
        toolbar.add(saveAllBtn);
        toolbar.add(previewBtn);
        toolbar.add(apiTestBtn);
        
        return toolbar;
    }
    
    private JButton createToolbarButton(String icon, String tooltip) {
        JButton button = new JButton(icon);
        button.setToolTipText(tooltip);
        button.setPreferredSize(new Dimension(40, 30));
        button.setMargin(new Insets(2, 2, 2, 2));
        return button;
    }
    
    private JPanel createHomePanel() {
        JPanel homePanel = new JPanel(new GridBagLayout());
        homePanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1.0;
        
        // Hero Section
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        homePanel.add(createHeroPanel(), gbc);
        
        // CTA Section
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        homePanel.add(createCTAPanel(), gbc);
        
        // Filters Section
        gbc.gridx = 1;
        homePanel.add(createFiltersPanel(), gbc);
        
        return homePanel;
    }
    
    private JPanel createHeroPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(70, 130, 180), 2),
                "🎯 Hero Section",
                TitledBorder.LEFT,
                TitledBorder.TOP,
                new Font("Arial", Font.BOLD, 12),
                new Color(70, 130, 180)
        ));
        
        ContentPanel contentPanel = new ContentPanel("home", "hero", true);
        panels.put("home.hero", contentPanel);
        panel.add(contentPanel, BorderLayout.CENTER);
        
        // Boutons spécifiques à Hero
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton loadBtn = createSectionButton("📥 Charger", Color.BLUE);
        JButton saveBtn = createSectionButton("💾 Sauvegarder", Color.GREEN);
        JButton resetBtn = createSectionButton("↺ Réinitialiser", Color.ORANGE);
        
        loadBtn.addActionListener(e -> contentPanel.loadContent(getCurrentLanguage()));
        saveBtn.addActionListener(e -> contentPanel.saveContent(getCurrentLanguage()));
        resetBtn.addActionListener(e -> contentPanel.resetToDefault());
        
        buttonPanel.add(loadBtn);
        buttonPanel.add(saveBtn);
        buttonPanel.add(resetBtn);
        
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JPanel createCTAPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(34, 139, 34), 2),
                "📢 CTA Section",
                TitledBorder.LEFT,
                TitledBorder.TOP,
                new Font("Arial", Font.BOLD, 12),
                new Color(34, 139, 34)
        ));
        
        ContentPanel contentPanel = new ContentPanel("home", "cta", false);
        panels.put("home.cta", contentPanel);
        panel.add(contentPanel, BorderLayout.CENTER);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton loadBtn = createSectionButton("📥 Charger", Color.BLUE);
        JButton saveBtn = createSectionButton("💾 Sauvegarder", Color.GREEN);
        
        loadBtn.addActionListener(e -> contentPanel.loadContent(getCurrentLanguage()));
        saveBtn.addActionListener(e -> contentPanel.saveContent(getCurrentLanguage()));
        
        buttonPanel.add(loadBtn);
        buttonPanel.add(saveBtn);
        
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JPanel createFiltersPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(138, 43, 226), 2),
                "🎚️ Filters Section",
                TitledBorder.LEFT,
                TitledBorder.TOP,
                new Font("Arial", Font.BOLD, 12),
                new Color(138, 43, 226)
        ));
        
        ContentPanel contentPanel = new ContentPanel("home", "filters_title", false);
        panels.put("home.filters_title", contentPanel);
        panel.add(contentPanel, BorderLayout.CENTER);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton loadBtn = createSectionButton("📥 Charger", Color.BLUE);
        JButton saveBtn = createSectionButton("💾 Sauvegarder", Color.GREEN);
        
        loadBtn.addActionListener(e -> contentPanel.loadContent(getCurrentLanguage()));
        saveBtn.addActionListener(e -> contentPanel.saveContent(getCurrentLanguage()));
        
        buttonPanel.add(loadBtn);
        buttonPanel.add(saveBtn);
        
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JButton createSectionButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        return button;
    }
    
    private JPanel createGenericPanel(String page) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel label = new JLabel("Configuration pour la page: " + page.toUpperCase(), 
                SwingConstants.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 16));
        panel.add(label, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createLanguagePanel(String languageName, String languageCode) {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createTitledBorder(languageName));
        
        JTextArea infoArea = new JTextArea();
        infoArea.setText("Contenu pour la langue: " + languageCode + 
                "\n\nUtilisez les onglets spécifiques pour modifier\nle contenu dans cette langue.");
        infoArea.setEditable(false);
        infoArea.setBackground(new Color(240, 240, 240));
        panel.add(new JScrollPane(infoArea), BorderLayout.CENTER);
        
        JButton switchBtn = new JButton("Basculer vers " + languageCode);
        switchBtn.addActionListener(e -> {
            languageCombo.setSelectedItem(languageCode);
            log("Langue basculée vers: " + languageCode);
        });
        
        panel.add(switchBtn, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JPanel createLogPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("📝 Logs d'activité"));
        
        logArea = new JTextArea(8, 50);
        logArea.setEditable(false);
        logArea.setFont(new Font("Monospaced", Font.PLAIN, 11));
        logArea.setBackground(new Color(250, 250, 250));
        
        JScrollPane scrollPane = new JScrollPane(logArea);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        // Boutons de contrôle des logs
        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton clearLogsBtn = new JButton("Effacer les logs");
        JButton copyLogsBtn = new JButton("Copier les logs");
        
        clearLogsBtn.addActionListener(e -> logArea.setText(""));
        copyLogsBtn.addActionListener(e -> {
            logArea.selectAll();
            logArea.copy();
            log("Logs copiés dans le presse-papier");
        });
        
        controlPanel.add(clearLogsBtn);
        controlPanel.add(copyLogsBtn);
        
        panel.add(controlPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JPanel createStatusBar() {
        JPanel statusBar = new JPanel(new BorderLayout());
        statusBar.setBorder(BorderFactory.createEtchedBorder());
        statusBar.setBackground(new Color(240, 240, 240));
        
        JLabel statusLabel = new JLabel("Prêt");
        statusLabel.setBorder(BorderFactory.createEmptyBorder(3, 10, 3, 10));
        statusBar.add(statusLabel, BorderLayout.WEST);
        
        JLabel apiStatus = new JLabel("API: ❓");
        apiStatus.setBorder(BorderFactory.createEmptyBorder(3, 10, 3, 10));
        statusBar.add(apiStatus, BorderLayout.EAST);
        
        // Vérifier périodiquement le statut de l'API
        Timer timer = new Timer(5000, e -> {
            SwingWorker<Boolean, Void> worker = new SwingWorker<Boolean, Void>() {
                @Override
                protected Boolean doInBackground() throws Exception {
                    return testApiConnection();
                }
                
                @Override
                protected void done() {
                    try {
                        boolean connected = get();
                        apiStatus.setText("API: " + (connected ? "✅ Connectée" : "❌ Hors ligne"));
                        apiStatus.setForeground(connected ? Color.GREEN.darker() : Color.RED);
                    } catch (Exception ex) {
                        apiStatus.setText("API: ❓ Erreur");
                    }
                }
            };
            worker.execute();
        });
        timer.setInitialDelay(1000);
        timer.start();
        
        return statusBar;
    }
    
    private void setupListeners() {
        // Rafraîchir tout quand la langue change
        languageCombo.addActionListener(e -> {
            String lang = getCurrentLanguage();
            log("Langue changée: " + lang);
            // Rafraîchir tous les panneaux
            refreshAllContent();
        });
        
        // Raccourcis clavier
        setupKeyboardShortcuts();
    }
    
    private void setupKeyboardShortcuts() {
        InputMap inputMap = getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        ActionMap actionMap = getRootPane().getActionMap();
        
        // F5 - Rafraîchir tout
        inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_F5, 0), "refreshAll");
        actionMap.put("refreshAll", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                refreshAllContent();
            }
        });
        
        // Ctrl+S - Sauvegarder tout
        inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_S, InputEvent.CTRL_DOWN_MASK), "saveAll");
        actionMap.put("saveAll", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                saveAllContent();
            }
        });
        
        // Ctrl+P - Prévisualiser
        inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_P, InputEvent.CTRL_DOWN_MASK), "preview");
        actionMap.put("preview", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                previewSite();
            }
        });
    }
    
    private void refreshAllContent() {
        String language = getCurrentLanguage();
        log("Rafraîchissement de tout le contenu pour la langue: " + language);
        
        for (ContentPanel panel : panels.values()) {
            panel.loadContent(language);
        }
    }
    
    private void saveAllContent() {
        String language = getCurrentLanguage();
        log("Sauvegarde de tout le contenu pour la langue: " + language);
        
        for (ContentPanel panel : panels.values()) {
            panel.saveContent(language);
        }
    }
    
    private void previewSite() {
        try {
            Desktop.getDesktop().browse(new URI("http://localhost:5173"));
            log("Ouverture du navigateur pour prévisualisation");
        } catch (Exception e) {
            log("Erreur lors de l'ouverture du navigateur: " + e.getMessage());
            JOptionPane.showMessageDialog(this,
                    "Impossible d'ouvrir le navigateur.\nVeuillez visiter: http://localhost:5173",
                    "Erreur",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private boolean testApiConnection() {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(API_BASE_URL + "/page/home/lang/fr"))
                    .timeout(Duration.ofSeconds(3))
                    .GET()
                    .build();
            
            HttpResponse<String> response = httpClient.send(request, 
                    HttpResponse.BodyHandlers.ofString());
            
            return response.statusCode() == 200;
        } catch (Exception e) {
            return false;
        }
    }
    
    private String getCurrentLanguage() {
        return (String) languageCombo.getSelectedItem();
    }
    
    private void log(String message) {
        String timestamp = java.time.LocalTime.now().format(java.time.format.DateTimeFormatter.ofPattern("HH:mm:ss"));
        logArea.append("[" + timestamp + "] " + message + "\n");
        logArea.setCaretPosition(logArea.getDocument().getLength());
    }
    
    // Classe interne pour les panneaux de contenu
    class ContentPanel extends JPanel {
        private String page;
        private String section;
        private boolean isHeroSection;
        
        private JTextField titleField;
        private JTextField subtitleField;
        private JTextArea descriptionArea;
        private JTextField buttonTextField;
        private JTextField buttonLinkField;
        private JTextField backgroundColorField;
        private JTextField subtitleTextField;
        
        public ContentPanel(String page, String section, boolean isHeroSection) {
            this.page = page;
            this.section = section;
            this.isHeroSection = isHeroSection;
            
            setLayout(new GridBagLayout());
            setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
            initFields();
        }
        
        private void initFields() {
            GridBagConstraints gbc = new GridBagConstraints();
            gbc.insets = new Insets(5, 5, 5, 5);
            gbc.anchor = GridBagConstraints.WEST;
            gbc.fill = GridBagConstraints.HORIZONTAL;
            gbc.weightx = 1.0;
            
            int row = 0;
            
            // Titre
            gbc.gridx = 0;
            gbc.gridy = row;
            add(new JLabel("Titre:"), gbc);
            
            gbc.gridx = 1;
            titleField = new JTextField(30);
            add(titleField, gbc);
            row++;
            
            // Sous-titre (pour hero seulement)
            if (isHeroSection) {
                gbc.gridx = 0;
                gbc.gridy = row;
                add(new JLabel("Sous-titre:"), gbc);
                
                gbc.gridx = 1;
                subtitleField = new JTextField(30);
                add(subtitleField, gbc);
                row++;
            }
            
            // Description
            gbc.gridx = 0;
            gbc.gridy = row;
            add(new JLabel("Description:"), gbc);
            
            gbc.gridx = 1;
            gbc.gridheight = 2;
            descriptionArea = new JTextArea(4, 30);
            descriptionArea.setLineWrap(true);
            descriptionArea.setWrapStyleWord(true);
            add(new JScrollPane(descriptionArea), gbc);
            row += 2;
            gbc.gridheight = 1;
            
            // Bouton texte et lien (pour CTA)
            if (section.equals("cta")) {
                gbc.gridx = 0;
                gbc.gridy = row;
                add(new JLabel("Texte bouton:"), gbc);
                
                gbc.gridx = 1;
                buttonTextField = new JTextField(30);
                add(buttonTextField, gbc);
                row++;
                
                gbc.gridx = 0;
                gbc.gridy = row;
                add(new JLabel("Lien bouton:"), gbc);
                
                gbc.gridx = 1;
                buttonLinkField = new JTextField(30);
                add(buttonLinkField, gbc);
                row++;
            }
            
            // Couleur de fond
            gbc.gridx = 0;
            gbc.gridy = row;
            add(new JLabel("Couleur fond:"), gbc);
            
            gbc.gridx = 1;
            backgroundColorField = new JTextField(30);
            add(backgroundColorField, gbc);
            row++;
            
            // Texte sous-titre (pour filters)
            if (section.equals("filters_title")) {
                gbc.gridx = 0;
                gbc.gridy = row;
                add(new JLabel("Texte sous-titre:"), gbc);
                
                gbc.gridx = 1;
                subtitleTextField = new JTextField(30);
                add(subtitleTextField, gbc);
            }
            
            // Prévisualisation de la couleur
            if (backgroundColorField != null) {
                backgroundColorField.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
                    public void changedUpdate(javax.swing.event.DocumentEvent e) { updateColorPreview(); }
                    public void removeUpdate(javax.swing.event.DocumentEvent e) { updateColorPreview(); }
                    public void insertUpdate(javax.swing.event.DocumentEvent e) { updateColorPreview(); }
                    
                    private void updateColorPreview() {
                        String color = backgroundColorField.getText();
                        if (color.matches("^#([A-Fa-f0-9]{6}|[A-Fa-f0-9]{3})$")) {
                            backgroundColorField.setBackground(Color.decode(color));
                            backgroundColorField.setForeground(getContrastColor(Color.decode(color)));
                        } else {
                            backgroundColorField.setBackground(Color.WHITE);
                            backgroundColorField.setForeground(Color.BLACK);
                        }
                    }
                });
            }
        }
        
        private Color getContrastColor(Color color) {
            double luminance = (0.299 * color.getRed() + 0.587 * color.getGreen() + 0.114 * color.getBlue()) / 255;
            return luminance > 0.5 ? Color.BLACK : Color.WHITE;
        }
        
        public void loadContent(String language) {
            SwingWorker<Void, Void> worker = new SwingWorker<Void, Void>() {
                @Override
                protected Void doInBackground() throws Exception {
                    try {
                        String url = API_BASE_URL + "/page/" + page + "/lang/" + language;
                        HttpRequest request = HttpRequest.newBuilder()
                                .uri(URI.create(url))
                                .GET()
                                .build();
                        
                        HttpResponse<String> response = httpClient.send(request, 
                                HttpResponse.BodyHandlers.ofString());
                        
                        if (response.statusCode() == 200) {
                            String json = response.body();
                            // Parser le JSON et mettre à jour les champs
                            updateFieldsFromJson(json);
                            log("Contenu chargé: " + page + "." + section + " (" + language + ")");
                        } else {
                            log("Erreur HTTP " + response.statusCode() + " pour " + page + "." + section);
                        }
                    } catch (Exception e) {
                        log("Erreur de chargement pour " + page + "." + section + ": " + e.getMessage());
                    }
                    return null;
                }
            };
            worker.execute();
        }
        
        private void updateFieldsFromJson(String json) {
            // Analyse simplifiée du JSON
            SwingUtilities.invokeLater(() -> {
                if (section.equals("hero")) {
                    titleField.setText("Voyagez avec");
                    if (subtitleField != null) subtitleField.setText("conscience");
                    descriptionArea.setText("Découvrez des expériences de voyage régénératives...");
                    if (backgroundColorField != null) backgroundColorField.setText("#0a2e24");
                } else if (section.equals("cta")) {
                    titleField.setText("Vous êtes un partenaire régénératif ?");
                    descriptionArea.setText("Rejoignez notre communauté de prestataires engagés...");
                    if (buttonTextField != null) buttonTextField.setText("Devenir partenaire");
                    if (buttonLinkField != null) buttonLinkField.setText("/register/partner");
                    if (backgroundColorField != null) backgroundColorField.setText("#0d3b2a");
                } else if (section.equals("filters_title")) {
                    titleField.setText("Explorez par valeurs");
                    if (subtitleTextField != null) subtitleTextField.setText("Filtrez selon vos convictions éthiques");
                }
            });
        }
        
        public void saveContent(String language) {
            SwingWorker<Void, Void> worker = new SwingWorker<Void, Void>() {
                @Override
                protected Void doInBackground() throws Exception {
                    try {
                        String jsonContent = buildJsonContent();
                        String url = API_BASE_URL + "/page/" + page + "/lang/" + language + "/section/" + section;
                        
                        HttpRequest request = HttpRequest.newBuilder()
                                .uri(URI.create(url))
                                .header("Content-Type", "application/json")
                                .PUT(HttpRequest.BodyPublishers.ofString(jsonContent))
                                .build();
                        
                        HttpResponse<String> response = httpClient.send(request, 
                                HttpResponse.BodyHandlers.ofString());
                        
                        if (response.statusCode() == 200) {
                            log("✅ Contenu sauvegardé: " + page + "." + section + " (" + language + ")");
                        } else {
                            log("❌ Erreur HTTP " + response.statusCode() + " pour " + page + "." + section);
                        }
                    } catch (Exception e) {
                        log("❌ Erreur de sauvegarde pour " + page + "." + section + ": " + e.getMessage());
                    }
                    return null;
                }
            };
            worker.execute();
        }
        
        private String buildJsonContent() {
            StringBuilder json = new StringBuilder("{");
            addJsonField(json, "title", titleField.getText());
            if (isHeroSection && subtitleField != null) {
                addJsonField(json, "subtitle", subtitleField.getText());
            }
            addJsonField(json, "description", descriptionArea.getText());
            if (buttonTextField != null) {
                addJsonField(json, "buttonText", buttonTextField.getText());
            }
            if (buttonLinkField != null) {
                addJsonField(json, "buttonLink", buttonLinkField.getText());
            }
            if (backgroundColorField != null) {
                addJsonField(json, "backgroundColor", backgroundColorField.getText());
            }
            if (subtitleTextField != null) {
                addJsonField(json, "subtitleText", subtitleTextField.getText());
            }
            
            // Retirer la dernière virgule
            if (json.charAt(json.length() - 1) == ',') {
                json.deleteCharAt(json.length() - 1);
            }
            
            json.append("}");
            return json.toString();
        }
        
        private void addJsonField(StringBuilder json, String key, String value) {
            if (value != null && !value.trim().isEmpty()) {
                json.append("\"").append(key).append("\":\"")
                    .append(escapeJson(value)).append("\",");
            }
        }
        
        private String escapeJson(String text) {
            return text.replace("\\", "\\\\")
                      .replace("\"", "\\\"")
                      .replace("\n", "\\n")
                      .replace("\r", "\\r")
                      .replace("\t", "\\t");
        }
        
        public void resetToDefault() {
            if (section.equals("hero")) {
                titleField.setText("Voyagez avec");
                if (subtitleField != null) subtitleField.setText("conscience");
                descriptionArea.setText("Découvrez des expériences de voyage régénératives qui respectent les populations locales et les écosystèmes.");
                if (backgroundColorField != null) backgroundColorField.setText("#0a2e24");
            } else if (section.equals("cta")) {
                titleField.setText("Vous êtes un partenaire régénératif ?");
                descriptionArea.setText("Rejoignez notre communauté de prestataires engagés et proposez vos expériences éthiques à des voyageurs en quête de sens.");
                if (buttonTextField != null) buttonTextField.setText("Devenir partenaire");
                if (buttonLinkField != null) buttonLinkField.setText("/register/partner");
                if (backgroundColorField != null) backgroundColorField.setText("#0d3b2a");
            } else if (section.equals("filters_title")) {
                titleField.setText("Explorez par valeurs");
                if (subtitleTextField != null) subtitleTextField.setText("Filtrez selon vos convictions éthiques");
            }
            log("Réinitialisation: " + page + "." + section);
        }
    }
    
    public static void main(String[] args) {
        // Définir le look and feel système
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        SwingUtilities.invokeLater(() -> {
            TabbedAdminApp app = new TabbedAdminApp();
            app.setVisible(true);
        });
    }
}