import java.util.Scanner;

public class MainMenu {

    public static void showMenu(String username, String role) {

        Scanner sc = new Scanner(System.in);

        if (role.equals("admin")) {
            // Admin menu
            while (true) {
                System.out.println("\n===== ADMIN MENU =====");
                System.out.println("1. Add Question");
                System.out.println("2. View All Questions");
                System.out.println("3. View Student Results");
                System.out.println("4. Logout");

                System.out.print("Enter choice: ");
                int choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        AdminPanel.addQuestion();
                        break;
                    case 2:
                        AdminPanel.viewQuestions();
                        break;
                    case 3:
                        AdminPanel.viewResults();
                        break;
                    case 4:
                        System.out.println("Logged out.");
                        return;
                    default:
                        System.out.println("Invalid choice!");
                }
            }
        } else {
            // Student menu
            while (true) {
                System.out.println("\n===== STUDENT MENU =====");
                System.out.println("1. Start Exam");
                System.out.println("2. Exit");

                System.out.print("Enter choice: ");
                int choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        Exam.startExam(username);
                        break;
                    case 2:
                        System.out.println("Goodbye!");
                        return;
                    default:
                        System.out.println("Invalid choice!");
                }
            }
        }
    }
}
