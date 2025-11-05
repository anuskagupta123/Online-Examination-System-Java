// ❌ REMOVE this if present:
// package src;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBTest {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/online_exam";
        String user = "root";
        String password = "your_password"; // replace with actual password

        try {
            Connection con = DriverManager.getConnection(url, user, password);
            System.out.println("✅ Connection successful!");
            con.close();
        } catch (SQLException e) {
            System.out.println("❌ Connection failed!");
            e.printStackTrace();
        }
    }
}
