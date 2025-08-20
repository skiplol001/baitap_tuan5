package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class JDBCUtil {

    private static final String URL
            = "jdbc:sqlserver://localhost:1433;databaseName=QLSinhVien;encrypt=false";

    private static final String USER = "sa";
    private static final String PASS = "sa"; //Thay bằng mật khẩu SQL Server của bạn

    public static Connection getConnection() {
        Connection conn = null;
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            conn = DriverManager.getConnection(URL, USER, PASS);
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
        return conn;
    }
}
