package view.login;

import model.Session;
import model.User;
import service.LoginService;
import view.dashboard.DashboardFrame;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    private JTextField txtUsername;
    private JPasswordField txtPassword;

    private JButton btnLogin;
    private JButton btnRegister;

    private LoginService loginService;

    public LoginFrame() {

        loginService = new LoginService();

        initializeUI();
    }

    private void initializeUI() {

        setTitle("Recipe Management System");
        setSize(450, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(null);

        // Cream Background
        panel.setBackground(new Color(255, 248, 225));

        JLabel lblTitle =
                new JLabel("Recipe Management System");

        lblTitle.setFont(new Font(
                "Segoe UI",
                Font.BOLD,
                20));

        lblTitle.setForeground(
                new Color(255, 112, 67));

        lblTitle.setBounds(70, 20, 320, 30);

        JLabel lblUsername =
                new JLabel("Username:");

        lblUsername.setFont(new Font(
                "Segoe UI",
                Font.PLAIN,
                14));

        lblUsername.setBounds(50, 80, 100, 25);

        txtUsername =
                new JTextField();

        txtUsername.setBounds(
                150,
                80,
                200,
                25);

        JLabel lblPassword =
                new JLabel("Password:");

        lblPassword.setFont(new Font(
                "Segoe UI",
                Font.PLAIN,
                14));

        lblPassword.setBounds(
                50,
                120,
                100,
                25);

        txtPassword =
                new JPasswordField();

        txtPassword.setBounds(
                150,
                120,
                200,
                25);

        btnLogin =
                new JButton("Login");

        btnLogin.setBounds(
                80,
                190,
                120,
                35);

        btnLogin.setBackground(
                new Color(255, 112, 67));

        btnLogin.setForeground(
                Color.WHITE);

        btnLogin.setFocusPainted(false);

        btnRegister =
                new JButton("Register");

        btnRegister.setBounds(
                230,
                190,
                120,
                35);

        btnRegister.setBackground(
                new Color(244, 81, 30));

        btnRegister.setForeground(
                Color.WHITE);

        btnRegister.setFocusPainted(false);

        panel.add(lblTitle);
        panel.add(lblUsername);
        panel.add(txtUsername);
        panel.add(lblPassword);
        panel.add(txtPassword);
        panel.add(btnLogin);
        panel.add(btnRegister);

        add(panel);

        btnLogin.addActionListener(e -> login());

        btnRegister.addActionListener(e -> {
            new RegisterFrame().setVisible(true);
            dispose();
        });
    }

    private void login() {

        String username =
                txtUsername.getText();

        String password =
                String.valueOf(
                        txtPassword.getPassword());

        User user =
                loginService.login(
                        username,
                        password
                );

        if (user != null) {

            Session.setCurrentUser(user);

            JOptionPane.showMessageDialog(
                    this,
                    "Welcome " +
                            user.getUsername()
            );

            new DashboardFrame()
                    .setVisible(true);

            dispose();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid Username or Password"
            );
        }
    }
}