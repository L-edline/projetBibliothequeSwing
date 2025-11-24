package sio.biblio;

public class LivreService {

	static private LivreService uniqueinstance;

	private LivreService() {}
	
	public static LivreService getInstance() {
		if (uniqueinstance == null) {
			uniqueinstance = new LivreService();
			return uniqueinstance;
		} else {
			return uniqueinstance;
		}
	}
	
	public Livre getLivre(int id) {
		CachingLivreRepository cache = CachingLivreRepository.getInstance();
		
		Livre l = cache.findById(id);
		
		return l;
	}
	
}

