import java.sql.Connection;
import java.sql.PreparedStatement;

public class HistoryManager {

    public static void saveHistory(
            String message,
            int risk,
            String level) {

        try {

            Connection con =
                    DBConnection.getConnection();

            String sql =
            "INSERT INTO analysis_history(message_text,risk_score,risk_level) VALUES(?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, message);
            ps.setInt(2, risk);
            ps.setString(3, level);

            ps.executeUpdate();

            System.out.println("Data Saved Successfully");

            con.close();

        } catch(Exception e) {

            e.printStackTrace();
        }
    }
public static void showHistory() {

    try {

        Connection con =
                DBConnection.getConnection();

        String sql =
                "SELECT * FROM analysis_history ORDER BY id DESC";

        java.sql.Statement st =
                con.createStatement();

        java.sql.ResultSet rs =
                st.executeQuery(sql);

        System.out.println("\n===== ANALYSIS HISTORY =====");

        while(rs.next()) {

            System.out.println("ID: " +
                    rs.getInt("id"));

            System.out.println("Message: " +
                    rs.getString("message_text"));

            System.out.println("Risk Score: " +
                    rs.getInt("risk_score"));

            System.out.println("Risk Level: " +
                    rs.getString("risk_level"));

            System.out.println("Date: " +
                    rs.getTimestamp("analysis_date"));

            System.out.println("----------------------");
        }

        con.close();

    } catch(Exception e) {

        e.printStackTrace();
    }
}
}
