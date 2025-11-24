package sio.biblio;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DataLivresMySQL implements DataLivresIF {
	
	static private DataLivresMySQL uniqueinstance;
	private String url;
	private String user; 
	private String password; 
	
	private DataLivresMySQL(String url, String user, String password) {
		this.url = url;
		this.user = user;
		this.password = password;
	}
	
	private DataLivresMySQL() {
		url = "jdbc:mysql://localhost:3306/dblivre"; // URL de connexion
		user = "sio"; // Nom d'utilisateur de la base de données
		password = "slam"; // Mot de passe de la base de données
	}
	
	public Connection getConnexion() {
		
		try {
			// Établissement de la connexion
			Connection connection = DriverManager.getConnection(url, user,password);
		 	//System.out.println("Connexion réussie !");
		 	return connection;
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
		
	}

	public static DataLivresMySQL getInstance() {
		if (uniqueinstance == null) {
			uniqueinstance = new DataLivresMySQL();
			return uniqueinstance;
		} else {
			return uniqueinstance;
		}
	}
	
	@Override
	public List<Auteur> getListeAuteurs() {
		List<Auteur> listeA = new ArrayList<>();
		Connection conn = getConnexion();
		String sql = "SELECT * FROM auteurs";
		try {
			PreparedStatement pstmt = conn.prepareStatement(sql);
			
			ResultSet rs = pstmt.executeQuery();
			
			while (rs.next()) {
				listeA.add(new Auteur(rs.getInt("id"), rs.getString("nom"), rs.getString("prenom")));
			}
			return listeA;
			
		} catch (SQLException e) {
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public List<Livre> getListeLivres() {
		List<Livre> listeL = new ArrayList<>();
		Connection conn = getConnexion();
		String sql = "SELECT * FROM livres INNER JOIN auteurs ON auteur = auteurs.id";
		try {
			PreparedStatement pstmt = conn.prepareStatement(sql);
			
			ResultSet rs = pstmt.executeQuery();
			
			while (rs.next()) {
				listeL.add(new Livre(
						rs.getInt("id"), 
						rs.getString("titre"), 
						rs.getInt("anneePublication"),
						new Auteur(rs.getInt("auteurs.id"), rs.getString("nom"), rs.getString("prenom"))));
			}
			return listeL;
			
		} catch (SQLException e) {
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public boolean saveLivre(Livre l) {
		if (findLivreById(l.getId()) == null) {
			return insertLivre(l);
		} else {
			return updateLivre(l);
		}
		
	}
	
	@Override
	public void saveAuteur(Auteur a) {
		if (findAuteurById(a.getId()) == null) {
			insertAuteur(a);
		} else {
			updateAuteur(a);
		}
		
	}

	@Override
	public Livre findLivreById(int id) {
		Connection conn = getConnexion();
		String sql = "SELECT * FROM livres INNER JOIN auteurs ON livres.auteur = auteurs.id WHERE livres.id = ?";
		try {
			PreparedStatement pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, id);
			
			ResultSet rs = pstmt.executeQuery();
			
			while (rs.next()) {
				return new Livre(
						rs.getInt("id"), 
						rs.getString("titre"), 
						rs.getInt("anneePublication"), 
						new Auteur(rs.getInt("auteurs.id"), rs.getString("nom"), rs.getString("prenom")));
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
			return null;
		}
		return null;
	}

	@Override
	public Auteur findAuteurByNom(String nom) {
		Connection conn = getConnexion();
		String sql = "SELECT * FROM auteurs WHERE nom = ? ";
		try {
			PreparedStatement pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, nom);
			
			ResultSet rs = pstmt.executeQuery();
			
			while (rs.next()) {
				return new Auteur(rs.getInt("id"), rs.getString("nom"), rs.getString("prenom"));
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
			return null;
		}
		return null;
	}
	
	public Auteur findAuteurById(int id) {
		Connection conn = getConnexion();
		String sql = "SELECT * FROM auteurs WHERE id = ? ";
		try {
			PreparedStatement pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, id);
			
			ResultSet rs = pstmt.executeQuery();
			
			while (rs.next()) {
				return new Auteur(rs.getInt("id"), rs.getString("nom"), rs.getString("prenom"));
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
			return null;
		}
		return null;
	}

	@Override
	public List<Livre> findLivreByAuteurId(int auteurId) {
		List<Livre> listeL2 = new ArrayList<>();
		Connection conn = getConnexion();
		String sql = "SELECT * FROM livres INNER JOIN auteurs ON auteur = auteurs.id WHERE auteurs.id = ?";
		try {
			PreparedStatement pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, auteurId);
			
			ResultSet rs = pstmt.executeQuery();
			
			while (rs.next()) {
				listeL2.add(new Livre(
						rs.getInt("id"), 
						rs.getString("titre"), 
						rs.getInt("anneePublication"),
						new Auteur(rs.getInt("auteurs.id"), rs.getString("nom"), rs.getString("prenom"))));
			}
			return listeL2;
			
		} catch (SQLException e) {
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public List<Livre> findLivreByAuteurNom(String nomAuteur) {
		List<Livre> listeL2 = new ArrayList<>();
		Connection conn = getConnexion();
		String sql = "SELECT * FROM livres INNER JOIN auteurs ON auteur = auteurs.id WHERE auteurs.nom = ?";
		try {
			PreparedStatement pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, nomAuteur);
			
			ResultSet rs = pstmt.executeQuery();
			
			while (rs.next()) {
				listeL2.add(new Livre(
						rs.getInt("id"), 
						rs.getString("titre"), 
						rs.getInt("anneePublication"),
						new Auteur(rs.getInt("auteurs.id"), rs.getString("nom"), rs.getString("prenom"))));
			}
			return listeL2;
			
		} catch (SQLException e) {
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public Livre findLivreByTitre(String titreLivre) {
		Connection conn = getConnexion();
		String sql = "SELECT * FROM livres INNER JOIN auteurs ON livres.auteur = auteurs.id WHERE livres.titre = ?";
		try {
			PreparedStatement pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, titreLivre);
			
			ResultSet rs = pstmt.executeQuery();
			
			while (rs.next()) {
				return new Livre(
						rs.getInt("id"), 
						rs.getString("titre"), 
						rs.getInt("anneePublication"), 
						new Auteur(rs.getInt("auteurs.id"), rs.getString("nom"), rs.getString("prenom")));
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
			return null;
		}
		return null;
	}

	@Override
	public boolean supprimerLivre(int id) {
		Connection conn = getConnexion();
		String sql = "DELETE FROM livres WHERE livres.id = ?";
		try {
			PreparedStatement pstmt = conn.prepareStatement(sql);
			
			pstmt.setInt(1, id);
			
			pstmt.executeUpdate();
			
			return true;
			
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}


	@Override
	public void afficherAuteursEtLivres() {
		List<Auteur> listeA = new ArrayList<>();
		
		Connection conn = getConnexion();
		String sql = "SELECT * FROM livres INNER JOIN auteurs ON auteur = auteurs.id";
		try {
			PreparedStatement pstmt = conn.prepareStatement(sql);
			
			ResultSet rs = pstmt.executeQuery();
			
			while (rs.next()) {
				listeA.add(new Auteur(rs.getInt("id"), rs.getString("nom"), rs.getString("prenom")));
			}
			
			for (Auteur a : listeA) {
				String sqlLivre = "SELECT * FROM livres WHERE auteur = ? ";
				PreparedStatement pstmtLIVRE = conn.prepareStatement(sqlLivre);
				pstmtLIVRE.setInt(1, a.getId());
				
				ResultSet rsLIVRE = pstmtLIVRE.executeQuery();
				System.out.println("Auteur : " + a.getPrenom() + " " + a.getNom() + " | Livres :");
				while (rsLIVRE.next()) {
	 
					System.out.println(rsLIVRE.getString("titre"));
					System.out.println(rsLIVRE.getInt("anneePublication"));
				}
				
				
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	private int getHighestIdAuteur() {
		Connection conn = getConnexion();
		String sql = "SELECT MAX(id) as max FROM auteurs";
		try {
			
			PreparedStatement pstmt = conn.prepareStatement(sql);
			ResultSet rs = pstmt.executeQuery();
			rs.next();
			return rs.getInt(1);
			
		} catch (SQLException e) {
			e.printStackTrace();
			return 0;
		}
	}
	
	private int getHighestIdLivre() {
		Connection conn = getConnexion();
		String sql = "SELECT MAX(id) as max FROM livres";
		try {
			
			PreparedStatement pstmt = conn.prepareStatement(sql);
			ResultSet rs = pstmt.executeQuery();
			rs.next();
			return rs.getInt(1);
			
		} catch (SQLException e) {
			e.printStackTrace();
			return 0;
		}
	}
	
	private boolean insertLivre(Livre l) {
		Connection conn = getConnexion();
		String sql = "INSERT into livres (id, titre, anneePublication, auteur) VALUES (?, ?, ?, ?)";
		try {
			PreparedStatement pstmt = conn.prepareStatement(sql);
			
			pstmt.setInt(1, getHighestIdLivre() + 1);
			pstmt.setString(2, l.getTitre());
			pstmt.setInt(3, l.getAnneePublication());
			
			if (findAuteurById(l.getAuteur().getId()) == null) {
				saveAuteur(l.getAuteur());
			}
			pstmt.setInt(4, l.getAuteur().getId());
			
			pstmt.executeUpdate();
			return true;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}
	
	public boolean updateLivre(Livre l) {
		Connection conn = getConnexion();
		String sqlUPDATE = "UPDATE livres SET titre = ? , anneePublication = ? , auteur = ? WHERE id = ?";
		try {
			PreparedStatement pstmtUPDATE = conn.prepareStatement(sqlUPDATE);
			
			pstmtUPDATE.setString(1, l.getTitre());
			pstmtUPDATE.setInt(2, l.getAnneePublication());
			
			if (findAuteurById(l.getAuteur().getId()) == null) {
				saveAuteur(l.getAuteur());
			}
			pstmtUPDATE.setInt(3, l.getAuteur().getId());
			pstmtUPDATE.setInt(4, l.getId());
			
			pstmtUPDATE.executeUpdate();
			
			return true;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}
	
	public boolean updateLivreSansAuteur(Livre l) {
		Connection conn = getConnexion();
		String sqlUPDATE = "UPDATE livres SET titre = ? , anneePublication = ? WHERE id = ?";
		try {
			PreparedStatement pstmtUPDATE = conn.prepareStatement(sqlUPDATE);
			
			pstmtUPDATE.setString(1, l.getTitre());
			pstmtUPDATE.setInt(2, l.getAnneePublication());
			
			pstmtUPDATE.setInt(3, l.getId());
			
			pstmtUPDATE.executeUpdate();
			
			return true;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}
	
	private void insertAuteur(Auteur a) {
		Connection conn = getConnexion();
		String sql = "INSERT into auteurs (id, nom, prenom) VALUES (?, ?, ?)";
		try {
			PreparedStatement pstmt = conn.prepareStatement(sql);
			
			pstmt.setInt(1, getHighestIdAuteur() + 1);
			pstmt.setString(2, a.getNom());
			pstmt.setString(3, a.getPrenom());
			
			pstmt.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();

		}
	}
	
	private void updateAuteur(Auteur a) {
		Connection conn = getConnexion();
		String sqlUPDATE = "UPDATE auteurs SET nom = ? , prenom = ? WHERE id = ?";
		try {
			PreparedStatement pstmtUPDATE = conn.prepareStatement(sqlUPDATE);
			
			pstmtUPDATE.setString(1, a.getNom());
			pstmtUPDATE.setString(2, a.getPrenom());
			pstmtUPDATE.setInt(3, a.getId());
			
			pstmtUPDATE.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

}
