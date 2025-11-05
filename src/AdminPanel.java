import java.sql.*;
import java.util.Scanner;

public class AdminPanel {

    static final String url = "jdbc:mysql://localhost:3306/online_exam?useSSL=false&allowPublicKeyRetrieval=true";
    static final String user = "root";
    static final String pass = "1234";  // ✅ Replace

    public static void addQuestion() {
        Scanner sc = new Scanner(System.in);

        try {
            Connection con = DriverManager.getConnection(url, user, pass);

            System.out.println("\n===== ADD QUESTION =====");

            System.out.print("Enter question: ");
            String question = sc.nextLine();

            System.out.print("Option A: ");
            String A = sc.nextLine();

            System.out.print("Option B: ");
            String B = sc.nextLine();

            System.out.print("Option C: ");
            String C = sc.nextLine();

            System.out.print("Option D: ");
            String D = sc.nextLine();

            System.out.print("Correct Answer (A/B/C/D): ");
            String correct = sc.nextLine().toUpperCase();

            String query = "INSERT INTO questions (question_text, option_a, option_b, option_c, option_d, correct_answer) VALUES (?, ?, ?, ?, ?, ?)";

            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, question);
            pst.setString(2, A);
            pst.setString(3, B);
            pst.setString(4, C);
            pst.setString(5, D);
            pst.setString(6, correct);

            pst.executeUpdate();
            con.close();

            System.out.println("✅ Question Added Successfully!");

        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }

    public static void viewQuestions() {
        try {
            Connection con = DriverManager.getConnection(url, user, pass);

            System.out.println("\n===== ALL QUESTIONS =====");
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM questions");

            while (rs.next()) {
                System.out.println("\nQ" + rs.getInt("id") + ": " + rs.getString("question_text"));
                System.out.println("A. " + rs.getString("option_a"));
                System.out.println("B. " + rs.getString("option_b"));
                System.out.println("C. " + rs.getString("option_c"));
                System.out.println("D. " + rs.getString("option_d"));
                System.out.println("Correct: " + rs.getString("correct_answer"));
            }

            con.close();

        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }

    public static void viewResults() {
        try {
            Connection con = DriverManager.getConnection(url, user, pass);

            System.out.println("\n===== STUDENT RESULTS =====");
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM results");

            while (rs.next()) {
                System.out.println("\nUsername: " + rs.getString("username"));
                System.out.println("Score: " + rs.getInt("score"));
                System.out.println("Date: " + rs.getTimestamp("exam_date"));
            }

            con.close();

        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }
}
