package gui;

import components.app.LabelTextField;
import dao.SupplierDAO;
import model.Supplier;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import java.awt.*;
import java.awt.event.ActionEvent;

public class CreateOrEditSupplier extends JFrame {

    private LabelTextField nameField;
    private LabelTextField addressField;
    private LabelTextField emailField;

    private JButton saveButton;
    private JButton cancelButton;
    private JTable table; // référence au tableau pour le rafraîchissement après modification

    private Supplier supplier; // fournisseur à modifier (null si création)

    public CreateOrEditSupplier(Supplier supp, JTable table) { 
        this.supplier = supp;
        this.table = table;

        setTitle(supplier == null ? "Créer un fournisseur" : "Modifier le fournisseur");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        initComponents();
        setVisible(true);
    }

    private void initComponents() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Champs
        nameField = new LabelTextField("Nom", 20);
        addressField = new LabelTextField("Adresse", 20);
        emailField = new LabelTextField("Email", 20);

        // Remplir si édition
        if (supplier != null) {
            nameField.setText(supplier.getName());
            addressField.setText(supplier.getAddress());
            emailField.setText(supplier.getEmail());
        }

        panel.add(nameField);
        panel.add(Box.createVerticalStrut(10));
        panel.add(addressField);
        panel.add(Box.createVerticalStrut(10));
        panel.add(emailField);
        panel.add(Box.createVerticalStrut(20));

        // Boutons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));

        saveButton = new JButton(supplier == null ? "Créer" : "Modifier");
        cancelButton = new JButton("Annuler");

        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);

        panel.add(buttonPanel);

        // Actions des boutons
        saveButton.addActionListener(this::onSave);
        cancelButton.addActionListener(e -> dispose());

        add(panel);
    }

    private void onSave(ActionEvent e) {
        String name = nameField.getText().trim();
        String address = addressField.getText().trim();
        String email = emailField.getText().trim();

        SupplierDAO suppDAO = new SupplierDAO();
        if (name.isEmpty() || email.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nom et Email sont obligatoires !", 
                                          "Erreur", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (supplier == null) {
            // Création
            supplier = new Supplier(1, name, address, email);

            // Appel DAO pour enregistrer
            int isAdd = suppDAO.add(supplier);

            if(isAdd == 1){
                // Ajouter la nouvelle ligne dans le tableau
                ((DefaultTableModel) table.getModel()).addRow(new Object[]{
                    supplier.getId(), supplier.getName(), supplier.getAddress(), supplier.getEmail(), "Action"
                });
                JOptionPane.showMessageDialog(this, "Fournisseur créé avec succès !");
                dispose(); // fermer la fenêtre
            }else {
                JOptionPane.showMessageDialog(this, "Erreur lors de la création du fournisseur", "Dialog",
					    JOptionPane.ERROR_MESSAGE
                );
            }
            
        } else {
            // Modification
            supplier.setName(name);
            supplier.setAddress(address);
            supplier.setEmail(email);

            // Appel DAO pour mettre à jour
            int isEdit = suppDAO.update(supplier);
            if(isEdit == 1){
                // Rafraîchir la ligne modifiée dans le tableau
                int rowCount = table.getRowCount();
                for (int i = 0; i < rowCount; i++) {
                    if ((int) table.getValueAt(i, 0) == supplier.getId()) {
                        table.setValueAt(supplier.getName(), i, 1);
                        table.setValueAt(supplier.getAddress(), i, 2);
                        table.setValueAt(supplier.getEmail(), i, 3);
                        break;
                    }
                }
                JOptionPane.showMessageDialog(this, "Fournisseur modifi� avec succès !");
                dispose(); // fermer la fenêtre
            }else {
                JOptionPane.showMessageDialog(this, "Erreur lors de la mise à jour du fournisseur", "Dialog",
					    JOptionPane.ERROR_MESSAGE
                );
            }
            
        }
    }
}