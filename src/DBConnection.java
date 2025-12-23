
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static final String URL = "jdbc:sqlserver://localhost:1433;databaseName=vendorDB;encrypt=true;trustServerCertificate=true";
    private static final String USER = "vaishu2";      // Replace with your MSSQL username
    private static final String PASSWORD = "StrongPassword@123";  // Replace with your MSSQL password

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
