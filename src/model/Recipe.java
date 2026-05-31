package model;

public class Recipe {

    private int recipeId;
    private String recipeName;
    private String description;
    private String category;

    public Recipe() {
    }

    public Recipe(int recipeId, String recipeName,
                  String description, String category) {
        this.recipeId = recipeId;
        this.recipeName = recipeName;
        this.description = description;
        this.category = category;
    }

    public int getRecipeId() {
        return recipeId;
    }

    public void setRecipeId(int recipeId) {
        this.recipeId = recipeId;
    }

    public String getRecipeName() {
        return recipeName;
    }

    public void setRecipeName(String recipeName) {
        this.recipeName = recipeName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    @Override
    public String toString() {
        return recipeName;
    }
}