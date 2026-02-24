package components.Article;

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

import dao.ArticleDAO;
import gui.CreateOrEditArticle;
import model.Article;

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

        ArticleDAO articleDAO = new ArticleDAO();

        // -------------------------
        // Modifier
        // -------------------------
        editButton.addActionListener(e -> {

            int row = table.getSelectedRow();

            String reference = table.getValueAt(row, 0).toString();
            String designation = table.getValueAt(row, 1).toString();
            int upet = Integer.parseInt(table.getValueAt(row, 2).toString());
            int stock = Integer.parseInt(table.getValueAt(row, 3).toString());
            int supplierId = Integer.parseInt(table.getValueAt(row, 4).toString());
            String supplierName = table.getValueAt(row, 5).toString();
            
            
            // l'id fournisseur n'est pas dans le tableau donc on met 0 (ou récupérer autrement si nécessaire)
            Article article = new Article(reference, designation, upet, stock, supplierId, supplierName);

            fireEditingStopped();

            new CreateOrEditArticle(article, table);
        });

        // -------------------------
        // Supprimer
        // -------------------------
        deleteButton.addActionListener(e -> {

            int row = table.getSelectedRow();

            String reference = table.getValueAt(row, 0).toString();
            String designation = table.getValueAt(row, 1).toString();

            int confirm = JOptionPane.showConfirmDialog(
                    null,
                    "Voulez-vous supprimer l'article : " + designation + " ?",
                    "Confirmation de suppression",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE
            );

            if (confirm == JOptionPane.YES_OPTION) {

                fireEditingStopped();

                int result = articleDAO.delete(reference);

                if (result == 1) {

                    ((DefaultTableModel) table.getModel()).removeRow(row);

                    JOptionPane.showMessageDialog(
                            new JFrame(),
                            "Article supprimé avec succès !");
                } else {

                    JOptionPane.showMessageDialog(
                            new JFrame(),
                            "Erreur lors de la suppression de l'article",
                            "Erreur",
                            JOptionPane.ERROR_MESSAGE
                    );
                }
            }
        });
    }

    @Override
    public Component getTableCellEditorComponent(
            JTable table, Object value, boolean isSelected, int row, int column) {

        return panel;
    }

    @Override
    public Object getCellEditorValue() {
        return "";
    }
}