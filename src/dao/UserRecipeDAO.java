package dao;

import model.Recipe;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserRecipeDAO {

    public boolean addFavorite(int userId, int recipeId) {

        String sql = """
                INSERT INTO user_recipe
                (user_id, recipe_id, is_favorite)
                VALUES (?, ?, TRUE)
                ON CONFLICT (user_id, recipe_id)
                DO UPDATE SET is_favorite = TRUE
                """;

        try (
                Connection conn = DBConnection.getConnection();
                PreparedStatement pst = conn.prepareStatement(sql)
        ) {

            pst.setInt(1, userId);
            pst.setInt(2, recipeId);

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean removeFavorite(int userId, int recipeId) {

        String sql = """
                UPDATE user_recipe
                SET is_favorite = FALSE
                WHERE user_id = ?
                AND recipe_id = ?
                """;

        try (
                Connection conn = DBConnection.getConnection();
                PreparedStatement pst = conn.prepareStatement(sql)
        ) {

            pst.setInt(1, userId);
            pst.setInt(2, recipeId);

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean rateRecipe(
            int userId,
            int recipeId,
            int rating) {

        String sql = """
                INSERT INTO user_recipe
                (user_id, recipe_id, rating)
                VALUES (?, ?, ?)
                ON CONFLICT (user_id, recipe_id)
                DO UPDATE SET rating = EXCLUDED.rating
                """;

        try (
                Connection conn = DBConnection.getConnection();
                PreparedStatement pst = conn.prepareStatement(sql)
        ) {

            pst.setInt(1, userId);
            pst.setInt(2, recipeId);
            pst.setInt(3, rating);

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public Integer getUserRating(
            int userId,
            int recipeId) {

        String sql = """
                SELECT rating
                FROM user_recipe
                WHERE user_id = ?
                AND recipe_id = ?
                """;

        try (
                Connection conn = DBConnection.getConnection();
                PreparedStatement pst = conn.prepareStatement(sql)
        ) {

            pst.setInt(1, userId);
            pst.setInt(2, recipeId);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                return rs.getInt("rating");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    public List<Recipe> getFavorites(int userId) {

        List<Recipe> favorites = new ArrayList<>();

        String sql = """
                SELECT r.*
                FROM recipes r
                JOIN user_recipe ur
                ON r.recipe_id = ur.recipe_id
                WHERE ur.user_id = ?
                AND ur.is_favorite = TRUE
                ORDER BY r.recipe_name
                """;

        try (
                Connection conn = DBConnection.getConnection();
                PreparedStatement pst = conn.prepareStatement(sql)
        ) {

            pst.setInt(1, userId);

            ResultSet rs = pst.executeQuery();

            while (rs.next()) {

                Recipe recipe = new Recipe();

                recipe.setRecipeId(
                        rs.getInt("recipe_id"));

                recipe.setRecipeName(
                        rs.getString("recipe_name"));

                recipe.setDescription(
                        rs.getString("description"));

                recipe.setCategory(
                        rs.getString("category"));

                favorites.add(recipe);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return favorites;
    }

    public boolean isFavorite(
            int userId,
            int recipeId) {

        String sql = """
                SELECT is_favorite
                FROM user_recipe
                WHERE user_id = ?
                AND recipe_id = ?
                """;

        try (
                Connection conn = DBConnection.getConnection();
                PreparedStatement pst = conn.prepareStatement(sql)
        ) {

            pst.setInt(1, userId);
            pst.setInt(2, recipeId);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                return rs.getBoolean("is_favorite");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
}