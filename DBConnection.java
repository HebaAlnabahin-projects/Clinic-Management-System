import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    // Method to connect to MySQL database
    public static Connection connect() {
        Connection conn = null;
        try {
            // Using JDBC driver to connect
            String url = "jdbc:mysql://localhost:3306/clinic_db";
            String user = "root";
            String password = "";
            conn = DriverManager.getConnection(url, user, password);
            System.out.println("Connected to Database!");
        } catch (Exception e) {
            System.out.println("Connection Failed: " + e.getMessage());
        }
        return conn;
    }
}
