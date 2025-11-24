package sio.biblio;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe représentant les données concernant les livres et les auteurs.
 */
public class DataLivres implements DataLivresIF {
	
	/**
	 * la liste des auteurs recensés.
	 */
	private List<Auteur> listeAuteurs;
	
	/**
	 * la liste des livres recensés.
	 */
	private List<Livre> listeLivres;
	
	/**
	 * Constructeur complet de la classe DataLivres.
	 * @param listeAuteurs
	 * @param listeLivres
	 */
	public DataLivres() {
		this.listeAuteurs = new ArrayList<>();
		this.listeLivres = new ArrayList<>();
		this.genereJeuEssai();
	}
	
	/**
	 * Méthode permettant de générer un jeu d'essais composé de 10 auteurs et 33 livres.
	 */
	private void genereJeuEssai() {
		// Création des auteurs
		Auteur auteur1 = new Auteur(1, "Rowling", "J.K.");
		Auteur auteur2 = new Auteur(2, "Tolkien", "J.R.R.");
		Auteur auteur3 = new Auteur(3, "Martin", "George R.R.");
		Auteur auteur4 = new Auteur(4, "King", "Stephen");
		Auteur auteur5 = new Auteur(5, "Asimov", "Isaac");
		Auteur auteur6 = new Auteur(6, "Orwell", "George");
		Auteur auteur7 = new Auteur(7, "Hugo", "Victor");
		Auteur auteur8 = new Auteur(8, "Dumas", "Alexandre");
		Auteur auteur9 = new Auteur(9, "Camus", "Albert");
		Auteur auteur10 = new Auteur(10, "Sartre", "Jean-Paul");
		
		// Ajout des auteurs à la liste
		listeAuteurs.add(auteur1);
		listeAuteurs.add(auteur2);
		listeAuteurs.add(auteur3);
		listeAuteurs.add(auteur4);
		listeAuteurs.add(auteur5);
		listeAuteurs.add(auteur6);
		listeAuteurs.add(auteur7);
		listeAuteurs.add(auteur8);
		listeAuteurs.add(auteur9);
		listeAuteurs.add(auteur10);
		
		// Création des livres avec des ID séquentiels
		
		// Livres de J.K. Rowling (ID 1 à 4)
		listeLivres.add(new Livre(1, "Harry Potter à l'école des sorciers", 1997, auteur1));
		listeLivres.add(new Livre(2, "Harry Potter et la Chambre des Secrets", 1998, auteur1));
		listeLivres.add(new Livre(3, "Harry Potter et le Prisonnier d'Azkaban", 1999, auteur1));
		listeLivres.add(new Livre(4, "Harry Potter et la Coupe de Feu", 2000, auteur1));
		
		// Livres de J.R.R. Tolkien
		listeLivres.add(new Livre(5, "Le Hobbit", 1937, auteur2));
		listeLivres.add(new Livre(6, "Le Seigneur des Anneaux - La Communauté de l'Anneau", 1954, auteur2));
		listeLivres.add(new Livre(7, "Le Seigneur des Anneaux - Les Deux Tours", 1954, auteur2));
		listeLivres.add(new Livre(8, "Le Seigneur des Anneaux - Le Retour du Roi", 1955, auteur2));
		
		// Livres de George R.R. Martin
		listeLivres.add(new Livre(9, "Le Trône de Fer - Le Donjon rouge", 1996, auteur3));
		listeLivres.add(new Livre(10, "Le Trône de Fer - Le Donjon de l'effroi", 1998, auteur3));
		listeLivres.add(new Livre(11, "Le Trône de Fer - La Tempête d'épées", 2000, auteur3));
		
		// Livres de Stephen King
		listeLivres.add(new Livre(12, "Ça", 1986, auteur4));
		listeLivres.add(new Livre(13, "Shining", 1977, auteur4));
		listeLivres.add(new Livre(14, "Misery", 1987, auteur4));
		
		// Livres de Isaac Asimov
		listeLivres.add(new Livre(15, "Fondation", 1951, auteur5));
		listeLivres.add(new Livre(16, "Fondation et Empire", 1952, auteur5));
		listeLivres.add(new Livre(17, "Seconde Fondation", 1953, auteur5));
		listeLivres.add(new Livre(18, "C'est déjà demain", 1951, auteur5));
		listeLivres.add(new Livre(19, "Les Caves d'acier", 1954, auteur5));
		listeLivres.add(new Livre(20, "Face aux feux du soleil", 1957, auteur5));
		
		// Livres de George Orwell
		listeLivres.add(new Livre(21, "1984", 1949, auteur6));
		listeLivres.add(new Livre(22, "La Ferme des animaux", 1945, auteur6));
		
		// Livres de Victor Hugo
		listeLivres.add(new Livre(23, "Les Misérables", 1862, auteur7));
		listeLivres.add(new Livre(24, "Notre-Dame de Paris", 1831, auteur7));
		
		// Livres de Alexandre Dumas (ID 25 à 26)
		listeLivres.add(new Livre(25, "Les Trois Mousquetaires", 1844, auteur8));
		listeLivres.add(new Livre(26, "Le Comte de Monte-Cristo", 1844, auteur8));
		
		// Livres de Albert Camus
		listeLivres.add(new Livre(27, "L'Étranger", 1942, auteur9));
		listeLivres.add(new Livre(28, "La Peste", 1947, auteur9));
		
		// Livres de Jean-Paul Sartre
		listeLivres.add(new Livre(29, "La Nausée", 1938, auteur10));
		listeLivres.add(new Livre(30, "Huis Clos", 1944, auteur10));
		
		// Livres supplémentaires
		listeLivres.add(new Livre(31, "Le Petit Prince", 1943, new Auteur(11, "De Saint-Exupéry", "Antoine")));
		listeLivres.add(new Livre(32, "Vingt mille lieues sous les mers", 1870, new Auteur(12, "Verne", "Jules")));
		listeLivres.add(new Livre(33, "Les Fleurs du Mal", 1857, new Auteur(13, "Baudelaire", "Charles")));
	}

