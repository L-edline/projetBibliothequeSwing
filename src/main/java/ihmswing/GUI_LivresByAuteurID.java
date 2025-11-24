package ihmswing;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.Vector;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.event.TableModelEvent;

import sio.biblio.DataLivresMySQL;
import sio.biblio.Livre;

public class GUI_LivresByAuteurID extends JFrame {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JPanel jContentPane = null;
	private JPanel recherchePane = null;
	private JPanel affichagePane = null;
	
	private JLabel jLrecherche;
	private JTextField jTFrecherche = null;
	private JButton jBrecherche = null;
	
	BiblioTableModel monmodel;

	public GUI_LivresByAuteurID() {
		super("Recherche des livres d'un auteur par son ID");
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setSize(500,200);
		//this.setResizable(false);
		
		String[] entetes = {"Titre", "Annee de publication", "Auteur"};
		Vector<Object[]> donnees = new Vector<Object[]>() ;
		
		
		monmodel = new BiblioTableModel(donnees, entetes);
		monmodel.addTableModelListener(new BiblioTableListener());
		JTable grille = new JTable(monmodel); 
		
		jContentPane = new JPanel();
		recherchePane = new JPanel();
		affichagePane = new JPanel();
		
		jLrecherche  = new JLabel("Rentrez l'ID de l'auteur");
		jTFrecherche = new JTextField();
		jTFrecherche.setPreferredSize(new java.awt.Dimension(100,20));
		jBrecherche = new JButton("Rechercher");
		jBrecherche.addActionListener( (ActionEvent e) -> {
			rechercheByID(Integer.parseInt(jTFrecherche.getText()));
		});
		
		/* LAYOUT */
		jContentPane.setLayout(new BorderLayout());
		affichagePane.setLayout(new BorderLayout());
		
		/* ASSEMBLAGE */
		recherchePane.add(jLrecherche);
		recherchePane.add(jTFrecherche);
		recherchePane.add(jBrecherche);
		jContentPane.add(recherchePane, BorderLayout.NORTH);
		
		affichagePane.add(grille.getTableHeader(), BorderLayout.NORTH);
		affichagePane.add(grille, BorderLayout.CENTER); 
		jContentPane.add(affichagePane, BorderLayout.CENTER);
		
		this.add(jContentPane);
		
	}
	

	private void rechercheByID(int id) {
		DataLivresMySQL dl = DataLivresMySQL.getInstance();
		List<Livre> livres = dl.findLivreByAuteurId(id);
		monmodel.resetData();
		
		for (Livre livre : livres) {
			Object[] ligne = {livre.getId(), livre.getTitre() , livre.getAnneePublication(), livre.getAuteur().getPrenom() + " " + livre.getAuteur().getNom()};
			monmodel.addLigne(ligne);
		}
		monmodel.fireTableDataChanged();
	}
	
}

