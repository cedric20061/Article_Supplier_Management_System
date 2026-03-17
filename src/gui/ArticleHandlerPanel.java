package gui;

import java.awt.*;
import java.util.ArrayList;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import components.Article.ButtonEditor;
import components.Table.ButtonRenderer;
import dao.SupplierDAO;
import dao.ArticleDAO;
import model.Supplier;
import model.Article;
import utils.TableUtils;

public class ArticleHandlerPanel extends JPanel {

    private JTable table;
    private JTextField searchField;
    private JComboBox<Supplier> supplierFilter;

    public static void main() {
        new ArticleHandlerPanel();
    }

    public ArticleHandlerPanel() {

        //setTitle("Gestion des fournisseurs");
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        this.add(TableUtils.createTitle("Liste des Articles"));
        createToolbar();
        createTable();
    }

    // -------------------------
    // Barre recherche + filtre + ajout
    // -------------------------
    private void createToolbar() {

        JPanel toolbar = new JPanel(new BorderLayout());
        toolbar.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        // Empêche la toolbar de grandir verticalement
        toolbar.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));

        JPanel leftPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));

        JLabel searchLabel = new JLabel("Recherche :");
        searchField = new JTextField(15);

        JLabel supplierLabel = new JLabel("Fournisseur :");

        supplierFilter = new JComboBox<>();
        supplierFilter.addItem(null); // option "Tous"

        SupplierDAO supplierDAO = new SupplierDAO();
        ArrayList<Supplier> suppliers = supplierDAO.getList();

        for (Supplier s : suppliers) {
            supplierFilter.addItem(s);
        }

        JButton searchButton = new JButton("Filtrer");

        leftPanel.add(searchLabel);
        leftPanel.add(searchField);
        leftPanel.add(supplierLabel);
        leftPanel.add(supplierFilter);
        leftPanel.add(searchButton);

        // bouton ajout
        JButton addButton = new JButton("+ Ajouter Article");

        addButton.setFont(new Font("Segoe UI", Font.BOLD, 13));
        addButton.setBackground(new Color(46, 204, 113));
        addButton.setForeground(Color.WHITE);
        addButton.setFocusPainted(false);

        addButton.addActionListener(e -> new CreateOrEditArticle(null, table));

        toolbar.add(leftPanel, BorderLayout.WEST);
        toolbar.add(addButton, BorderLayout.EAST);

        this.add(toolbar);

        searchButton.addActionListener(e -> searchArticle());
    }

    // -------------------------
    // Création du tableau
    // -------------------------
    public void createTable() {

        String[] colonnes = {"Reference", "Designation", "Upet", "Qtystock", "FournisseurID", "Fournisseur", "Actions"};

        DefaultTableModel model = new DefaultTableModel(colonnes, 0);

        table = new JTable(model);

        loadArticles();

        table.setRowHeight(35);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));

        this.add(scrollPane);

        table.getColumn("Actions").setCellRenderer(new ButtonRenderer());
        table.getColumn("Actions").setCellEditor(new ButtonEditor(new JCheckBox(), table));

        table.getColumn("Actions").setPreferredWidth(250);
        table.getColumn("Reference").setPreferredWidth(100);
        table.getColumn("Designation").setPreferredWidth(250);
        table.getColumn("Upet").setPreferredWidth(50);
        table.getColumn("Qtystock").setPreferredWidth(50);
        table.getColumn("Fournisseur").setPreferredWidth(200);
        table.getColumn("FournisseurID").setPreferredWidth(50);

    }

    // -------------------------
    // Chargement des articles
    // -------------------------
    private void loadArticles() {

        DefaultTableModel model = (DefaultTableModel) table.getModel();
        model.setRowCount(0);

        ArticleDAO dao = new ArticleDAO();
        ArrayList<Article> articles = dao.getList();

        for (Article art : articles) {

            model.addRow(new Object[]{
                    art.getReference(),
                    art.getDesignation(),
                    art.getUpet(),
                    art.getQtystock(),
                    art.getSupplierId(),
                    art.getSupplierName(),
                    "Actions"
            });
        }

        
        table.setRowHeight(35);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));

        this.add(scrollPane);

        table.getColumn("Actions").setCellRenderer(new ButtonRenderer());
        table.getColumn("Actions").setCellEditor(new ButtonEditor(new JCheckBox(), table));

        table.getColumn("Actions").setPreferredWidth(250);
        table.getColumn("Reference").setPreferredWidth(100);
        table.getColumn("Designation").setPreferredWidth(250);
        table.getColumn("Upet").setPreferredWidth(50);
        table.getColumn("Qtystock").setPreferredWidth(50);
        table.getColumn("Fournisseur").setPreferredWidth(200);
        table.getColumn("FournisseurID").setPreferredWidth(50);

    }

    // -------------------------
    // Recherche + filtre
    // -------------------------
    private void searchArticle() {

        String keyword = searchField.getText().trim().toLowerCase();
        Supplier selectedSupplier = (Supplier) supplierFilter.getSelectedItem();

        DefaultTableModel model = (DefaultTableModel) table.getModel();
        model.setRowCount(0);

        ArticleDAO dao = new ArticleDAO();
        ArrayList<Article> articles = dao.getList();

        for (Article art : articles) {

            boolean matchKeyword =
                    art.getDesignation().toLowerCase().contains(keyword);

            boolean matchSupplier =
                    selectedSupplier == null ||
                    art.getSupplierId() == selectedSupplier.getId();

            if (matchKeyword && matchSupplier) {

                model.addRow(new Object[]{
                        art.getReference(),
                        art.getDesignation(),
                        art.getUpet(),
                        art.getQtystock(),
                        art.getSupplierId(),
                        art.getSupplierName(),
                        "Actions"
                });
            }
        }
    }
}