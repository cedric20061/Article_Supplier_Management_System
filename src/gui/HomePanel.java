package gui;

import javax.swing.*;
import java.awt.*;

public class HomePanel extends JPanel {

    public HomePanel() {

        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(30,30,30,30));

        // -------------------------
        // Titre
        // -------------------------

        JLabel title = new JLabel("Système de Gestion des Articles", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));

        add(title, BorderLayout.NORTH);

        // -------------------------
        // Statistiques
        // -------------------------

        JPanel statsPanel = new JPanel(new GridLayout(1,3,20,20));

        statsPanel.add(createCard("Fournisseurs", "21"));
        statsPanel.add(createCard("Articles", "54"));
        statsPanel.add(createCard("Stock total", "1420"));

        add(statsPanel, BorderLayout.CENTER);

        // -------------------------
        // Boutons navigation
        // -------------------------

        JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 40, 20));

        JButton articleButton = new JButton("Gérer les Articles");
        JButton supplierButton = new JButton("Gérer les Fournisseurs");

        articleButton.setPreferredSize(new Dimension(200,40));
        supplierButton.setPreferredSize(new Dimension(200,40));

        buttonsPanel.add(articleButton);
        buttonsPanel.add(supplierButton);

        add(buttonsPanel, BorderLayout.SOUTH);
    }

    private JPanel createCard(String title, String value) {

        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));

        JLabel titleLabel = new JLabel(title, JLabel.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));

        JLabel valueLabel = new JLabel(value, JLabel.CENTER);
        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 26));

        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        valueLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(Box.createVerticalGlue());
        card.add(titleLabel);
        card.add(Box.createVerticalStrut(10));
        card.add(valueLabel);
        card.add(Box.createVerticalGlue());

        return card;
    }
}