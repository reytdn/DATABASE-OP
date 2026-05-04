import java.sql.*;
import java.util.Scanner;

public class AddStudent {
    public void execute(Scanner scanner) {
        try (Connection conn = DatabaseConnection.getConnection()) {
            System.out.println();
            System.out.print("Enter Student ID: ");
            String id = scanner.nextLine();
            System.out.println();
            System.out.print("Enter Last Name: ");
            String lname = scanner.nextLine();
            System.out.println();
            System.out.print("Enter First Name: ");
            String fname = scanner.nextLine();
            System.out.println();
            System.out.print("Enter Middle Initial: ");
            String mi = scanner.nextLine();

            String insert = "INSERT INTO students (studentid, lname, fname, mi) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(insert);
            ps.setString(1, id);
            ps.setString(2, lname);
            ps.setString(3, fname);
            ps.setString(4, mi);

            if (ps.executeUpdate() > 0) {
                System.out.println();
                System.out.println("Student added successfully.");
            }
            ps.close();
        } catch (Exception e) {
            System.out.println();
            System.out.println("Error adding student: " + e.getMessage());
        }
    }
}
