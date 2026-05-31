package view.recipe;

import dao.RecipeDAO;
import model.Ingredient;
import model.Recipe;
import model.RecipeStep;
import model.Session;
import service.FavoriteService;
import service.RatingService;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class RecipeDetailsFrame extends JFrame {

    private int recipeId;

    private RecipeDAO recipeDAO;
    private FavoriteService favoriteService;
    private RatingService ratingService;

    public RecipeDetailsFrame(int recipeId) {

        this.recipeId = recipeId;

        recipeDAO = new RecipeDAO();
        favoriteService = new FavoriteService();
        ratingService = new RatingService();

        initializeUI();
    }

    private void initializeUI() {

        setTitle("Recipe Details");
        setSize(600, 600);
        setLocationRelativeTo(null);

        // Cream Background
        getContentPane().setBackground(
                new Color(255, 248, 225));

        Recipe recipe =
                recipeDAO.getRecipeById(recipeId);

        JTextArea details =
                new JTextArea();

        details.setEditable(false);

        // Styling
        details.setFont(
                new Font("Segoe UI",
                        Font.PLAIN,
                        14));

        details.setBackground(Color.WHITE);
        details.setForeground(Color.BLACK);

        StringBuilder sb =
                new StringBuilder();

        sb.append("Recipe: ")
                .append(recipe.getRecipeName())
                .append("\n\n");

        sb.append("Description:\n")
                .append(recipe.getDescription())
                .append("\n\n");

        sb.append("Ingredients:\n");

        List<Ingredient> ingredients =
                recipeDAO.getIngredientsByRecipe(
                        recipeId);

        for (Ingredient i : ingredients) {

            sb.append("• ")
                    .append(i.getIngredientName())
                    .append("\n");
        }

        sb.append("\nSteps:\n");

        List<RecipeStep> steps =
                recipeDAO.getStepsByRecipe(
                        recipeId);

        for (RecipeStep step : steps) {

            sb.append(step.getStepNumber())
                    .append(". ")
                    .append(step.getInstruction())
                    .append("\n");
        }

        details.setText(sb.toString());

        JScrollPane scroll =
                new JScrollPane(details);

        JPanel panel =
                new JPanel();

        panel.setBackground(
                new Color(255, 224, 178));

        JButton btnFavorite =
                new JButton("Add Favorite");

        JButton btnRate =
                new JButton("Rate");

        // Favorite Button
        btnFavorite.setBackground(
                new Color(255, 112, 67));

        btnFavorite.setForeground(
                Color.WHITE);

        btnFavorite.setFocusPainted(false);

        // Rate Button
        btnRate.setBackground(
                new Color(244, 81, 30));

        btnRate.setForeground(
                Color.WHITE);

        btnRate.setFocusPainted(false);

        panel.add(btnFavorite);
        panel.add(btnRate);

        add(scroll, BorderLayout.CENTER);
        add(panel, BorderLayout.SOUTH);

        btnFavorite.addActionListener(e -> {

            favoriteService.addFavorite(
                    Session.getCurrentUser()
                            .getUserId(),
                    recipeId
            );

            JOptionPane.showMessageDialog(
                    this,
                    "Added to Favorites"
            );
        });

        btnRate.addActionListener(e -> {

            String rating =
                    JOptionPane.showInputDialog(
                            this,
                            "Rate 1-5"
                    );

            try {

                int value =
                        Integer.parseInt(rating);

                ratingService.rateRecipe(
                        Session.getCurrentUser()
                                .getUserId(),
                        recipeId,
                        value
                );

                JOptionPane.showMessageDialog(
                        this,
                        "Rating Saved"
                );

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                        this,
                        "Invalid Rating"
                );
            }
        });
    }
}