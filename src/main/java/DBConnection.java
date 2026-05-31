import java.sql.*;

public class DBConnection {

    public static Connection connect() {

        Connection conn = null;

        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");

            conn = DriverManager.getConnection(
                "jdbc:oracle:thin:@localhost:1521:XE",
                "system",
                "00000"
            );

            System.out.println("Connected");

        } catch (Exception e) {
            System.out.println("Connection Error: " + e);
        }

        return conn;
    }
}