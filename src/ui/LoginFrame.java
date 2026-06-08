package ui;

import dao.UserDAO;
import model.User;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin;

    public LoginFrame() {

        setTitle("Restaurant Billing System");
        setSize(450, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        initUI();

        setVisible(true);
    }

    private void initUI() {

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(null);
        mainPanel.setBackground(new Color(245,245,245));

        JLabel title = new JLabel("Restaurant Billing System");
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setBounds(70,20,320,40);

        JLabel lblUser = new JLabel("Username");
        lblUser.setBounds(60,90,100,25);

        txtUsername = new JTextField();
        txtUsername.setBounds(160,90,180,30);

        JLabel lblPass = new JLabel("Password");
        lblPass.setBounds(60,140,100,25);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(160,140,180,30);

        btnLogin = new JButton("Login");
        btnLogin.setBounds(160,200,120,35);

        btnLogin.addActionListener(e -> login());

        mainPanel.add(title);
        mainPanel.add(lblUser);
        mainPanel.add(txtUsername);
        mainPanel.add(lblPass);
        mainPanel.add(txtPassword);
        mainPanel.add(btnLogin);

        add(mainPanel);
    }

    private void login() {

        String username = txtUsername.getText();
        String password =
                new String(txtPassword.getPassword());

        UserDAO userDAO = new UserDAO();

        User user =
                userDAO.login(username,password);

        if(user != null){

            JOptionPane.showMessageDialog(
                    this,
                    "Login Successful"
            );

            dispose();

            new DashboardFrame(user);

        }else{

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid Username or Password",
                    "Login Failed",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}