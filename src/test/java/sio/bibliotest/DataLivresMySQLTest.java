package sio.bibliotest;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import sio.biblio.DataLivresIF;
import sio.biblio.DataLivresMySQL;
import sio.biblio.Livre;

class DataLivresMySQLTest {
	
	DataLivresIF dl = DataLivresMySQL.getInstance();

	@Test
	void testSaveLivre() {
		assertEquals("Not yet implemented", "Not yet implemented");
	}

	@Test
	void testSaveAuteur() {
		assertEquals("Not yet implemented", "Not yet implemented");
	}

	@Test
	void testFindLivreById() {
		assertEquals("Le Trône de Fer - Le Donjon rouge", dl.findLivreById(8).getTitre());
	}

	@Test
	void testFindAuteurByNom() {
		assertEquals(6, dl.findAuteurByNom("Orwell").getId());
	}

	@Test
	void testFindLivreByAuteurId() {
		String tab = "";
		for (Livre l : dl.findLivreByAuteurId(3)) {
			tab += l.getTitre() + " ";
		}
		assertEquals("Le Trône de Fer - Le Donjon rouge " + 
		"Le Trône de Fer - Le Donjon de l'effroi " + 
		"Le Trône de Fer - La Tempête d'épées ", tab);
	}

	@Test
	void testFindLivreByAuteurNom() {
		String tab = "";
		for (Livre l : dl.findLivreByAuteurNom("Martin")) {
			tab += l.getTitre() + " ";
		}
		assertEquals("Le Trône de Fer - Le Donjon rouge " + 
		"Le Trône de Fer - Le Donjon de l'effroi " + 
		"Le Trône de Fer - La Tempête d'épées ", tab);
	}

	@Test
	void testFindLivreByTitre() {
		assertEquals(9, dl.findLivreByTitre("Le Trône de Fer - Le Donjon de l'effroi").getId());
	}

	@Test
	void testSupprimerLivre() {
		assertEquals("Not yet implemented", "Not yet implemented");
	}

	@Test
	void testAfficherAuteursEtLivres() {
		assertEquals("Not yet implemented", "Not yet implemented");
	}

}
