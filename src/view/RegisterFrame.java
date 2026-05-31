package view.login;

import service.LoginService;

import javax.swing.*;
import java.awt.*;

public class RegisterFrame extends JFrame {

    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JPasswordField txtConfirmPassword;

    private JButton btnRegister;
    private JButton btnBack;

    private LoginService loginService;

    public RegisterFrame() {

        loginService = new LoginService();

        initializeUI();
    }

    private void initializeUI() {

        setTitle("Register");
        setSize(450, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel panel = new JPanel(null);

        // Cream Background
        panel.setBackground(new Color(255, 248, 225));

        JLabel lblTitle =
                new JLabel("Create Account");

        lblTitle.setFont(
                new Font("Segoe UI",
                        Font.BOLD,
                        20));

        lblTitle.setForeground(
                new Color(20, 22, 135));

        lblTitle.setBounds(130, 20, 220, 30);

        JLabel lblUser =
                new JLabel("Username:");

        lblUser.setFont(
                new Font("Segoe UI",
                        Font.PLAIN,
                        14));

        lblUser.setBounds(50, 80, 100, 25);

        txtUsername =
                new JTextField();

        txtUsername.setBounds(170, 80, 180, 25);

        JLabel lblPass =
                new JLabel("Password:");

        lblPass.setFont(
                new Font("Segoe UI",
                        Font.PLAIN,
                        14));

        lblPass.setBounds(50, 120, 100, 25);

        txtPassword =
                new JPasswordField();

        txtPassword.setBounds(170, 120, 180, 25);

        JLabel lblConfirm =
                new JLabel("Confirm:");

        lblConfirm.setFont(
                new Font("Segoe UI",
                        Font.PLAIN,
                        14));

        lblConfirm.setBounds(50, 160, 100, 25);

        txtConfirmPassword =
                new JPasswordField();

        txtConfirmPassword.setBounds(
                170,
                160,
                180,
                25
        );

        btnRegister =
                new JButton("Register");

        btnRegister.setBounds(
                70,
                240,
                120,
                35
        );

        btnRegister.setBackground(
                new Color(255, 112, 67));

        btnRegister.setForeground(
                Color.WHITE);

        btnRegister.setFocusPainted(false);

        btnBack =
                new JButton("Back");

        btnBack.setBounds(
                230,
                240,
                120,
                35
        );

        btnBack.setBackground(
                new Color(244, 81, 30));

        btnBack.setForeground(
                Color.WHITE);

        btnBack.setFocusPainted(false);

        panel.add(lblTitle);
        panel.add(lblUser);
        panel.add(txtUsername);
        panel.add(lblPass);
        panel.add(txtPassword);
        panel.add(lblConfirm);
        panel.add(txtConfirmPassword);
        panel.add(btnRegister);
        panel.add(btnBack);

        add(panel);

        btnRegister.addActionListener(
                e -> registerUser());

        btnBack.addActionListener(
                e -> {

                    new LoginFrame()
                            .setVisible(true);

                    dispose();
                });
    }

    private void registerUser() {

        boolean success =
                loginService.register(
                        txtUsername.getText(),
                        String.valueOf(
                                txtPassword.getPassword()),
                        String.valueOf(
                                txtConfirmPassword.getPassword())
                );

        if(success){

            JOptionPane.showMessageDialog(
                    this,
                    "Registration Successful"
            );

            new LoginFrame()
                    .setVisible(true);

            dispose();

        }else{

            JOptionPane.showMessageDialog(
                    this,
                    "Registration Failed"
            );
        }
    }
}