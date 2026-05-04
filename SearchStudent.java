import java.sql.Connection;
import java.sql.*;
import java.util.Scanner;

public class SearchStudent {
    public void execute(Scanner scanner) {
        try (Connection conn = DatabaseConnection.getConnection()) {
            System.out.println();
            System.out.print("Enter Student ID to search: ");
            String id = scanner.nextLine();

            PreparedStatement psSearch = conn.prepareStatement("SELECT * FROM students WHERE studentid=?");
            psSearch.setString(1, id);
            ResultSet rs = psSearch.executeQuery();

            if (rs.next()) {
                System.out.println();
                System.out.println("Student found: " + rs.getString("studentid") + ", " +
                        rs.getString("lname") + ", " + rs.getString("fname") + ", " + rs.getString("mi"));
            } else {
                System.out.println();
                System.out.println("Student not found.");
            }
            rs.close();
            psSearch.close();
        } catch (Exception e) {
            System.out.println();
            System.out.println("Error searching student: " + e.getMessage());
        }
    }
}
