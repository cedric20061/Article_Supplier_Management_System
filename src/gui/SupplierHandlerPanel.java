package gui;

import java.awt.*;
import java.util.ArrayList;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import components.Supplier.ButtonEditor;
import components.Table.ButtonRenderer;
import dao.SupplierDAO;
import model.Supplier;
import utils.TableUtils;

public class SupplierHandlerPanel extends JPanel {

    private JTable table;
    private JTextField searchField;

    public static void main() {
        new SupplierHandlerPanel();
    }

    public SupplierHandlerPanel() {

        //setTitle("Gestion des fournisseurs");
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        this.add(TableUtils.createTitle("Liste des Fournisseurs"));
        createToolbar();
        createTable();
    }

    // -------------------------
    // Barre recherche + ajout
    // -------------------------
    private void createToolbar() {

        JPanel toolbar = new JPanel(new BorderLayout());
        toolbar.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        // Empêche la toolbar de grandir verticalement
        toolbar.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));

        JLabel searchLabel = new JLabel("Recherche :");
        searchField = new JTextField(20);
        JButton searchButton = new JButton("Rechercher");

        searchPanel.add(searchLabel);
        searchPanel.add(searchField);
        searchPanel.add(searchButton);

        JButton addButton = new JButton("+ Ajouter fournisseur");

        addButton.setFont(new Font("Segoe UI", Font.BOLD, 13));
        addButton.setBackground(new Color(46, 204, 113));
        addButton.setForeground(Color.WHITE);
        addButton.setFocusPainted(false);

        addButton.addActionListener(e -> {
            new CreateOrEditSupplier(null, table);
        });

        toolbar.add(searchPanel, BorderLayout.WEST);
        toolbar.add(addButton, BorderLayout.EAST);

        this.add(toolbar);

        searchButton.addActionListener(e -> searchSupplier());
    }
    // -------------------------
    // Création du tableau
    // -------------------------
    public void createTable() {

        String[] colonnes = {"ID", "Name", "Adresse", "Email", "Actions"};

        DefaultTableModel model = new DefaultTableModel(colonnes, 0);

        SupplierDAO suppDao = new SupplierDAO();
        ArrayList<Supplier> suppliers = suppDao.getList();

        for (Supplier supp : suppliers) {

            model.addRow(new Object[]{
                    supp.getId(),
                    supp.getName(),
                    supp.getAddress(),
                    supp.getEmail(),
                    "Actions"
            });
        }

        table = new JTable(model);

        table.setRowHeight(35);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));

        JScrollPane scrollPane = new JScrollPane(table);

        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));

        this.add(scrollPane);

        table.getColumn("Actions").setCellRenderer(new ButtonRenderer());
        table.getColumn("Actions").setCellEditor(new ButtonEditor(new JCheckBox(), table));

        table.getColumn("Actions").setPreferredWidth(250);
        table.getColumn("ID").setPreferredWidth(50);
        table.getColumn("Name").setPreferredWidth(150);
        table.getColumn("Adresse").setPreferredWidth(250);
        table.getColumn("Email").setPreferredWidth(200);
    }

    // -------------------------
    // Recherche fournisseur
    // -------------------------
    private void searchSupplier() {

        String keyword = searchField.getText().trim().toLowerCase();

        DefaultTableModel model = (DefaultTableModel) table.getModel();

        model.setRowCount(0);

        SupplierDAO dao = new SupplierDAO();
        ArrayList<Supplier> suppliers = dao.getList();

        for (Supplier supp : suppliers) {

            if (supp.getName().toLowerCase().contains(keyword)
                    || supp.getEmail().toLowerCase().contains(keyword)) {

                model.addRow(new Object[]{
                        supp.getId(),
                        supp.getName(),
                        supp.getAddress(),
                        supp.getEmail(),
                        "Actions"
                });
            }
        }
    }
}