	/**
	 * Méthode pour obtenir la liste des auteurs.
	 */
	public List<Auteur> getListeAuteurs() {
		return listeAuteurs;
	}
	
	/**
	 * Méthode pour obtenir la liste des livres.
	 */
	public List<Livre> getListeLivres() {
		return listeLivres;
	}
	
	/**
	 * Méthode qui ajoute un livre dans la liste des livres si l'auteur de ce livre se trouve dans
	 * la liste des auteurs
	 * @param l
	 */
	public boolean saveLivre(Livre l) {
		for (Auteur auteur : listeAuteurs ) {
			if (l.getAuteur().getId() == auteur.getId()) {
				listeLivres.add(l);
				return true;
			}
		}
		return false;
	}
	
	/**
	 * Méthode qui ajoute un auteur dans la liste des auteurs
	 * @param a
	 */
	public void saveAuteur(Auteur a) {
		listeAuteurs.add(a);
	}
	
	/**
	 * Méthode qui renvoie le livre correspondant à un identifiant
	 * @param id
	 */
	public Livre findLivreById(int id) {
		for (Livre livre : listeLivres) {
			if (livre.getId() == id) {
				return livre;
			}
		}
		return null;
	}
	
	/**
	 * Méthode qui renvoie le livre correspondant à un nom
	 * @param nom
	 */
	public Auteur findAuteurByNom(String nom) {
		for (Auteur auteur : listeAuteurs) {
			if (auteur.getNom().equals(nom)) {
				return auteur;
			}
		}
		return null;
	}
	
	/**
	 * Méthode qui renvoie les livres dont l'id de l'auteur correspond à un id donné
	 * @param auteurId
	 */
	public List<Livre> findLivreByAuteurId(int auteurId){
		List<Livre> liste = new ArrayList<>();
		for (Livre livre : listeLivres) {
			if (livre.getAuteur().getId() == auteurId) {
				liste.add(livre);
			}
		}
		return liste;
	}
	
	/**
	 * Méthode qui renvoie les livres dont le nom de l'auteur correspond à un nom donné
	 * @param nomAuteur
	 */
	public List<Livre> findLivreByAuteurNom(String nomAuteur){
		List<Livre> liste = new ArrayList<>();
		for (Livre livre : listeLivres) {
			if (livre.getAuteur().getNom().equals(nomAuteur)) {
				liste.add(livre);
			}
		}
		return liste;
	}
	
	/**
	 * Méthode qui renvoie le livre dont le titre correspond à un titre donné
	 * @param titreLivre
	 */
	public Livre findLivreByTitre(String titreLivre){
		for (Livre livre : listeLivres) {
			if (livre.getTitre().equals(titreLivre)) {
				return livre;
			}
		}
		return null;
	}
	
	/**
	 * Méthode qui supprime un livre qui correspond à un id donné
	 * @param id
	 */
	public boolean supprimerLivre(int id){
		for (Livre livre : listeLivres) {
			if (livre.getId() == id) {
				listeLivres.remove(id);
				return true;
			}
		}
		return false;
	}
	
	

	/**
	 * Méthode qui affiche tout les auteurs enregistrés avec tout leurs livres enregistrés
	 */
	public void afficherAuteursEtLivres() {
		for (Auteur auteur : listeAuteurs) {
			System.out.println("Auteur : " + auteur.getPrenom() + " " + auteur.getNom() + " |" + " Livres :");
			for (Livre livre :listeLivres){
				if(livre .getAuteur().getId() == auteur.getId()){
					System.out.println(livre.getTitre() + ", publié en " + livre.getAnneePublication()) ;
				}
			}
			System.out.println();
		}
	}



}
