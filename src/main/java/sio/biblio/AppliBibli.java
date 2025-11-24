package sio.biblio;

import java.sql.Connection;
import java.util.List;

public class AppliBibli {
	
	/** Classe main utilisée comme classe de tests */
	public static void main(String[] args) {
		
		/*
		DataLivresIF instance1 = new DataLivres();
		
		instance1.afficherAuteursEtLivres();
		
		// TEST DE REMOVE LIVRE
		instance1.supprimerLivre(29); // Sarte n'a qu'un livre
		
		// TEST DE LA METHODE SAVELIVRE ET DE LA METHODE SAVEAUTEUR
		Auteur auteur14 = new Auteur(14, "Hale", "Saxton");
		instance1.saveAuteur(auteur14);
		
		Livre livre1 = new Livre(34,"The Bear", 1925, auteur14);
		instance1.saveLivre(livre1);
		
		instance1.afficherAuteursEtLivres();

		// TEST DES METHODES FIND
		
		System.out.println(instance1.findLivreById(23).getTitre() + instance1.findLivreById(23)) ; // retourne : Les Misérables
		
		System.out.println(instance1.findAuteurByNom("Orwell").getId()); // retourne : 6 
		
		List<Livre> listeparid = instance1.findLivreByAuteurId(5); // retourne : les livres de Asimov (6 livres)
		for (Livre livre : listeparid) {
			livre.afficherDetails();
		}
		
		System.out.println(""); //espace
		
		List<Livre> listeparnom = instance1.findLivreByAuteurNom("Asimov"); // retourne : les mêmes livres
		for (Livre livre : listeparnom) {
			livre.afficherDetails();
		}
		
		System.out.println(instance1.findLivreByTitre("La Ferme des animaux").getAnneePublication()); // retourne : 1945
		
		// TEST DES METHODES AFFICHER
		List<Livre> listeL = instance1.getListeLivres();
		instance1.afficherLivres(listeL);
		
		List<Auteur> listeA = instance1.getListeAuteurs();
		instance1.afficherAuteurs(listeA);
		*/
		
		DataLivresMySQL dl = DataLivresMySQL.getInstance();
		
		/*
		System.out.println("Test getListeAuteurs : ");
		for (Auteur a : dl.getListeAuteurs()) {
			System.out.println(a.getNom());
		}
		System.out.println("Test Terminé");
			
		System.out.println(""); //espace
		
		System.out.println("Test getListeLivres : ");
		for (Livre l : dl.getListeLivres()) {
			System.out.println(l.getId()+ " " + l.getTitre() + " " + l.getAnneePublication() + " " + l.getAuteur().getNom());
		}
		System.out.println("Test Terminé");
		
		
		System.out.println(""); //espace
		
		System.out.println("Test saveLivre, sauvegarde du livre 12 dans la bd ");
		Auteur a = new Auteur(4, "King", "Stephen");
		Livre livre1 = new Livre(12,"The Bears", 1925, a);
		System.out.println(dl.saveLivre(livre1));
		
		
		
		System.out.println(" "); //espace
		
		System.out.println("Test saveAuteur n°11 ");
		Auteur b = new Auteur(11, "Hale", "Saxton");
		dl.saveAuteur(b);
		
		System.out.println();
		
		/*
		System.out.println(" "); //espace
		
		System.out.println("Test findLivreById avec id 1 : " + dl.findLivreById(1).getTitre());
		
		System.out.println(" "); //espace
		
		System.out.println("Test findAuteurByNom avec 'Martin' : " + dl.findAuteurByNom("Martin").getPrenom());
		
		System.out.println(" "); //espace
		
		System.out.println("Test findLivreByAuteurId avec '1' " + dl.findLivreByAuteurId(1));
		for (Livre l : dl.findLivreByAuteurId(1)) {
			System.out.println(l.getId()+ " " + l.getTitre() + " " + l.getAnneePublication() + " " + l.getAuteur().getNom());
		}
		System.out.println("Test Terminé");
		
		System.out.println(" "); //espace
		
		System.out.println("Test findLivreByAuteurNom avec 'Rowling' " + dl.findLivreByAuteurId(1));
		for (Livre l : dl.findLivreByAuteurNom("Rowling")) {
			System.out.println(l.getId()+ " " + l.getTitre() + " " + l.getAnneePublication() + " " + l.getAuteur().getNom());
		}
		System.out.println("Test Terminé");
		
		System.out.println(" "); //espace
		
		System.out.println("Test findLivreByTitre avec titre 'Le Hobbit' sorti en 1937 : " + dl.findLivreByTitre("Le Hobbit").getAnneePublication());
		
		System.out.println(" "); //espace
		
		System.out.println("Test deleteLivre en supprimant le livre 12 : " + dl.supprimerLivre(12));
		
		System.out.println(" "); //espace
		
		System.out.println("Test afficherAuteursEtLivres : ");
		dl.afficherAuteursEtLivres();
		*/
		
		/*
		Livre l1 = dl.findLivreById(13);
		System.out.println(l1 + " " + l1.getTitre() + " " + l1.getAnneePublication());
		
		Livre l2 = dl.findLivreByTitre("Le Petit Prince");
		l2.setAnneePublication(1943);
		System.out.println(l2 + " " + l2.getTitre() + " " + l2.getAnneePublication());
		
		dl.saveLivre(l1);
		*/
		
		LivreService service = LivreService.getInstance();
		
		System.out.println(service.getLivre(12) + " " + service.getLivre(10).getTitre());
		System.out.println("puis :");
		System.out.println(service.getLivre(12) + " " + service.getLivre(10).getTitre());
		System.out.println("et :");
		System.out.println(service.getLivre(2) + " " + service.getLivre(4).getTitre());
		System.out.println("enfn :");
		System.out.println(service.getLivre(2) + " " + service.getLivre(4).getTitre());
	}

	
	public void afficherLivres(List<Livre> listeL) {
		for (Livre l : listeL) {
			System.out.println("Id : " + l.getId() + 
							" | Titre : " + l.getTitre() + 
							" | Auteur : " + l.getAuteur().getPrenom() + " " + l.getAuteur().getNom() +
							" | Publié en " + l.getAnneePublication());
		}
	}

	public void afficherAuteurs(List<Auteur> listeA) {
		for (Auteur a : listeA) {
			System.out.println("Id : " + a.getId() + " | " + a.getPrenom() + " " +a.getNom()) ;
		}
	}

}
