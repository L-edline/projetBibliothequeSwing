package sio.biblio;

import java.util.HashMap;
import java.util.Map;


public class CachingLivreRepository {

	static private CachingLivreRepository uniqueinstance;
	
	private static Map<Integer, Livre> livres;
	
	private CachingLivreRepository() {
		livres = new HashMap<Integer, Livre>();
	}
	
	public static CachingLivreRepository getInstance() {
		if (uniqueinstance == null) {
			uniqueinstance = new CachingLivreRepository();
			return uniqueinstance;
		} else {
			return uniqueinstance;
		}
	}
	
	public Livre findById(int id) {
		
		LivreDAOImpl dao = LivreDAOImpl.getInstance();

		if (livres == null) {
			Livre l = dao.findLivreById(id);
			livres.put(l.getId(), l);
			return null;
		} else {
			if (livres.containsKey(id)) {
				System.out.println("trouvé");
				return livres.get(id);
			} else {
				Livre l = dao.findLivreById(id);
				livres.put(l.getId(), l);
				System.out.println("pas trouvé");
				return l;
			}
		}
	}
	
}

