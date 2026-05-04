import java.sql.*;

public class DisplayStudents {
    public void execute() {
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT studentid, lname, fname, mi FROM students")) {

            while (rs.next()) {
                System.out.println();
                System.out.println("Student ID: " + rs.getString("studentid") +
                        ", Last Name: " + rs.getString("lname") +
                        ", First Name: " + rs.getString("fname") +
                        ", MI: " + rs.getString("mi"));
            }
        } catch (Exception e) {
            System.out.println();
            System.out.println("Error displaying students: " + e.getMessage());
        }
    }
}
