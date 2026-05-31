package view.profile;

import dao.UserDAO;
import model.Session;
import model.User;

import javax.swing.*;
import java.awt.*;

public class ProfileFrame extends JFrame {

    private JLabel lblUsername;

    public ProfileFrame() {

        initializeUI();
    }

    private void initializeUI() {

        setTitle("Profile");
        setSize(400,250);
        setLocationRelativeTo(null);

        User user =
                Session.getCurrentUser();

        JPanel panel =
                new JPanel();

        panel.setLayout(
                new GridLayout(4,1)
        );

        lblUsername =
                new JLabel(
                        "Username : "
                                + user.getUsername()
                );

        JButton btnChangePassword =
                new JButton(
                        "Change Password"
                );

        panel.add(lblUsername);
        panel.add(btnChangePassword);

        add(panel);

        btnChangePassword
                .addActionListener(e -> {

                    String password =
                            JOptionPane.showInputDialog(
                                    this,
                                    "New Password"
                            );

                    if(password == null ||
                            password.isBlank()) {

                        return;
                    }

                    UserDAO dao =
                            new UserDAO();

                    boolean success =
                            dao.changePassword(
                                    user.getUserId(),
                                    password
                            );

                    if(success){

                        JOptionPane.showMessageDialog(
                                this,
                                "Password Updated"
                        );

                    } else {

                        JOptionPane.showMessageDialog(
                                this,
                                "Update Failed"
                        );
                    }
                });
    }
}