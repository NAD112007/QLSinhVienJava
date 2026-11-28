package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class LopDAO {

    public List<Object[]> search(String keyword) {
        List<Object[]> list = new ArrayList<>();
        String kw = (keyword == null) ? "" : keyword.trim();
        String sql = "SELECT MaLop, TenLop, Khoa FROM Lop "
                   + "WHERE MaLop LIKE ? OR TenLop LIKE ? OR Khoa LIKE ? ORDER BY MaLop";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            String pattern = "%" + kw + "%";
            ps.setString(1, pattern);
            ps.setString(2, pattern);
            ps.setString(3, pattern);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Object[]{
                        rs.getString("MaLop"),
                        rs.getString("TenLop"),
                        rs.getString("Khoa")
                    });
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean insert(String maLop, String tenLop, String khoa) {
        String sql = "INSERT INTO Lop(MaLop, TenLop, Khoa) VALUES(?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maLop);
            ps.setString(2, tenLop);
            ps.setString(3, khoa);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean update(String maLop, String tenLop, String khoa) {
        String sql = "UPDATE Lop SET TenLop = ?, Khoa = ? WHERE MaLop = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, tenLop);
            ps.setString(2, khoa);
            ps.setString(3, maLop);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean delete(String maLop) {
        String sql = "DELETE FROM Lop WHERE MaLop = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maLop);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}