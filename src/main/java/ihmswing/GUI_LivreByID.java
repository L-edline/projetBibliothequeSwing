package ihmswing;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import sio.biblio.DataLivresMySQL;
import sio.biblio.Livre;
import sio.biblio.Auteur;

public class GUI_LivreByID extends JFrame{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JPanel jContentPane = null;
	private JPanel recherchePane = null;
	private JPanel affichagePane = null;
	private JPanel wrapperAffichagePlane = null;
	
	private JLabel jLrecherche;
	private JTextField jTFrecherche = null;
	private JButton jBrecherche = null;
	
	private JLabel jLaffichageTitre;
	private JLabel jLaffichageAnneePubli;
	private JLabel jLaffichageAuteur;
	
	public GUI_LivreByID() {
		super("Recherche d'un livre par son ID");
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setSize(500,200);
		this.setResizable(false);
		
		jContentPane = new JPanel();
		recherchePane = new JPanel();
		affichagePane = new JPanel();
		wrapperAffichagePlane = new JPanel();
		 
		jLrecherche  = new JLabel("Rentrez l'ID du livre");
		jTFrecherche = new JTextField();
		jTFrecherche.setPreferredSize(new java.awt.Dimension(100,20));
		jBrecherche = new JButton("Rechercher");
		jBrecherche.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent jBrecherche) {
				rechercheById(Integer.parseInt(jTFrecherche.getText()));
			}
		});
		
		jLaffichageTitre = new JLabel("");
		jLaffichageAnneePubli = new JLabel("");
		jLaffichageAuteur = new JLabel("");
		
		/* LAYOUT */
		jContentPane.setLayout(new GridLayout(2,1));
		wrapperAffichagePlane.setLayout(new FlowLayout(FlowLayout.CENTER));
		affichagePane.setLayout(new GridLayout(3,1));
		
		/* ASSEMBLAGE */
		recherchePane.add(jLrecherche);
		recherchePane.add(jTFrecherche);
		recherchePane.add(jBrecherche);
		jContentPane.add(recherchePane);
		
		affichagePane.add(jLaffichageTitre);
		affichagePane.add(jLaffichageAnneePubli);
		affichagePane.add(jLaffichageAuteur);
		wrapperAffichagePlane.add(affichagePane);
		jContentPane.add(wrapperAffichagePlane);
		
		this.add(jContentPane);
	}
	
	private void rechercheById(int id) {
		DataLivresMySQL dl = DataLivresMySQL.getInstance();
		Livre livre = dl.findLivreById(id);
		String titre = livre.getTitre();
		int anneePubli = livre.getAnneePublication();
		String auteur = livre.getAuteur().getPrenom() + " " + livre.getAuteur().getNom();
		jLaffichageTitre.setText("Titre : " + titre);
		jLaffichageAnneePubli.setText("Annee de publication " + anneePubli);
		jLaffichageAuteur.setText("Auteur " + auteur);
	};

}
	