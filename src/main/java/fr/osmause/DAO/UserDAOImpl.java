package fr.osmause.DAO;

import fr.osmause.model.User;

public class UserDAOImpl implements UserDAO {

    public UserDAOImpl() {
        // plus tard : connexion BD, chargement config, etc.
    }

    public User authentifier(String identifiant, String motDePasse) throws Exception {
        // Implémentation simple en mémoire pour commencer
        if (identifiant == null || identifiant.isBlank()
                || motDePasse == null || motDePasse.isBlank()) {
            throw new Exception("Veuillez saisir l'identifiant et le mot de passe.");
        }

        // Ici, tu mets les identifiants autorisés en dur
        if ("admin".equals(identifiant) && "admin123".equals(motDePasse)) {
            User user = new User();
            user.setIdentifiant("admin");
            user.setMotDePasse(null);      // on évite de garder le mot de passe en mémoire
            user.setRole("ADMINISTRATOR");
            return user;
        }

        // Si aucun utilisateur valide trouvé
        throw new Exception("Identifiant ou mot de passe incorrect.");
    }
}
