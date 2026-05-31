package dao;

import model.Ingredient;
import model.Recipe;
import model.RecipeStep;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RecipeDAO {

    public List<Recipe> getAllRecipes() {

        List<Recipe> recipes = new ArrayList<>();

        String sql = "SELECT * FROM recipes ORDER BY recipe_name";

        try (
                Connection conn = DBConnection.getConnection();
                PreparedStatement pst = conn.prepareStatement(sql);
                ResultSet rs = pst.executeQuery()
        ) {

            while (rs.next()) {

                Recipe recipe = new Recipe();

                recipe.setRecipeId(rs.getInt("recipe_id"));
                recipe.setRecipeName(rs.getString("recipe_name"));
                recipe.setDescription(rs.getString("description"));
                recipe.setCategory(rs.getString("category"));

                recipes.add(recipe);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return recipes;
    }

    public List<Recipe> searchRecipes(String keyword) {

        List<Recipe> recipes = new ArrayList<>();

        String sql = """
                SELECT *
                FROM recipes
                WHERE recipe_name ILIKE ?
                ORDER BY recipe_name
                """;

        try (
                Connection conn = DBConnection.getConnection();
                PreparedStatement pst = conn.prepareStatement(sql)
        ) {

            pst.setString(1, "%" + keyword + "%");

            ResultSet rs = pst.executeQuery();

            while (rs.next()) {

                Recipe recipe = new Recipe();

                recipe.setRecipeId(rs.getInt("recipe_id"));
                recipe.setRecipeName(rs.getString("recipe_name"));
                recipe.setDescription(rs.getString("description"));
                recipe.setCategory(rs.getString("category"));

                recipes.add(recipe);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return recipes;
    }

    public Recipe getRecipeById(int recipeId) {

        String sql = """
                SELECT *
                FROM recipes
                WHERE recipe_id = ?
                """;

        try (
                Connection conn = DBConnection.getConnection();
                PreparedStatement pst = conn.prepareStatement(sql)
        ) {

            pst.setInt(1, recipeId);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {

                Recipe recipe = new Recipe();

                recipe.setRecipeId(rs.getInt("recipe_id"));
                recipe.setRecipeName(rs.getString("recipe_name"));
                recipe.setDescription(rs.getString("description"));
                recipe.setCategory(rs.getString("category"));

                return recipe;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    public List<Ingredient> getIngredientsByRecipe(int recipeId) {

        List<Ingredient> ingredients = new ArrayList<>();

        String sql = """
                SELECT *
                FROM ingredients
                WHERE recipe_id = ?
                """;

        try (
                Connection conn = DBConnection.getConnection();
                PreparedStatement pst = conn.prepareStatement(sql)
        ) {

            pst.setInt(1, recipeId);

            ResultSet rs = pst.executeQuery();

            while (rs.next()) {

                Ingredient ingredient = new Ingredient();

                ingredient.setIngredientId(
                        rs.getInt("ingredient_id"));

                ingredient.setRecipeId(
                        rs.getInt("recipe_id"));

                ingredient.setIngredientName(
                        rs.getString("ingredient_name"));

                ingredients.add(ingredient);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return ingredients;
    }

    public List<RecipeStep> getStepsByRecipe(int recipeId) {

        List<RecipeStep> steps = new ArrayList<>();

        String sql = """
                SELECT *
                FROM recipe_steps
                WHERE recipe_id = ?
                ORDER BY step_number
                """;

        try (
                Connection conn = DBConnection.getConnection();
                PreparedStatement pst = conn.prepareStatement(sql)
        ) {

            pst.setInt(1, recipeId);

            ResultSet rs = pst.executeQuery();

            while (rs.next()) {

                RecipeStep step = new RecipeStep();

                step.setStepId(rs.getInt("step_id"));
                step.setRecipeId(rs.getInt("recipe_id"));
                step.setStepNumber(rs.getInt("step_number"));
                step.setInstruction(rs.getString("instruction"));

                steps.add(step);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return steps;
    }
}