package ihmswing;

import java.util.Arrays;
import java.util.Vector;

import javax.swing.table.AbstractTableModel;

import sio.biblio.DataLivresMySQL;
import sio.biblio.Livre;

public class BiblioTableModel extends AbstractTableModel {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private Vector<Object[]> data;
	private String[] title;
	private Vector<Integer> tabID;

	//Constructeur
	public BiblioTableModel(Vector<Object[]> data, String[] title){
		this.data = data;
		this.title = title;
		this.tabID = new Vector<Integer>();
	}

	//Retourne le nombre de colonnes
	public int getColumnCount() {
		return this.title.length;
	}

	//Retourne le nombre de lignes
	public int getRowCount() {
		return this.data.size();
	}

	//Retourne la valeur à l'emplacement spécifié
	public Object getValueAt(int row, int col) {
		if(col ==-1) return this.data.get(row)[0];
		return this.data.get(row)[col];
	}

	//Retourne le titre de la colonne à l'indice spécifié
	public String getColumnName(int col) {
		return this.title[col];
	}

	//Retourne vrai si la cellule est éditable : celle-ci sera donc éditable
	public boolean isCellEditable(int row, int col){
		//On appelle la méthode getValueAt qui retourne la valeur d'une cellule
		return true;
	}

	/* Pour gérer le changement de valeur du model */
	public void setValueAt(Object aValue, int row, int col) {
		this.data.get(row)[col]=aValue;
		fireTableCellUpdated(row, col);
		DataLivresMySQL dl = DataLivresMySQL.getInstance();
		int idLivre = tabID.get(row);
		String titreLivre = (String) this.data.get(row)[0];
		int anneePubliLivre = (int) this.data.get(row)[1];
		System.out.println(this.data.get(row)[2]);
		Livre newLivre = new Livre(idLivre, titreLivre, anneePubliLivre, null);
		dl.updateLivreSansAuteur(newLivre);
	}

	public Class<?> getColumnClass(int col){
		if (data.isEmpty()) {
			return Object.class;
		}
		return this.data.get(0)[col].getClass();
	}
	
	public void resetData() {
		data.clear();
		tabID.clear();
	}
	
	public void addLigne(Object[] ligne) {
		Object[] enregistrement = Arrays.copyOfRange(ligne, 1, ligne.length);
		tabID.add((Integer) ligne[0]);
		data.add(enregistrement);
	}

}
