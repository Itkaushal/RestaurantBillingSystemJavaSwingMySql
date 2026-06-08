package dao;

import database.DBConnection;
import model.User;

import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDAO {

    public User login(String username, String password) {

        String query =
                "SELECT * FROM users WHERE username=? AND password=?";

        Connection con = DBConnection.getConnection();

        if (con == null) {

            JOptionPane.showMessageDialog(
                    null,
                    "Database connection failed.\nPlease check MySQL server and database configuration.",
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );

            return null;
        }

        try (
                PreparedStatement ps =
                        con.prepareStatement(query)
        ) {

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                User user = new User();

                user.setId(rs.getInt("id"));
                user.setUsername(rs.getString("username"));
                user.setPassword(rs.getString("password"));
                user.setRole(rs.getString("role"));

                return user;
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    null,
                    "Invalid Username or Password",
                    "Login Failed",
                    JOptionPane.ERROR_MESSAGE
            );

            e.printStackTrace();

        } finally {

            try {
                con.close();
            } catch (Exception ignored) {
            }
        }

        return null;
    }
}