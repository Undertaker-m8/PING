package fr.osmause.controller;

import fr.osmause.DAO.UserDAO;
import fr.osmause.DAO.UserDAOImpl;
import fr.osmause.model.User;
import fr.osmause.GUI.ConnexionGUI;
import fr.osmause.GUI.LoginListener;

public class LoginController implements LoginListener {

    private final UserDAO userDAO;
    private final ConnexionGUI view;

    public LoginController() {
        this.userDAO = new UserDAOImpl();     // Impl DAO (pour l'instant en mémoire)
        this.view = new ConnexionGUI(this);     // this = LoginListener
        this.view.setVisible(true);
    }

    @Override
    public void onLoginAttempt(String identifiant, String motDePasse) {
        try {
            // Appel DAO pour authentifier
            User user = userDAO.authentifier(identifiant, motDePasse);

            // Si OK
            view.showSuccess("Bienvenue " + user.getIdentifiant() 
                             + " (" + user.getRole() + ") !");
            view.clearFields();

        } catch (Exception e) {
            // Si KO
            view.showError(e.getMessage());
        }
    }
}
