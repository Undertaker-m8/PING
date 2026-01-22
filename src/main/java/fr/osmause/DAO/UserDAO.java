package fr.osmause.DAO;

import fr.osmause.model.User;

public interface UserDAO {

    /**
     * Tente d'authentifier un utilisateur à partir de son identifiant et mot de passe.
     *
     * @param identifiant identifiant saisi (login)
     * @param motDePasse mot de passe saisi
     * @return un objet User si l’authentification réussit
     * @throws Exception si les identifiants sont invalides ou en cas d’erreur
     */
    User authentifier(String identifiant, String motDePasse) throws Exception;

    // Plus tard tu pourras ajouter :
    // User trouverParId(int id) throws Exception;
    // void creer(User user) throws Exception;
    // void mettreAJour(User user) throws Exception;
    // void supprimer(int id) throws Exception;
}
