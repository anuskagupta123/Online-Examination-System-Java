import java.sql.*;
import java.util.Scanner;

public class Exam {

    public static void startExam(String username) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/online_exam?useSSL=false&allowPublicKeyRetrieval=true";
        String user = "root";
        String pass = "1234";  // ✅ Replace

        int score = 0;

        try {
            Connection con = DriverManager.getConnection(url, user, pass);

            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM questions");

            System.out.println("\n==============================");
            System.out.println("         ONLINE EXAM          ");
            System.out.println("==============================");
            System.out.println("Type X to exit anytime.\n");

            while (rs.next()) {
                System.out.println("Q" + rs.getInt("id") + ": " + rs.getString("question_text"));
                System.out.println("A. " + rs.getString("option_a"));
                System.out.println("B. " + rs.getString("option_b"));
                System.out.println("C. " + rs.getString("option_c"));
                System.out.println("D. " + rs.getString("option_d"));

                System.out.print("Your answer (A/B/C/D or X): ");
                String ans = sc.next().toUpperCase();

                if (ans.equals("X")) {
                    System.out.println("\nYou exited the exam.");
                    break;
                }

                if (ans.equals(rs.getString("correct_answer"))) {
                    score++;
                }
            }

            // ✅ Save score
            String save = "INSERT INTO results (username, score) VALUES (?, ?)";
            PreparedStatement pst = con.prepareStatement(save);
            pst.setString(1, username);
            pst.setInt(2, score);
            pst.executeUpdate();

            System.out.println("\n===== EXAM COMPLETED =====");
            System.out.println("Your Score: " + score);

            con.close();

        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }
}
