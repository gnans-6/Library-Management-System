import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class dbconnection {

    private static final String URL =
        "jdbc:mysql://localhost:3306/library_db";

    private static final String USER = "root";

    // Read password securely from environment variable
    private static final String PASSWORD =
        System.getenv("DB_PASSWORD");

    // Database Connection
    public static Connection getConnection() {

        if (PASSWORD == null) {
            System.out.println(
                "Database password not configured!"
            );
            return null;
        }

        try {

            Connection con = DriverManager.getConnection(
                URL, USER, PASSWORD
            );

            System.out.println("MySQL Connected Successfully!");

            return con;

        } catch (SQLException e) {

            System.out.println("Database Connection Failed!");
            System.out.println(e.getMessage());

            return null;
        }
    }

    // Test Connection
    public static void main(String[] args) {

        Connection con = getConnection();

        try {

            if (con != null) {
                con.close();
                System.out.println("Connection Closed!");
            }

        } catch (SQLException e) {

            System.out.println(e.getMessage());

        }
    }
}