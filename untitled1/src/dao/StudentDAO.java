package dao;

import model.Student;
import util.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    public List<Student> getAll() {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT studentId, fullName, gender, classId FROM Student ORDER BY studentId";
        try (Connection con = DatabaseConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            if (con == null) {
                throw new RuntimeException("Không thể kết nối database!");
            }
            while (rs.next()) {
                list.add(new Student(rs.getString(1), rs.getString(2), rs.getBoolean(3), rs.getString(4)));
            }
        } catch (Exception e) { 
            e.printStackTrace();
            throw new RuntimeException("Lỗi lấy danh sách sinh viên: " + e.getMessage(), e);
        }
        return list;
    }

    public void add(Student s) {
        String sql = "INSERT INTO Student VALUES (?,?,?,?)";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, s.getStudentId());
            ps.setString(2, s.getFullName());
            ps.setBoolean(3, s.isMale());
            ps.setString(4, s.getClassId());
            ps.executeUpdate();
        } catch (Exception e) { 
            e.printStackTrace();
            throw new RuntimeException("Lỗi thêm sinh viên: " + e.getMessage(), e);
        }
    }

    public void update(Student s) {
        String sql = "UPDATE Student SET fullName=?, gender=?, classId=? WHERE studentId=?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, s.getFullName());
            ps.setBoolean(2, s.isMale());
            ps.setString(3, s.getClassId());
            ps.setString(4, s.getStudentId());
            ps.executeUpdate();
        } catch (Exception e) { 
            e.printStackTrace();
            throw new RuntimeException("Lỗi cập nhật sinh viên: " + e.getMessage(), e);
        }
    }

    public void delete(String id) {
        String sql = "DELETE FROM Student WHERE studentId=?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, id);
            ps.executeUpdate();
        } catch (Exception e) { 
            e.printStackTrace();
            throw new RuntimeException("Lỗi xóa sinh viên: " + e.getMessage(), e);
        }
    }

    public List<Student> search(String key) {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM Student WHERE studentId LIKE ? OR fullName LIKE ?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            String search = "%" + key + "%";
            ps.setString(1, search);
            ps.setString(2, search);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Student(rs.getString(1), rs.getString(2), rs.getBoolean(3), rs.getString(4)));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }
}