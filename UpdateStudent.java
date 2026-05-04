import java.sql.*;
import java.util.Scanner;

public class UpdateStudent {
    public void execute(Scanner scanner) {
        try (Connection conn = DatabaseConnection.getConnection()) {
            System.out.print("Enter Student ID to update: ");
            String id = scanner.nextLine();

            PreparedStatement psSearch = conn.prepareStatement("SELECT * FROM students WHERE studentid = ?");
            psSearch.setString(1, id);
            ResultSet rs = psSearch.executeQuery();

            if (rs.next()) {
                System.out.println();
                System.out.println("Current: " + rs.getString("studentid") + ", " +
                        rs.getString("lname") + ", " + rs.getString("fname") + ", " + rs.getString("mi"));

                System.out.println();
                System.out.print("Enter New Last Name: ");
                String lname = scanner.nextLine();

                System.out.println();
                System.out.print("Enter New First Name: ");
                String fname = scanner.nextLine();

                System.out.println();
                System.out.print("Enter New Middle Initial: ");
                String mi = scanner.nextLine();

                PreparedStatement psUpdate = conn.prepareStatement(
                        "UPDATE students SET lname=?, fname=?, mi=? WHERE studentid=?");
                psUpdate.setString(1, lname);
                psUpdate.setString(2, fname);
                psUpdate.setString(3, mi);
                psUpdate.setString(4, id);

                if (psUpdate.executeUpdate() > 0) {
                    System.out.println();
                    System.out.println("Student updated successfully.");
                }
                psUpdate.close();
            } else {
                System.out.println();
                System.out.println("Student not found.");
            }
            rs.close();
            psSearch.close();
        } catch (Exception e) {
            System.out.println();
            System.out.println("Error updating student: " + e.getMessage());
        }
    }
}
