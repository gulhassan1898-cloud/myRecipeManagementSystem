package service;

import dao.UserRecipeDAO;

public class RatingService {

    private final UserRecipeDAO userRecipeDAO;

    public RatingService() {
        userRecipeDAO = new UserRecipeDAO();
    }

    public boolean rateRecipe(
            int userId,
            int recipeId,
            int rating) {

        if (rating < 1 || rating > 5) {
            return false;
        }

        return userRecipeDAO.rateRecipe(
                userId,
                recipeId,
                rating
        );
    }

    public Integer getUserRating(
            int userId,
            int recipeId) {

        return userRecipeDAO.getUserRating(
                userId,
                recipeId
        );
    }
}