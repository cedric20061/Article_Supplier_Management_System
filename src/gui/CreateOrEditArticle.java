package gui;

import components.app.LabelTextField;
import dao.ArticleDAO;
import dao.SupplierDAO;
import model.Article;
import model.Supplier;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.ArrayList;

public class CreateOrEditArticle extends JFrame {

    private LabelTextField referenceField;
    private LabelTextField designationField;
    private LabelTextField upetField;
    private LabelTextField stockField;

    private JComboBox<Supplier> supplierCombo;

    private JButton saveButton;
    private JButton cancelButton;

    private JTable table;

    private Article article;

    public CreateOrEditArticle(Article article, JTable table) {

        this.article = article;
        this.table = table;

        setTitle(article == null ? "Créer un article" : "Modifier l'article");
        setSize(400, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        initComponents();

        setVisible(true);
    }

    private void initComponents() {

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        referenceField = new LabelTextField("Référence", 20);
        designationField = new LabelTextField("Désignation", 20);
        upetField = new LabelTextField("Prix unitaire", 20);
        stockField = new LabelTextField("Stock", 20);

        panel.add(referenceField);
        panel.add(Box.createVerticalStrut(10));
        
        panel.add(designationField);
        panel.add(Box.createVerticalStrut(10));

        panel.add(upetField);
        panel.add(Box.createVerticalStrut(10));

        panel.add(stockField);
        panel.add(Box.createVerticalStrut(10));
        

        // -----------------------
        // Liste fournisseurs
        // -----------------------

        SupplierDAO supplierDAO = new SupplierDAO();
        ArrayList<Supplier> suppliers = supplierDAO.getList();

        supplierCombo = new JComboBox<>();

        for (Supplier s : suppliers) {
            supplierCombo.addItem(s);
        }

        JPanel supplierPanel = new JPanel(new BorderLayout());
        supplierPanel.add(new JLabel("Fournisseur"), BorderLayout.NORTH);
        supplierPanel.add(supplierCombo, BorderLayout.CENTER);

        panel.add(supplierPanel);
        panel.add(Box.createVerticalStrut(30));

        // -----------------------
        // Mode édition
        // -----------------------

        if (article != null) {

            referenceField.setText(article.getReference());
            designationField.setText(article.getDesignation());
            upetField.setText(String.valueOf(article.getUpet()));
            stockField.setText(String.valueOf(article.getQtystock()));

            for (int i = 0; i < supplierCombo.getItemCount(); i++) {

                Supplier s = supplierCombo.getItemAt(i);

                if (s.getId() == article.getSupplierId()) {
                    supplierCombo.setSelectedIndex(i);
                    break;
                }
            }
        }

        // -----------------------
        // Boutons
        // -----------------------

        JPanel buttonPanel = new JPanel(new FlowLayout());

        saveButton = new JButton(article == null ? "Créer" : "Modifier");
        cancelButton = new JButton("Annuler");

        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);

        panel.add(buttonPanel);

        saveButton.addActionListener(this::onSave);
        cancelButton.addActionListener(e -> dispose());

        add(panel);
    }

    private void onSave(ActionEvent e) {

        String designation = designationField.getText().trim();
        String reference = referenceField.getText().trim();
        String upetText = upetField.getText().trim();
        String stockText = stockField.getText().trim();

        if (designation.isEmpty() || reference.isEmpty() || upetText.isEmpty() || stockText.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "Tous les champs sont obligatoires",
                    "Erreur",
                    JOptionPane.ERROR_MESSAGE);

            return;
        }

        int upet = Integer.parseInt(upetText);
        int stock = Integer.parseInt(stockText);

        Supplier selectedSupplier = (Supplier) supplierCombo.getSelectedItem();

        int supplierId = selectedSupplier.getId();

        ArticleDAO articleDAO = new ArticleDAO();

        if (article == null) {

            article = new Article(reference, designation, upet, stock, supplierId, selectedSupplier.getName());

            int result = articleDAO.add(article);

            if (result == 1) {

                ((DefaultTableModel) table.getModel()).addRow(new Object[]{
                        article.getReference(),
                        article.getDesignation(),
                        article.getUpet(),
                        article.getQtystock(),
                        selectedSupplier.getName(),
                        "Action"
                });

                JOptionPane.showMessageDialog(this, "Article créé !");
                dispose();
            }

        } else {

            article.setReference(reference);
            article.setDesignation(designation);
            article.setUpet(upet);
            article.setQtystock(stock);
            article.setSupplierId(supplierId);
            article.setSupplierName(selectedSupplier.getName());
            int result = articleDAO.update(article);

            if (result == 1) {

                int rowCount = table.getRowCount();

                for (int i = 0; i < rowCount; i++) {

                    if (table.getValueAt(i, 0).equals(article.getReference())) {

                        table.setValueAt(article.getDesignation(), i, 1);
                        table.setValueAt(article.getUpet(), i, 2);
                        table.setValueAt(article.getQtystock(), i, 3);
                        table.setValueAt(article.getSupplierName(), i, 4);

                        break;
                    }
                }

                JOptionPane.showMessageDialog(this, "Article modifié !");
                dispose();
            }
        }
    }
}