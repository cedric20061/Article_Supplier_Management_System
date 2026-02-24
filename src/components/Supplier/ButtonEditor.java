package components.Supplier;

import java.awt.Component;
import java.awt.FlowLayout;
import javax.swing.DefaultCellEditor;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import dao.SupplierDAO;
import gui.CreateOrEditSupplier;
import model.Supplier;

public class ButtonEditor extends DefaultCellEditor {

    protected JPanel panel;
    protected JButton editButton;
    protected JButton deleteButton;

    public ButtonEditor(JCheckBox checkBox, JTable table) {
        super(checkBox);

        panel = new JPanel(new FlowLayout());

        editButton = new JButton("Modifier");
        deleteButton = new JButton("Supprimer");

        panel.add(editButton);
        panel.add(deleteButton);
        
        SupplierDAO suppDAO = new SupplierDAO();

        editButton.addActionListener(e -> {
            int row = table.getSelectedRow();
            int id = (int)table.getValueAt(row, 0);
            String name = (String)table.getValueAt(row, 1);
            String address = (String)table.getValueAt(row, 2);
            String email = (String)table.getValueAt(row, 3);
            Supplier supp = new Supplier(id, name, address, email);
            new CreateOrEditSupplier(supp, table);
        });

        deleteButton.addActionListener(e -> {

            int row = table.getSelectedRow();
            int id = (int)table.getValueAt(row, 0);
            String name = table.getValueAt(row, 1).toString();
            int confirm = JOptionPane.showConfirmDialog(
                    null,
                    "Voulez-vous supprimer le fournisseur : " + name + " ?",
                    "Confirmation de suppression",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE
            );

            if (confirm == JOptionPane.YES_OPTION) {
                // IMPORTANT : arrêter l'édition de la cellule
                fireEditingStopped();
                int isDelete = suppDAO.delete((int) id);
                if(isDelete == 1){
                    // suppression de la ligne du tableau
                    ((DefaultTableModel) table.getModel()).removeRow(row);
                    JOptionPane.showMessageDialog(new JFrame(), "Fournisseur supprimer avec succès !");
                }else{
                    JOptionPane.showMessageDialog(new JFrame(), "Erreur lors de la suppression du fournisseur", "Dialog",
					    JOptionPane.ERROR_MESSAGE
                    );
                }
                
            }
        });
    }

    @Override
    public Component getTableCellEditorComponent(JTable table, Object value,
            boolean isSelected, int row, int column) {

        return panel;
    }

    @Override
    public Object getCellEditorValue() {
        return "";
    }
}