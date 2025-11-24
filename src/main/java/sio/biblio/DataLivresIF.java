package sio.biblio;

import java.util.List;

public interface DataLivresIF {
	
	
	/**
	 * Méthode pour obtenir la liste des auteurs.
	 */
	List<Auteur> getListeAuteurs();
	
	
	/**
	 * Méthode pour obtenir la liste des livres.
	 */
	List<Livre> getListeLivres();
	
	
	/**
	 * Méthode qui ajoute un livre dans la liste des livres si l'auteur de ce livre se trouve dans
	 * la liste des auteurs
	 * @param l
	 */
	boolean saveLivre(Livre l);
	
	
	/**
	 * Méthode qui ajoute un auteur dans la liste des auteurs
	 * @param a
	 */
	void saveAuteur(Auteur a);
	
	
	/**
	 * Méthode qui renvoie le livre correspondant à un identifiant
	 * @param id
	 */
	Livre findLivreById(int id);
	
	
	/**
	 * Méthode qui renvoie le livre correspondant à un nom
	 * @param nom
	 */
	Auteur findAuteurByNom(String nom);
	
	
	/**
	 * Méthode qui renvoie les livres dont l'id de l'auteur correspond à un id donné
	 * @param auteurId
	 */
	List<Livre> findLivreByAuteurId(int auteurId);
	
	
	/**
	 * Méthode qui renvoie les livres dont le nom de l'auteur correspond à un nom donné
	 * @param nomAuteur
	 */
	List<Livre> findLivreByAuteurNom(String nomAuteur);
	
	
	/**
	 * Méthode qui renvoie le livre dont le titre correspond à un titre donné
	 * @param titreLivre
	 */
	Livre findLivreByTitre(String titreLivre);
	
	
	/**
	 * Méthode qui supprime un livre qui correspond à un id donné
	 * @param id
	 */
	boolean supprimerLivre(int id);
	
	
	/**
	 * Méthode qui affiche tout les auteurs enregistrés avec tout leurs livres enregistrés
	 */
	void afficherAuteursEtLivres();
	
}
