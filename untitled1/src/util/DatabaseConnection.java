package util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnection {

    private static final String URL =
            "jdbc:sqlserver://localhost\\SQLEXPRESS;"
                    + "databaseName=StudentDB;"
                    + "encrypt=true;"
                    + "trustServerCertificate=true;"
                    + "integratedSecurity=true;";

    public static Connection getConnection() {
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            Connection con = DriverManager.getConnection(URL);
            if (con != null) {
                return con;
            }
        } catch (ClassNotFoundException e) {
            System.err.println("Không tìm thấy driver SQL Server!");
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("Lỗi kết nối database: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }
}
