package service;

import dao.RecipeDAO;
import model.Recipe;

import java.util.List;

public class SearchService {

    private final RecipeDAO recipeDAO;

    public SearchService() {
        recipeDAO = new RecipeDAO();
    }

    public List<Recipe> getAllRecipes() {
        return recipeDAO.getAllRecipes();
    }

    public List<Recipe> searchRecipes(String keyword) {

        if (keyword == null ||
                keyword.trim().isEmpty()) {

            return recipeDAO.getAllRecipes();
        }

        return recipeDAO.searchRecipes(
                keyword.trim()
        );
    }
}