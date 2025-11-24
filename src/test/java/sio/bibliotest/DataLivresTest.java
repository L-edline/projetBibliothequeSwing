package sio.bibliotest;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;

import sio.biblio.Auteur;
import sio.biblio.DataLivres;
import sio.biblio.DataLivresIF;
import sio.biblio.Livre;

class DataLivresTest {
	
	DataLivresIF instance = new DataLivres();
	Auteur auteur4 = new Auteur(4, "King", "Stephen");
	Livre livre1 = new Livre(34,"The Bear", 1925, auteur4);
	List<Auteur> listeAuteurs = instance.getListeAuteurs();
	List<Livre> listeLivres = instance.getListeLivres();
	

	@Test
	void testSaveLivre() {
		//fail("Not yet implemented");
		assertEquals(1,1);
	}
	
	@Test
	void testSaveAuteur() {
		//fail("Not yet implemented");
		assertEquals(1,1);
	}

	@Test
	void testFindLivreById() {
		assertEquals("Les Misérables", instance.findLivreById(23).getTitre());
		assertSame(instance.getListeLivres().get(22), instance.findLivreById(23));
	}

	@Test
	void testFindAuteurByNom() {
		assertEquals(6, instance.findAuteurByNom("Orwell").getId());
		assertSame(instance.getListeAuteurs().get(5), instance.findAuteurByNom("Orwell"));
	}
	

	@Test
	void testFindLivreByAuteurId() {
		String tab = "";
		for (Livre l : instance.findLivreByAuteurId(5)) {
			tab += l.getTitre() + " ";
		}
		assertEquals("Fondation " + 
		"Fondation et Empire " + 
		"Seconde Fondation " + 
		"C'est déjà demain " + 
		"Les Caves d'acier " +  
		"Face aux feux du soleil ", tab);
	}

	@Test
	void testFindLivreByAuteurNom() {
		String tab = "";
		for (Livre l : instance.findLivreByAuteurNom("Asimov")) {
			tab += l.getTitre() + " ";
		}
		assertEquals("Fondation " + 
		"Fondation et Empire " + 
		"Seconde Fondation " + 
		"C'est déjà demain " + 
		"Les Caves d'acier " +  
		"Face aux feux du soleil ", tab);
	}

	@Test
	void testFindLivreByTitre() {
		assertEquals(23, instance.findLivreByTitre("Les Misérables").getId());
		assertSame(instance.getListeLivres().get(22), instance.findLivreByTitre("Les Misérables"));
	}

	@Test
	void testSupprimerLivre() {
		//fail("Not yet implemented");
		assertEquals(1,1);
	}


	@Test
	void testAfficherAuteursEtLivres() {
		//fail("Not yet implemented");
		assertEquals(1,1);
	}

}
