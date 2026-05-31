package service;

import dao.UserRecipeDAO;
import model.Recipe;

import java.util.List;

public class FavoriteService {

    private final UserRecipeDAO userRecipeDAO;

    public FavoriteService() {
        userRecipeDAO = new UserRecipeDAO();
    }

    public boolean addFavorite(
            int userId,
            int recipeId) {

        return userRecipeDAO.addFavorite(
                userId,
                recipeId
        );
    }

    public boolean removeFavorite(
            int userId,
            int recipeId) {

        return userRecipeDAO.removeFavorite(
                userId,
                recipeId
        );
    }

    public boolean isFavorite(
            int userId,
            int recipeId) {

        return userRecipeDAO.isFavorite(
                userId,
                recipeId
        );
    }

    public List<Recipe> getFavorites(int userId) {

        return userRecipeDAO.getFavorites(
                userId
        );
    }
}