import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            String url =
            "jdbc:mysql://localhost:3306/scam_detector";
            String user = "root";

            String password = "Kavya@518";

            Connection con =
            DriverManager.getConnection(
                    url,
                    user,
                    password);

            return con;

        } catch(Exception e) {

            e.printStackTrace();

            return null;
        }
    }
}