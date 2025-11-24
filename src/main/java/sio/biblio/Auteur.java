package sio.biblio;

/**
 * Classe représentant un auteur.
 */
public class Auteur {
	
	/**
	 * l'identifiant de l'auteur.
	 */
	private int id;
	
	/**
	 * le nom de l'auteur.
	 */
	private String nom;
	
	/**
	 * le prénom de l'auteur.
	 */
	private String prenom;
	
	
	/**
	 * Constructeur complet de la classe Auteur.
	 * @param id
	 * @param nom
	 * @param prenom
	 */
	public Auteur(int id, String nom, String prenom) {
		this.id = id;
		this.nom = nom;
		this.prenom = prenom;
	}
	
	// Getters 
	
	/** Accesseur du l'identifiant de l'auteur. */
	public int getId() {
		return id;
	}
	
	/** Accesseur du nom de l'auteur. */
	public String getNom() {
		return nom;
	}
	
	/** Accesseur du prenom de l'auteur. */
	public String getPrenom() {
		return prenom;
	}
	
	// Setters
	
	/** Modifieur de l'identifiant de l'auteur*/
	public void setId(int id) {
		this.id = id;
	}
	
	/** Modifieur du nom de l'auteur*/
	public void setNom(String nom) {
		this.nom = nom;
	}
	
	/** Modifieur du prenom de l'auteur*/
	public void setPrenom(String prenom) {
		this.prenom = prenom;
	}
	
}
