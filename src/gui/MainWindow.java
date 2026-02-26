package gui;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class MainWindow extends JFrame {

    private Container container;

    private JPanel pages;          // contient toutes les pages
    private CardLayout cardLayout; // gestionnaire de navigation

    public static void main() {
        new MainWindow();
    }

    public MainWindow() {

        setTitle("Gestion des fournisseurs");

        container = this.getContentPane();
        container.setLayout(new BorderLayout());

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(1000, 600);
        this.setLocationRelativeTo(null);

        createPages();
        createSidebar();

        this.setVisible(true);
    }

    // -------------------------
    // Création des pages
    // -------------------------
    private void createPages() {

        cardLayout = new CardLayout();
        pages = new JPanel(cardLayout);

        HomePanel homePanel = new HomePanel();

        SupplierHandlerPanel supplierPanel = new SupplierHandlerPanel();

        ArticleHandlerPanel articlePanel = new ArticleHandlerPanel();

        pages.add(homePanel, "home");
        pages.add(supplierPanel, "suppliers");
        pages.add(articlePanel, "articles");

        container.add(pages, BorderLayout.CENTER);
    }

    // -------------------------
    // Sidebar
    // -------------------------
    private void createSidebar() {

        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setPreferredSize(new Dimension(200, getHeight()));
        sidebar.setBackground(new Color(44, 62, 80));
        sidebar.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

        JLabel logo = new JLabel("Gestion");
        logo.setForeground(Color.WHITE);
        logo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton homeBtn = createSidebarButton("Accueil");
        JButton supplierBtn = createSidebarButton("Fournisseurs");
        JButton articleBtn = createSidebarButton("Articles");

        sidebar.add(logo);
        sidebar.add(Box.createVerticalStrut(30));
        sidebar.add(homeBtn);
        sidebar.add(Box.createVerticalStrut(10));
        sidebar.add(supplierBtn);
        sidebar.add(Box.createVerticalStrut(10));
        sidebar.add(articleBtn);

        container.add(sidebar, BorderLayout.WEST);

        // Navigation avec CardLayout
        homeBtn.addActionListener(e -> cardLayout.show(pages, "home"));

        supplierBtn.addActionListener(e -> cardLayout.show(pages, "suppliers"));

        articleBtn.addActionListener(e -> cardLayout.show(pages, "articles"));
    }

    // -------------------------
    // Boutons sidebar
    // -------------------------
    private JButton createSidebarButton(String text) {

        JButton button = new JButton(text);

        button.setMaximumSize(new Dimension(180, 40));
        button.setAlignmentX(Component.CENTER_ALIGNMENT);

        button.setFocusPainted(false);
        button.setForeground(Color.WHITE);
        button.setBackground(new Color(52, 73, 94));
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));

        return button;
    }
}