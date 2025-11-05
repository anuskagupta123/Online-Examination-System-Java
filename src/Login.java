import java.sql.*;
import java.util.Scanner;

public class Login {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter username: ");
        String username = sc.nextLine();

        System.out.print("Enter password: ");
        String password = sc.nextLine();

        String url = "jdbc:mysql://localhost:3306/online_exam?useSSL=false&allowPublicKeyRetrieval=true";
        String user = "root";  
        String pass = "1234";  // ✅ Replace

        try {
            Connection con = DriverManager.getConnection(url, user, pass);

            String query = "SELECT * FROM users WHERE username=? AND password=?";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, username);
            pst.setString(2, password);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                String role = rs.getString("role");
                System.out.println("\n✅ Login Successful!");

                // ✅ Go to correct menu
                MainMenu.showMenu(username, role);

            } else {
                System.out.println("\n❌ Login Failed. Try again.");
            }

            con.close();

        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }
}
