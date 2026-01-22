package fr.osmause.GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class AdminApp extends JFrame {
    
    private static final String API_BASE_URL = "http://localhost:8080/api/content";
    
    // Map pour stocker les champs par section
    private Map<String, Map<String, JComponent>> sectionFields = new HashMap<>();
    
    public AdminApp() {
        setTitle("OSMAUSIA - Admin du Contenu");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 700); // Taille augmentée pour les nouveaux onglets
        setLocationRelativeTo(null);
        
        initUI();
    }
    
    private void initUI() {
        // Panel principal avec onglets
        JTabbedPane tabbedPane = new JTabbedPane();
        
        // Onglet 1: Page d'accueil
        tabbedPane.addTab("🏠 Page d'Accueil", createHomePanel());
        
        // Onglet 2: Gestion des valeurs
        tabbedPane.addTab("🎨 Valeurs & Images", createValuesPanel());
        
        // Onglet 3: Logo & Couleurs
        tabbedPane.addTab("🌐 Logo & Configuration", createLogoPanel());
        
        // Onglet 4: Test API
        tabbedPane.addTab("🔧 Tester API", createTestPanel());
        
        // Onglet 5: Liens utiles
        tabbedPane.addTab("🔗 Liens", createLinksPanel());
        
        add(tabbedPane, BorderLayout.CENTER);
        
        // Barre de status
        JLabel statusBar = new JLabel(" Prêt | API: http://localhost:8080 | Frontend: http://localhost:5173");
        statusBar.setBorder(BorderFactory.createEtchedBorder());
        add(statusBar, BorderLayout.SOUTH);
    }
    
    private JPanel createHomePanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        
        // Hero Section
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(createSectionPanel("Hero Section", "home", "hero"), gbc);
        
        // CTA Section
        gbc.gridy = 1;
        panel.add(createSectionPanel("CTA Section", "home", "cta"), gbc);
        
        // Filters Section
        gbc.gridy = 2;
        panel.add(createSectionPanel("Filters", "home", "filters_title"), gbc);
        
        // Boutons d'action
        gbc.gridy = 3;
        gbc.gridwidth = 1;
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        
        JButton loadAllBtn = new JButton("📥 Charger tout");
        JButton saveAllBtn = new JButton("💾 Sauvegarder tout");
        JButton previewBtn = new JButton("👁️ Prévisualiser");
        JButton refreshBtn = new JButton("🔄 Rafraîchir");
        
        loadAllBtn.addActionListener(e -> loadAllContent());
        saveAllBtn.addActionListener(e -> saveAllContent());
        previewBtn.addActionListener(e -> openBrowser("http://localhost:5173"));
        refreshBtn.addActionListener(e -> refreshFrontend());
        
        buttonPanel.add(loadAllBtn);
        buttonPanel.add(saveAllBtn);
        buttonPanel.add(previewBtn);
        buttonPanel.add(refreshBtn);
        
        panel.add(buttonPanel, gbc);
        
        return panel;
    }
    
    private JPanel createSectionPanel(String title, String page, String section) {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createTitledBorder(title));
        
        // Champs d'édition
        JPanel fieldsPanel = new JPanel(new GridLayout(0, 2, 10, 5));
        Map<String, JComponent> fields = new HashMap<>();
        
        if (section.equals("hero")) {
            fieldsPanel.add(new JLabel("Titre:"));
            JTextField titleField = new JTextField(20);
            titleField.setText("Voyagez avec");
            fieldsPanel.add(titleField);
            fields.put("title", titleField);
            
            fieldsPanel.add(new JLabel("Sous-titre:"));
            JTextField subtitleField = new JTextField(20);
            subtitleField.setText("conscience");
            fieldsPanel.add(subtitleField);
            fields.put("subtitle", subtitleField);
            
            fieldsPanel.add(new JLabel("Description:"));
            JTextArea descArea = new JTextArea(3, 20);
            descArea.setText("Découvrez des expériences de voyage régénératives...");
            fieldsPanel.add(new JScrollPane(descArea));
            fields.put("description", descArea);
            
            fieldsPanel.add(new JLabel("Couleur fond:"));
            JTextField colorField = new JTextField(20);
            colorField.setText("#0a2e24");
            fieldsPanel.add(colorField);
            fields.put("backgroundColor", colorField);
            
            // Ajout pour images
            fieldsPanel.add(new JLabel("Image URL:"));
            JTextField imageField = new JTextField(20);
            imageField.setText("/images/hero.jpg");
            fieldsPanel.add(imageField);
            fields.put("imageUrl", imageField);
            
        } else if (section.equals("cta")) {
            fieldsPanel.add(new JLabel("Titre:"));
            JTextField titleField = new JTextField(20);
            titleField.setText("Vous êtes un partenaire régénératif ?");
            fieldsPanel.add(titleField);
            fields.put("title", titleField);
            
            fieldsPanel.add(new JLabel("Description:"));
            JTextArea descArea = new JTextArea(3, 20);
            descArea.setText("Rejoignez notre communauté...");
            fieldsPanel.add(new JScrollPane(descArea));
            fields.put("description", descArea);
            
            fieldsPanel.add(new JLabel("Bouton texte:"));
            JTextField btnText = new JTextField(20);
            btnText.setText("Devenir partenaire");
            fieldsPanel.add(btnText);
            fields.put("buttonText", btnText);
            
            fieldsPanel.add(new JLabel("Bouton lien:"));
            JTextField btnLink = new JTextField(20);
            btnLink.setText("/register/partner");
            fieldsPanel.add(btnLink);
            fields.put("buttonLink", btnLink);
            
            fieldsPanel.add(new JLabel("Couleur fond:"));
            JTextField colorField = new JTextField(20);
            colorField.setText("#0d3b2a");
            fieldsPanel.add(colorField);
            fields.put("backgroundColor", colorField);
            
            fieldsPanel.add(new JLabel("Couleur texte:"));
            JTextField textColorField = new JTextField(20);
            textColorField.setText("#ffffff");
            fieldsPanel.add(textColorField);
            fields.put("textColor", textColorField);
            
        } else if (section.equals("filters_title")) {
            fieldsPanel.add(new JLabel("Titre:"));
            JTextField titleField = new JTextField(20);
            titleField.setText("Explorez par valeurs");
            fieldsPanel.add(titleField);
            fields.put("title", titleField);
            
            fieldsPanel.add(new JLabel("Sous-titre:"));
            JTextField subtitleField = new JTextField(20);
            subtitleField.setText("Filtrez selon vos convictions éthiques");
            fieldsPanel.add(subtitleField);
            fields.put("subtitle", subtitleField);
        }
        
        panel.add(fieldsPanel, BorderLayout.CENTER);
        
        // Stocker les champs
        sectionFields.put(page + "_" + section, fields);
        
        // Boutons de la section
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton loadBtn = new JButton("Charger");
        JButton saveBtn = new JButton("Sauvegarder");
        
        loadBtn.addActionListener(e -> loadContent(page, section, fields));
        saveBtn.addActionListener(e -> saveContent(page, section, fields));
        
        buttonPanel.add(loadBtn);
        buttonPanel.add(saveBtn);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JPanel createValuesPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // En-tête
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.add(new JLabel("🎨 Gestion des Valeurs et Images", JLabel.LEFT), BorderLayout.WEST);
        
        JButton addValueBtn = new JButton("+ Ajouter une valeur");
        addValueBtn.addActionListener(e -> showAddValueDialog());
        headerPanel.add(addValueBtn, BorderLayout.EAST);
        
        panel.add(headerPanel, BorderLayout.NORTH);
        
        // Table des valeurs
        String[] columnNames = {"ID", "Titre", "Description", "Image", "Couleur", "Actions"};
        Object[][] data = {};
        
        JTable table = new JTable(data, columnNames);
        JScrollPane scrollPane = new JScrollPane(table);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        // Boutons d'action
        JPanel actionPanel = new JPanel(new FlowLayout());
        JButton loadValuesBtn = new JButton("📥 Charger valeurs");
        JButton saveValuesBtn = new JButton("💾 Sauvegarder");
        JButton deleteValueBtn = new JButton("🗑️ Supprimer");
        JButton previewValuesBtn = new JButton("👁️ Prévisualiser");
        
        loadValuesBtn.addActionListener(e -> loadValues(table));
        saveValuesBtn.addActionListener(e -> saveValues(table));
        deleteValueBtn.addActionListener(e -> deleteSelectedValue(table));
        previewValuesBtn.addActionListener(e -> previewValues());
        
        actionPanel.add(loadValuesBtn);
        actionPanel.add(saveValuesBtn);
        actionPanel.add(deleteValueBtn);
        actionPanel.add(previewValuesBtn);
        
        panel.add(actionPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JPanel createLogoPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        
        // Logo
        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(createLogoConfigPanel(), gbc);
        
        // Couleurs principales
        gbc.gridy = 1;
        panel.add(createColorConfigPanel(), gbc);
        
        // Boutons
        gbc.gridy = 2;
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton loadConfigBtn = new JButton("Charger configuration");
        JButton saveConfigBtn = new JButton("Sauvegarder configuration");
        JButton resetConfigBtn = new JButton("Réinitialiser");
        JButton previewConfigBtn = new JButton("Prévisualiser");
        
        loadConfigBtn.addActionListener(e -> loadSiteConfig());
        saveConfigBtn.addActionListener(e -> saveSiteConfig());
        resetConfigBtn.addActionListener(e -> resetSiteConfig());
        previewConfigBtn.addActionListener(e -> previewSiteWithConfig());
        
        buttonPanel.add(loadConfigBtn);
        buttonPanel.add(saveConfigBtn);
        buttonPanel.add(resetConfigBtn);
        buttonPanel.add(previewConfigBtn);
        
        panel.add(buttonPanel, gbc);
        
        return panel;
    }
    
    private JPanel createLogoConfigPanel() {
        JPanel panel = new JPanel(new GridLayout(0, 2, 10, 5));
        panel.setBorder(BorderFactory.createTitledBorder("Logo & Favicon"));
        
        panel.add(new JLabel("Logo URL:"));
        JTextField logoUrlField = new JTextField(30);
        logoUrlField.setText("/logo.png");
        panel.add(logoUrlField);
        
        panel.add(new JLabel("Favicon URL:"));
        JTextField faviconField = new JTextField(30);
        faviconField.setText("/favicon.ico");
        panel.add(faviconField);
        
        panel.add(new JLabel("Titre du site:"));
        JTextField siteTitleField = new JTextField(30);
        siteTitleField.setText("OSMAUSIA");
        panel.add(siteTitleField);
        
        panel.add(new JLabel("Slogan:"));
        JTextField sloganField = new JTextField(30);
        sloganField.setText("Voyagez avec conscience");
        panel.add(sloganField);
        
        // Stocker les champs
        Map<String, JComponent> fields = new HashMap<>();
        fields.put("logo_url", logoUrlField);
        fields.put("favicon_url", faviconField);
        fields.put("site_title", siteTitleField);
        fields.put("slogan", sloganField);
        sectionFields.put("config_logo", fields);
        
        return panel;
    }
    
    private JPanel createColorConfigPanel() {
        JPanel panel = new JPanel(new GridLayout(0, 2, 10, 5));
        panel.setBorder(BorderFactory.createTitledBorder("Couleurs du site"));
        
        Map<String, JComponent> fields = new HashMap<>();
        
        // Couleurs principales
        String[] colors = {
            "Couleur primaire", "primary_color", "#1a5d4a",
            "Couleur secondaire", "secondary_color", "#e8a838",
            "Couleur d'accent", "accent_color", "#4caf50",
            "Couleur header", "header_bg_color", "#ffffff",
            "Couleur footer", "footer_bg_color", "#f8f9fa",
            "Couleur texte header", "header_text_color", "#1a1a2e",
            "Couleur texte footer", "footer_text_color", "#4a4a68"
        };
        
        for (int i = 0; i < colors.length; i += 3) {
            panel.add(new JLabel(colors[i] + ":"));
            JPanel colorPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
            JTextField colorField = new JTextField(10);
            colorField.setText(colors[i + 2]);
            
            JButton colorPickerBtn = new JButton("🎨");
            colorPickerBtn.addActionListener(e -> chooseColor(colorField));
            
            colorPanel.add(colorField);
            colorPanel.add(colorPickerBtn);
            panel.add(colorPanel);
            
            fields.put(colors[i + 1], colorField);
        }
        
        sectionFields.put("config_colors", fields);
        
        return panel;
    }
    
    private JPanel createTestPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JTextArea textArea = new JTextArea(15, 50);
        textArea.setEditable(false);
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(textArea);
        
        panel.add(scrollPane, BorderLayout.CENTER);
        
        JPanel buttonPanel = new JPanel(new FlowLayout());
        
        JButton testHealthBtn = new JButton("Test Health");
        JButton testHomeBtn = new JButton("Test Home Page");
        JButton testConfigBtn = new JButton("Test Configuration");
        JButton testDDBtn = new JButton("Test Base de données");
        JButton clearBtn = new JButton("Effacer");
        
        testHealthBtn.addActionListener(e -> {
            textArea.append("=== Test Health Endpoint ===\n");
            testAPI("/content/health", textArea);
        });
        
        testHomeBtn.addActionListener(e -> {
            textArea.append("=== Test Home Page Content ===\n");
            testAPI("/content/page/home/lang/fr", textArea);
        });
        
        testConfigBtn.addActionListener(e -> {
            textArea.append("=== Test Site Configuration ===\n");
            testAPI("/content/config", textArea);
        });
        
        testDDBtn.addActionListener(e -> {
            textArea.append("=== Test Base de données ===\n");
            textArea.append("Ouvrir: http://localhost:8080/h2-console\n");
            textArea.append("JDBC URL: jdbc:h2:mem:osmausiadb\n");
            textArea.append("User: sa (pas de mot de passe)\n");
        });
        
        clearBtn.addActionListener(e -> textArea.setText(""));
        
        buttonPanel.add(testHealthBtn);
        buttonPanel.add(testHomeBtn);
        buttonPanel.add(testConfigBtn);
        buttonPanel.add(testDDBtn);
        buttonPanel.add(clearBtn);
        
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JPanel createLinksPanel() {
        JPanel panel = new JPanel(new GridLayout(5, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JButton apiBtn = createLinkButton("🌐 API Backend", "http://localhost:8080/api");
        JButton h2Btn = createLinkButton("🗄️ Console H2", "http://localhost:8080/h2-console");
        JButton frontendBtn = createLinkButton("🚀 Frontend React", "http://localhost:5173");
        JButton adminApiBtn = createLinkButton("⚙️ API Content", "http://localhost:8080/api/content");
        JButton gitBtn = createLinkButton("📚 Documentation", "#");
        
        panel.add(apiBtn);
        panel.add(h2Btn);
        panel.add(frontendBtn);
        panel.add(adminApiBtn);
        panel.add(gitBtn);
        
        return panel;
    }
    
    private JButton createLinkButton(String text, String url) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.PLAIN, 14));
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.addActionListener(e -> openBrowser(url));
        return button;
    }
    
    // ====== MÉTHODES D'ACTION ======
    
    private void loadContent(String page, String section, Map<String, JComponent> fields) {
        new Thread(() -> {
            try {
                HttpClient client = HttpClient.newHttpClient();
                HttpRequest request = HttpRequest.newBuilder()
                        .uri(URI.create(API_BASE_URL + "/page/" + page + "/section/" + section + "/lang/fr"))
                        .GET()
                        .build();
                
                HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
                
                if (response.statusCode() == 200) {
                    String json = response.body();
                    // TODO: Parser le JSON et remplir les champs
                    SwingUtilities.invokeLater(() -> {
                        JOptionPane.showMessageDialog(this, 
                            "Contenu chargé pour " + page + " / " + section,
                            "Succès",
                            JOptionPane.INFORMATION_MESSAGE);
                    });
                } else {
                    SwingUtilities.invokeLater(() -> {
                        JOptionPane.showMessageDialog(this, 
                            "Erreur lors du chargement: " + response.statusCode(),
                            "Erreur",
                            JOptionPane.ERROR_MESSAGE);
                    });
                }
            } catch (Exception e) {
                SwingUtilities.invokeLater(() -> {
                    JOptionPane.showMessageDialog(this, 
                        "Erreur: " + e.getMessage(),
                        "Erreur",
                        JOptionPane.ERROR_MESSAGE);
                });
            }
        }).start();
    }
    
    private void saveContent(String page, String section, Map<String, JComponent> fields) {
        new Thread(() -> {
            try {
                // Construire l'objet JSON à partir des champs
                Map<String, String> data = new HashMap<>();
                data.put("page", page);
                data.put("section", section);
                data.put("language", "fr");
                
                for (Map.Entry<String, JComponent> entry : fields.entrySet()) {
                    String value = "";
                    if (entry.getValue() instanceof JTextField) {
                        value = ((JTextField) entry.getValue()).getText();
                    } else if (entry.getValue() instanceof JTextArea) {
                        value = ((JTextArea) entry.getValue()).getText();
                    }
                    data.put(entry.getKey(), value);
                }
                
                // Convertir en JSON (simplifié)
                String json = "{" + data.entrySet().stream()
                    .map(e -> "\"" + e.getKey() + "\":\"" + e.getValue().replace("\"", "\\\"") + "\"")
                    .reduce((a, b) -> a + "," + b)
                    .orElse("") + "}";
                
                HttpClient client = HttpClient.newHttpClient();
                HttpRequest request = HttpRequest.newBuilder()
                        .uri(URI.create(API_BASE_URL + "/section"))
                        .header("Content-Type", "application/json")
                        .POST(HttpRequest.BodyPublishers.ofString(json))
                        .build();
                
                HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
                
                if (response.statusCode() == 200 || response.statusCode() == 201) {
                    SwingUtilities.invokeLater(() -> {
                        JOptionPane.showMessageDialog(this, 
                            "Contenu sauvegardé pour " + page + " / " + section,
                            "Succès",
                            JOptionPane.INFORMATION_MESSAGE);
                    });
                } else {
                    SwingUtilities.invokeLater(() -> {
                        JOptionPane.showMessageDialog(this, 
                            "Erreur lors de la sauvegarde: " + response.statusCode(),
                            "Erreur",
                            JOptionPane.ERROR_MESSAGE);
                    });
                }
            } catch (Exception e) {
                SwingUtilities.invokeLater(() -> {
                    JOptionPane.showMessageDialog(this, 
                        "Erreur: " + e.getMessage(),
                        "Erreur",
                        JOptionPane.ERROR_MESSAGE);
                });
            }
        }).start();
    }
    
    private void loadAllContent() {
        JOptionPane.showMessageDialog(this, 
            "Chargement de tout le contenu depuis l'API...",
            "Chargement",
            JOptionPane.INFORMATION_MESSAGE);
        // TODO: Implémenter le chargement de toutes les sections
    }
    
    private void saveAllContent() {
        JOptionPane.showMessageDialog(this, 
            "Sauvegarde de tout le contenu vers l'API...",
            "Sauvegarde",
            JOptionPane.INFORMATION_MESSAGE);
        // TODO: Implémenter la sauvegarde de toutes les sections
    }
    
    private void refreshFrontend() {
        try {
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("http://localhost:5173"))
                    .GET()
                    .build();
            
            client.send(request, HttpResponse.BodyHandlers.ofString());
            
            SwingUtilities.invokeLater(() -> {
                JOptionPane.showMessageDialog(this, 
                    "Frontend rafraîchi. Actualisez la page dans votre navigateur.",
                    "Rafraîchissement",
                    JOptionPane.INFORMATION_MESSAGE);
            });
        } catch (Exception e) {
            SwingUtilities.invokeLater(() -> {
                JOptionPane.showMessageDialog(this, 
                    "Le frontend n'est pas accessible. Assurez-vous qu'il est en cours d'exécution.",
                    "Erreur",
                    JOptionPane.WARNING_MESSAGE);
            });
        }
    }
    
    private void showAddValueDialog() {
        JDialog dialog = new JDialog(this, "Ajouter une valeur", true);
        dialog.setSize(400, 300);
        dialog.setLocationRelativeTo(this);
        
        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        panel.add(new JLabel("Titre:"));
        JTextField titleField = new JTextField();
        panel.add(titleField);
        
        panel.add(new JLabel("Description:"));
        JTextArea descArea = new JTextArea(3, 20);
        panel.add(new JScrollPane(descArea));
        
        panel.add(new JLabel("Image URL:"));
        JTextField imageField = new JTextField();
        panel.add(imageField);
        
        panel.add(new JLabel("Couleur:"));
        JTextField colorField = new JTextField("#4caf50");
        panel.add(colorField);
        
        panel.add(new JLabel("Icône:"));
        JTextField iconField = new JTextField("🌿");
        panel.add(iconField);
        
        JButton saveBtn = new JButton("Ajouter");
        JButton cancelBtn = new JButton("Annuler");
        
        saveBtn.addActionListener(e -> {
            // TODO: Sauvegarder la nouvelle valeur
            dialog.dispose();
        });
        
        cancelBtn.addActionListener(e -> dialog.dispose());
        
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(saveBtn);
        buttonPanel.add(cancelBtn);
        
        dialog.setLayout(new BorderLayout());
        dialog.add(panel, BorderLayout.CENTER);
        dialog.add(buttonPanel, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }
    
    private void loadValues(JTable table) {
        JOptionPane.showMessageDialog(this, 
            "Chargement des valeurs depuis l'API...",
            "Chargement",
            JOptionPane.INFORMATION_MESSAGE);
        // TODO: Implémenter le chargement des valeurs dans la table
    }
    
    private void saveValues(JTable table) {
        JOptionPane.showMessageDialog(this, 
            "Sauvegarde des valeurs vers l'API...",
            "Sauvegarde",
            JOptionPane.INFORMATION_MESSAGE);
        // TODO: Implémenter la sauvegarde des valeurs
    }
    
    private void deleteSelectedValue(JTable table) {
        int row = table.getSelectedRow();
        if (row >= 0) {
            int confirm = JOptionPane.showConfirmDialog(this,
                "Voulez-vous vraiment supprimer cette valeur ?",
                "Confirmation",
                JOptionPane.YES_NO_OPTION);
            
            if (confirm == JOptionPane.YES_OPTION) {
                // TODO: Supprimer la valeur
            }
        } else {
            JOptionPane.showMessageDialog(this,
                "Veuillez sélectionner une valeur à supprimer.",
                "Aucune sélection",
                JOptionPane.WARNING_MESSAGE);
        }
    }
    
    private void previewValues() {
        openBrowser("http://localhost:5173/#values");
    }
    
    private void loadSiteConfig() {
        new Thread(() -> {
            try {
                HttpClient client = HttpClient.newHttpClient();
                HttpRequest request = HttpRequest.newBuilder()
                        .uri(URI.create(API_BASE_URL + "/config"))
                        .GET()
                        .build();
                
                HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
                
                if (response.statusCode() == 200) {
                    SwingUtilities.invokeLater(() -> {
                        JOptionPane.showMessageDialog(this, 
                            "Configuration chargée depuis l'API",
                            "Succès",
                            JOptionPane.INFORMATION_MESSAGE);
                    });
                    // TODO: Parser le JSON et remplir les champs
                }
            } catch (Exception e) {
                SwingUtilities.invokeLater(() -> {
                    JOptionPane.showMessageDialog(this, 
                        "Erreur: " + e.getMessage(),
                        "Erreur",
                        JOptionPane.ERROR_MESSAGE);
                });
            }
        }).start();
    }
    
    private void saveSiteConfig() {
        JOptionPane.showMessageDialog(this, 
            "Sauvegarde de la configuration vers l'API...",
            "Sauvegarde",
            JOptionPane.INFORMATION_MESSAGE);
        // TODO: Implémenter la sauvegarde de la configuration
    }
    
    private void resetSiteConfig() {
        int confirm = JOptionPane.showConfirmDialog(this,
            "Voulez-vous vraiment réinitialiser la configuration aux valeurs par défaut ?",
            "Confirmation",
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            // TODO: Réinitialiser les champs aux valeurs par défaut
        }
    }
    
    private void previewSiteWithConfig() {
        openBrowser("http://localhost:5173");
        JOptionPane.showMessageDialog(this,
            "Le site s'ouvre dans votre navigateur. Actualisez la page pour voir les modifications.",
            "Prévisualisation",
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void chooseColor(JTextField colorField) {
        Color initialColor = Color.decode(colorField.getText());
        Color color = JColorChooser.showDialog(this, "Choisir une couleur", initialColor);
        if (color != null) {
            String hex = String.format("#%02x%02x%02x", 
                color.getRed(), color.getGreen(), color.getBlue());
            colorField.setText(hex);
        }
    }
    
    private void testAPI(String endpoint, JTextArea textArea) {
        new Thread(() -> {
            try {
                HttpClient client = HttpClient.newHttpClient();
                HttpRequest request = HttpRequest.newBuilder()
                        .uri(URI.create("http://localhost:8080/api" + endpoint))
                        .GET()
                        .build();
                
                HttpResponse<String> response = client.send(request, 
                        HttpResponse.BodyHandlers.ofString());
                
                SwingUtilities.invokeLater(() -> {
                    textArea.append("Status: " + response.statusCode() + "\n");
                    textArea.append("Response: " + response.body() + "\n");
                    textArea.append("--------------------------------\n");
                });
                
            } catch (Exception e) {
                SwingUtilities.invokeLater(() -> {
                    textArea.append("ERREUR: " + e.getMessage() + "\n");
                });
            }
        }).start();
    }
    
    private void openBrowser(String url) {
        try {
            if (Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Desktop.Action.BROWSE)) {
                Desktop.getDesktop().browse(new URI(url));
            } else {
                JOptionPane.showMessageDialog(this,
                    "Ouvrez manuellement: " + url,
                    "Ouvrir le navigateur",
                    JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                "Erreur: " + e.getMessage(),
                "Erreur",
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            AdminApp app = new AdminApp();
            app.setVisible(true);
        });
    }
}