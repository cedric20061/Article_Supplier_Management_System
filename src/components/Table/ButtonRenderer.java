package components.Table;

import java.awt.Component;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.table.TableCellRenderer;

public class ButtonRenderer extends JPanel implements TableCellRenderer {

    private JButton editButton = new JButton("Modifier");
    private JButton deleteButton = new JButton("Supprimer");

    public ButtonRenderer() {
        setLayout(new FlowLayout(FlowLayout.CENTER));
        add(editButton);
        add(deleteButton);
    }

    @Override
    public Component getTableCellRendererComponent(JTable table, Object value,
            boolean isSelected, boolean hasFocus, int row, int column) {

        return this;
    }
}