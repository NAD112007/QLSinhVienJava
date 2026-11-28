package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    // Khớp với instance SQL Server (ví dụ SQLEXPRESS) và CSDL QL_SinhVien
    private static final String URL =
            "jdbc:sqlserver://localhost\\SQLEXPRESS:1433;"
            + "databaseName=QL_SinhVien;"
            + "encrypt=true;trustServerCertificate=true;";
    private static final String USER = "sa";
    private static final String PASSWORD = "123"; // Đổi đúng mật khẩu sa của bạn

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}