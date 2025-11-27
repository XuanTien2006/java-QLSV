package dao;

import model.User;
import util.DatabaseConnection;
import java.sql.*;

public class UserDAO {
    public User checkLogin(String username, String password) {
        String sql = "SELECT * FROM Users WHERE username=? AND password=?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new User(rs.getString("username"), rs.getString("password"), rs.getString("fullName"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}