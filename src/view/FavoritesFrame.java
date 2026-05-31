package view.favorite;

import model.Recipe;
import model.Session;
import service.FavoriteService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class FavoritesFrame extends JFrame {

    private JTable table;
    private DefaultTableModel model;

    public FavoritesFrame() {

        initializeUI();
        loadFavorites();
    }

    private void initializeUI() {

        setTitle("Favorites");
        setSize(600,400);
        setLocationRelativeTo(null);

        model =
                new DefaultTableModel(
                        new String[]{
                                "ID",
                                "Recipe Name",
                                "Category"
                        },0);

        table =
                new JTable(model);

        JButton btnRemove =
                new JButton("Remove Favorite");

        add(new JScrollPane(table));
        add(btnRemove,"South");

        btnRemove.addActionListener(
                e -> removeFavorite());
    }

    private void loadFavorites() {

        model.setRowCount(0);

        FavoriteService service =
                new FavoriteService();

        List<Recipe> favorites =
                service.getFavorites(
                        Session.getCurrentUser()
                                .getUserId()
                );

        for (Recipe recipe : favorites) {

            model.addRow(new Object[]{
                    recipe.getRecipeId(),
                    recipe.getRecipeName(),
                    recipe.getCategory()
            });
        }
    }

    private void removeFavorite() {

        int row =
                table.getSelectedRow();

        if(row==-1){
            return;
        }

        int recipeId =
                (int) model.getValueAt(
                        row,
                        0
                );

        FavoriteService service =
                new FavoriteService();

        service.removeFavorite(
                Session.getCurrentUser()
                        .getUserId(),
                recipeId
        );

        loadFavorites();
    }
}