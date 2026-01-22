package fr.osmause.GUI;

public class AdminAppLauncher {
    public static void main(String[] args) {
        // Lance l'application Swing Admin séparément
        javax.swing.SwingUtilities.invokeLater(() -> {
            AdminApp app = new AdminApp();
            app.setVisible(true);
            System.out.println("✅ Admin GUI démarrée avec succès");
            System.out.println("🔗 API: http://localhost:8080/api");
        });
    }
}