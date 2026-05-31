package model;

public class UserRecipe {

    private int userRecipeId;
    private int userId;
    private int recipeId;
    private boolean favorite;
    private Integer rating;

    public UserRecipe() {
    }

    public UserRecipe(int userRecipeId,
                      int userId,
                      int recipeId,
                      boolean favorite,
                      Integer rating) {

        this.userRecipeId = userRecipeId;
        this.userId = userId;
        this.recipeId = recipeId;
        this.favorite = favorite;
        this.rating = rating;
    }

    public int getUserRecipeId() {
        return userRecipeId;
    }

    public void setUserRecipeId(int userRecipeId) {
        this.userRecipeId = userRecipeId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getRecipeId() {
        return recipeId;
    }

    public void setRecipeId(int recipeId) {
        this.recipeId = recipeId;
    }

    public boolean isFavorite() {
        return favorite;
    }

    public void setFavorite(boolean favorite) {
        this.favorite = favorite;
    }

    public Integer getRating() {
        return rating;
    }

    public void setRating(Integer rating) {
        this.rating = rating;
    }
}