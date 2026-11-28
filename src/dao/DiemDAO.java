package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class DiemDAO {

    public List<String> getAllMaSV() {
        List<String> list = new ArrayList<>();
        String sql = "SELECT MaSV FROM SinhVien ORDER BY MaSV";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(rs.getString("MaSV"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<String> getAllMaMH() {
        List<String> list = new ArrayList<>();
        String sql = "SELECT MaMH FROM MonHoc ORDER BY MaMH";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(rs.getString("MaMH"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<Object[]> search(String keyword) {
        List<Object[]> list = new ArrayList<>();
        String kw = (keyword == null) ? "" : keyword.trim();
        String sql = "SELECT MaSV, MaMH, DiemQT, DiemThi, DiemTK FROM Diem "
                   + "WHERE MaSV LIKE ? OR MaMH LIKE ? ORDER BY MaSV, MaMH";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + kw + "%");
            ps.setString(2, "%" + kw + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Object[]{
                        rs.getString("MaSV"),
                        rs.getString("MaMH"),
                        rs.getObject("DiemQT"),
                        rs.getObject("DiemThi"),
                        rs.getObject("DiemTK")
                    });
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean insert(String maSV, String maMH, Double diemQT, Double diemThi) {
        String sql = "INSERT INTO Diem(MaSV, MaMH, DiemQT, DiemThi) VALUES(?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maSV);
            ps.setString(2, maMH);
            if (diemQT == null) {
                ps.setNull(3, Types.FLOAT);
            } else {
                ps.setDouble(3, diemQT);
            }
            if (diemThi == null) {
                ps.setNull(4, Types.FLOAT);
            } else {
                ps.setDouble(4, diemThi);
            }
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean update(String maSV, String maMH, Double diemQT, Double diemThi) {
        String sql = "UPDATE Diem SET DiemQT = ?, DiemThi = ? WHERE MaSV = ? AND MaMH = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            if (diemQT == null) {
                ps.setNull(1, Types.FLOAT);
            } else {
                ps.setDouble(1, diemQT);
            }
            if (diemThi == null) {
                ps.setNull(2, Types.FLOAT);
            } else {
                ps.setDouble(2, diemThi);
            }
            ps.setString(3, maSV);
            ps.setString(4, maMH);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean delete(String maSV, String maMH) {
        String sql = "DELETE FROM Diem WHERE MaSV = ? AND MaMH = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maSV);
            ps.setString(2, maMH);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}