package dao;

import model.ClassRoom;
import util.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClassDAO {

    public List<ClassRoom> getAll() {
        List<ClassRoom> list = new ArrayList<>();
        String sql = "SELECT * FROM ClassRoom ORDER BY classId";
        try (Connection con = DatabaseConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            if (con == null) {
                throw new RuntimeException("Không thể kết nối database!");
            }
            while (rs.next()) {
                list.add(new ClassRoom(rs.getString(1), rs.getString(2)));
            }
        } catch (Exception e) { 
            e.printStackTrace();
            throw new RuntimeException("Lỗi lấy danh sách lớp: " + e.getMessage(), e);
        }
        return list;
    }

    public void add(ClassRoom c) {
        String sql = "INSERT INTO ClassRoom VALUES (?, ?)";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, c.getClassId());
            ps.setString(2, c.getClassName());
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }

    public void update(ClassRoom c) {
        String sql = "UPDATE ClassRoom SET className=? WHERE classId=?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, c.getClassName());
            ps.setString(2, c.getClassId());
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }

    public void delete(String id) {
        String sql = "DELETE FROM ClassRoom WHERE classId=?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, id);
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }
}