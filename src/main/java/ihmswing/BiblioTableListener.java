package ihmswing;

import javax.swing.event.TableModelEvent;
import javax.swing.event.TableModelListener;

public class BiblioTableListener implements TableModelListener{

	public void tableChanged(TableModelEvent e) {
		if (e.getType() == TableModelEvent.UPDATE) {
			final int row = e.getFirstRow();
			final int column = e.getColumn();
			final Object value = ((BiblioTableModel)e.getSource()).getValueAt(row,
					column);
			System.out.println("Ecouteur alerté : " + value +" ");
			//C'est ici que l'on peut jouer sur la persistence.
			
			
		}
	}
}
