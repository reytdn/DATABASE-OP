import java.sql.*;
import java.util.Scanner;

public class DeleteStudent {
    public void execute(Scanner scanner) {
        try (Connection conn = DatabaseConnection.getConnection()) {
            System.out.println();
            System.out.print("Enter Student ID to delete: ");
            String id = scanner.nextLine();

            PreparedStatement psDelete = conn.prepareStatement("DELETE FROM students WHERE studentid=?");
            psDelete.setString(1, id);

            if (psDelete.executeUpdate() > 0) {
                System.out.println();
                System.out.println("Student deleted successfully.");
            } else {
                System.out.println();
                System.out.println("Student not found.");
            }
            psDelete.close();
        } catch (Exception e) {
            System.out.println();
            System.out.println("Error deleting student: " + e.getMessage());
        }
    }
}
