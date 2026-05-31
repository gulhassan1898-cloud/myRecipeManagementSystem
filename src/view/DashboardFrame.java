package view.dashboard;

import model.Recipe;
import model.Session;
import service.SearchService;
import view.favorite.FavoritesFrame;
import view.login.LoginFrame;
import view.profile.ProfileFrame;
import view.recipe.RecipeDetailsFrame;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class DashboardFrame extends JFrame {

    private JTextField txtSearch;
    private JTable tblRecipes;
    private DefaultTableModel model;

    private SearchService searchService;

    public DashboardFrame() {

        searchService = new SearchService();

        initializeUI();
        loadRecipes();
    }

    private void initializeUI() {

        setTitle("Recipe Management System");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Background Color
        getContentPane().setBackground(new Color(255, 248, 225));

        JPanel topPanel = new JPanel();
        topPanel.setBackground(new Color(255, 224, 178));

        JLabel lblSearch =
                new JLabel("Search:");
        lblSearch.setFont(new Font("Segoe UI", Font.BOLD, 14));

        txtSearch =
                new JTextField(20);

        JButton btnSearch =
                new JButton("Search");

        JButton btnFavorites =
                new JButton("Favorites");

        JButton btnProfile =
                new JButton("Profile");

        JButton btnLogout =
                new JButton("Logout");

        // Button Styling
        btnSearch.setBackground(new Color(255, 112, 67));
        btnSearch.setForeground(Color.WHITE);

        btnFavorites.setBackground(new Color(255, 112, 67));
        btnFavorites.setForeground(Color.WHITE);

        btnProfile.setBackground(new Color(255, 112, 67));
        btnProfile.setForeground(Color.WHITE);

        btnLogout.setBackground(new Color(244, 81, 30));
        btnLogout.setForeground(Color.WHITE);

        btnSearch.setFocusPainted(false);
        btnFavorites.setFocusPainted(false);
        btnProfile.setFocusPainted(false);
        btnLogout.setFocusPainted(false);

        topPanel.add(lblSearch);
        topPanel.add(txtSearch);
        topPanel.add(btnSearch);
        topPanel.add(btnFavorites);
        topPanel.add(btnProfile);
        topPanel.add(btnLogout);

        model = new DefaultTableModel(
                new String[]{
                        "ID",
                        "Recipe Name",
                        "Category"
                }, 0);

        tblRecipes =
                new JTable(model);

        // Table Styling
        tblRecipes.setRowHeight(28);
        tblRecipes.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        tblRecipes.getTableHeader()
                .setBackground(new Color(255, 112, 67));

        tblRecipes.getTableHeader()
                .setForeground(Color.WHITE);

        tblRecipes.getTableHeader()
                .setFont(new Font("Segoe UI", Font.BOLD, 13));

        tblRecipes.setSelectionBackground(
                new Color(255, 224, 178));

        JScrollPane scrollPane =
                new JScrollPane(tblRecipes);

        JButton btnViewRecipe =
                new JButton("View Recipe");

        btnViewRecipe.setBackground(
                new Color(255, 112, 67));

        btnViewRecipe.setForeground(
                Color.WHITE);

        btnViewRecipe.setFocusPainted(false);

        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(btnViewRecipe, BorderLayout.SOUTH);

        btnSearch.addActionListener(
                e -> searchRecipes());

        btnViewRecipe.addActionListener(
                e -> openRecipe());

        btnFavorites.addActionListener(
                e -> new FavoritesFrame()
                        .setVisible(true));

        btnProfile.addActionListener(
                e -> new ProfileFrame()
                        .setVisible(true));

        btnLogout.addActionListener(
                e -> {

                    Session.logout();

                    new LoginFrame()
                            .setVisible(true);

                    dispose();
                });
    }

    private void loadRecipes() {

        model.setRowCount(0);

        List<Recipe> recipes =
                searchService.getAllRecipes();

        for (Recipe recipe : recipes) {

            model.addRow(new Object[]{
                    recipe.getRecipeId(),
                    recipe.getRecipeName(),
                    recipe.getCategory()
            });
        }
    }

    private void searchRecipes() {

        model.setRowCount(0);

        List<Recipe> recipes =
                searchService.searchRecipes(
                        txtSearch.getText()
                );

        for (Recipe recipe : recipes) {

            model.addRow(new Object[]{
                    recipe.getRecipeId(),
                    recipe.getRecipeName(),
                    recipe.getCategory()
            });
        }
    }

    private void openRecipe() {

        int row =
                tblRecipes.getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Select a recipe."
            );

            return;
        }

        int recipeId =
                (int) model.getValueAt(row, 0);

        new RecipeDetailsFrame(recipeId)
                .setVisible(true);
    }
}