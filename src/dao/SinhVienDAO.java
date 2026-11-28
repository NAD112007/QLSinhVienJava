package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SinhVienDAO {

    public List<String> getAllMaLop() {
        List<String> list = new ArrayList<>();
        String sql = "SELECT MaLop FROM Lop ORDER BY MaLop";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(rs.getString("MaLop"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<Object[]> search(String keyword) {
        List<Object[]> list = new ArrayList<>();
        String sql = "SELECT MaSV, HoTen, NgaySinh, GioiTinh, DiaChi, Email, MaLop "
                   + "FROM SinhVien WHERE MaSV LIKE ? OR HoTen LIKE ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            String key = "%" + keyword.trim() + "%";
            ps.setString(1, key);
            ps.setString(2, key);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Object[]{
                    rs.getString("MaSV"),
                    rs.getString("HoTen"),
                    rs.getDate("NgaySinh").toString(),
                    rs.getString("GioiTinh"),
                    rs.getString("DiaChi"),
                    rs.getString("Email"),
                    rs.getString("MaLop")
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean insert(String maSV, String hoTen, String ngaySinh, String gioiTinh,
                          String diaChi, String email, String maLop) {
        String sql = "INSERT INTO SinhVien (MaSV, HoTen, NgaySinh, GioiTinh, DiaChi, Email, MaLop) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maSV.trim());
            ps.setString(2, hoTen.trim());
            ps.setDate(3, Date.valueOf(ngaySinh.trim())); // Định dạng yyyy-MM-dd
            ps.setString(4, gioiTinh);
            ps.setString(5, diaChi.trim());
            ps.setString(6, email.trim());
            ps.setString(7, maLop);
            return ps.executeUpdate() > 0;
        } catch (SQLException | IllegalArgumentException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean update(String maSV, String hoTen, String ngaySinh, String gioiTinh,
                          String diaChi, String email, String maLop) {
        String sql = "UPDATE SinhVien SET HoTen = ?, NgaySinh = ?, GioiTinh = ?, "
                   + "DiaChi = ?, Email = ?, MaLop = ? WHERE MaSV = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, hoTen.trim());
            ps.setDate(2, Date.valueOf(ngaySinh.trim()));
            ps.setString(3, gioiTinh);
            ps.setString(4, diaChi.trim());
            ps.setString(5, email.trim());
            ps.setString(6, maLop);
            ps.setString(7, maSV.trim());
            return ps.executeUpdate() > 0;
        } catch (SQLException | IllegalArgumentException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean delete(String maSV) {
        String sql = "DELETE FROM SinhVien WHERE MaSV = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maSV.trim());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}