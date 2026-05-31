package dao;

import model.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDAO {

    /**
     * Register New User
     */
    public boolean registerUser(User user) {

        String sql =
                "INSERT INTO um_user(username, password) VALUES (?, ?)";

        try (
                Connection conn = DBConnection.getConnection();
                PreparedStatement pst = conn.prepareStatement(sql)
        ) {

            pst.setString(1, user.getUsername());
            pst.setString(2, user.getPassword());

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    /**
     * Login User
     */
    public User login(String username, String password) {

        String sql =
                "SELECT * FROM um_user WHERE username = ? AND password = ?";

        try (
                Connection conn = DBConnection.getConnection();
                PreparedStatement pst = conn.prepareStatement(sql)
        ) {

            pst.setString(1, username);
            pst.setString(2, password);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {

                User user = new User();

                user.setUserId(rs.getInt("user_id"));
                user.setUsername(rs.getString("username"));
                user.setPassword(rs.getString("password"));

                return user;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    /**
     * Get User By ID
     */
    public User getUserById(int userId) {

        String sql =
                "SELECT * FROM um_user WHERE user_id = ?";

        try (
                Connection conn = DBConnection.getConnection();
                PreparedStatement pst = conn.prepareStatement(sql)
        ) {

            pst.setInt(1, userId);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {

                User user = new User();

                user.setUserId(rs.getInt("user_id"));
                user.setUsername(rs.getString("username"));
                user.setPassword(rs.getString("password"));

                return user;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    /**
     * Check if username already exists
     */
    public boolean usernameExists(String username) {

        String sql =
                "SELECT 1 FROM um_user WHERE username = ?";

        try (
                Connection conn = DBConnection.getConnection();
                PreparedStatement pst = conn.prepareStatement(sql)
        ) {

            pst.setString(1, username);

            ResultSet rs = pst.executeQuery();

            return rs.next();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    /**
     * Change Password
     */
    public boolean changePassword(int userId,
                                  String newPassword) {

        String sql =
                "UPDATE um_user SET password = ? WHERE user_id = ?";

        try (
                Connection conn = DBConnection.getConnection();
                PreparedStatement pst = conn.prepareStatement(sql)
        ) {

            pst.setString(1, newPassword);
            pst.setInt(2, userId);

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    /**
     * Delete User (Optional)
     */
    public boolean deleteUser(int userId) {

        String sql =
                "DELETE FROM um_user WHERE user_id = ?";

        try (
                Connection conn = DBConnection.getConnection();
                PreparedStatement pst = conn.prepareStatement(sql)
        ) {

            pst.setInt(1, userId);

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
}