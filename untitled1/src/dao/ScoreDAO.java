package dao;

import model.Score;
import util.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ScoreDAO {

    public List<Score> getAll() {
        List<Score> list = new ArrayList<>();
        String sql = "SELECT scoreId, studentId, subject, score FROM Score ORDER BY studentId, subject";
        try (Connection con = DatabaseConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Score(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getDouble(4)));
            }
        } catch (Exception e) { 
            e.printStackTrace();
            throw new RuntimeException("Lỗi lấy danh sách điểm: " + e.getMessage(), e);
        }
        return list;
    }

    public List<Score> getByStudentId(String studentId) {
        List<Score> list = new ArrayList<>();
        String sql = "SELECT scoreId, studentId, subject, score FROM Score WHERE studentId = ? ORDER BY subject";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            if (con == null) {
                throw new RuntimeException("Không thể kết nối database!");
            }
            ps.setString(1, studentId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Score(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getDouble(4)));
            }
        } catch (Exception e) { 
            e.printStackTrace();
            throw new RuntimeException("Lỗi lấy điểm theo MSSV: " + e.getMessage(), e);
        }
        return list;
    }

    public void add(Score s) {
        String sql = "INSERT INTO Score(studentId, subject, score) VALUES(?,?,?)";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            if (con == null) {
                throw new RuntimeException("Không thể kết nối database!");
            }
            ps.setString(1, s.getStudentId());
            ps.setString(2, s.getSubject());
            ps.setDouble(3, s.getScore());
            ps.executeUpdate();
        } catch (Exception e) { 
            e.printStackTrace();
            throw new RuntimeException("Lỗi thêm điểm: " + e.getMessage(), e);
        }
    }

    public void update(Score s) {
        String sql = "UPDATE Score SET subject=?, score=? WHERE scoreId=?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            if (con == null) {
                throw new RuntimeException("Không thể kết nối database!");
            }
            ps.setString(1, s.getSubject());
            ps.setDouble(2, s.getScore());
            ps.setInt(3, s.getScoreId());
            ps.executeUpdate();
        } catch (Exception e) { 
            e.printStackTrace();
            throw new RuntimeException("Lỗi cập nhật điểm: " + e.getMessage(), e);
        }
    }

    public void delete(int scoreId) {
        String sql = "DELETE FROM Score WHERE scoreId=?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            if (con == null) {
                throw new RuntimeException("Không thể kết nối database!");
            }
            ps.setInt(1, scoreId);
            ps.executeUpdate();
        } catch (Exception e) { 
            e.printStackTrace();
            throw new RuntimeException("Lỗi xóa điểm: " + e.getMessage(), e);
        }
    }
}