package sio.biblio;

/**
 * Classe représentant un livre.
 */
public class Livre {

	/**
	 * l'identifiant du livre.
	 */
	private int id;
	
	/**
	 * le titre du livre.
	 */
	private String titre;
	
	/**
	 * l'annee de publication du livre.
	 */
	private int anneePublication;
	
	/**
	 * l'auteur du livre.
	 */
	private Auteur auteur;
	
	/**
	 * Constructeur complet de la classe Livre.
	 * @param id
	 * @param titre
	 * @param anneePublication
	 * @param auteur
	 */
	public Livre(int id, String titre, int anneePublication, Auteur auteur) {
		this.id = id;
		this.titre = titre;
		this.anneePublication = anneePublication;
		this.auteur = auteur;
	}
	
	// Getters
	
	/** Accesseur de l'identifiant du livre*/
	public int getId() {
		return id;
	}
	
	/** Accesseur du titre du livre*/
	public String getTitre() {
		return titre;
	}
	
	/** Accesseur de l'annee de publication du livre*/
	public int getAnneePublication() {
		return anneePublication;
	}
	
	/** Accesseur de l'auteur du livre*/
	public Auteur getAuteur() {
		return auteur;
	}
	
	// Setters
	
	/** Modifieur de l'identifiant du livre*/
	public void setId(int id) {
		this.id = id;
	}
	
	/** Modifieur du titre du livre*/
	public void setTitre(String titre) {
		this.titre = titre;
	}
	
	/** Modifieur de l'annee de publication du livre*/
	public void setAnneePublication(int anneePublication) {
		this.anneePublication = anneePublication;
	}
	
	/** Modifieur de l'auteur du livre*/
	public void setAuteur(Auteur auteur) {
		this.auteur = auteur;
	}
	
	// Methodes
	
	/** Methode pour afficher les details du livre*/
	public void afficherDetails() {
		System.out.println(
				"identifiant : " + id + 
				" | titre : " + titre + 
				" | annee de publication : " + anneePublication + 
				" | auteur : " + auteur.getPrenom() + " " + auteur.getNom()
				);
	}
}
