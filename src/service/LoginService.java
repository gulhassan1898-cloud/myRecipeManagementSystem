package service;

import dao.UserDAO;
import model.User;

public class LoginService {

    private final UserDAO userDAO;

    public LoginService() {
        userDAO = new UserDAO();
    }

    public User login(String username, String password) {

        if (username == null || username.trim().isEmpty()) {
            return null;
        }

        if (password == null || password.trim().isEmpty()) {
            return null;
        }

        return userDAO.login(username.trim(), password);
    }

    public boolean register(String username,
                            String password,
                            String confirmPassword) {

        if (username == null || username.trim().isEmpty()) {
            return false;
        }

        if (password == null || password.trim().isEmpty()) {
            return false;
        }

        if (!password.equals(confirmPassword)) {
            return false;
        }

        if (userDAO.usernameExists(username)) {
            return false;
        }

        User user = new User();
        user.setUsername(username.trim());
        user.setPassword(password);

        return userDAO.registerUser(user);
    }

    public boolean changePassword(int userId,
                                  String newPassword) {

        if (newPassword == null ||
                newPassword.trim().isEmpty()) {
            return false;
        }

        return userDAO.changePassword(
                userId,
                newPassword
        );
    }
}