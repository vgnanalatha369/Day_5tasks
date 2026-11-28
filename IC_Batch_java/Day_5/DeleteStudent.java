
import java.sql.*;
import java.util.Scanner;

public class DeleteStudent {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/records";
        String user = "root";
        String password = "Admin@123";

        try {
            // 1. Establish connection
            Connection con = DriverManager.getConnection(url, user, password);

            // 2. Create student table
            Statement st = con.createStatement();

            st.executeUpdate(
                "CREATE TABLE IF NOT EXISTS students (" +
                "student_id INT PRIMARY KEY, " +
                "student_name VARCHAR(100), " +
                "age INT, " +
                "department VARCHAR(50))"
            );

            // 3. Insert 10 student records
            st.executeUpdate("INSERT IGNORE INTO students VALUES " +
                "(1,'Ravi',20,'CSE')," +
                "(2,'Kiran',21,'ECE')," +
                "(3,'Priya',19,'CSE')," +
                "(4,'Rahul',22,'EEE')," +
                "(5,'Sneha',20,'IT')," +
                "(6,'Arun',21,'CSE')," +
                "(7,'Divya',19,'ECE')," +
                "(8,'Manoj',22,'IT')," +
                "(9,'Keerthi',20,'CSE')," +
                "(10,'Suresh',21,'EEE')"
            );

            // 4. Display all students
            System.out.println("All Student Records:");

            displayStudents(con);

            // 5. Accept student ID
            System.out.print("\nEnter Student ID to delete: ");
            int id = sc.nextInt();

            // 6. Delete student record
            String sql = "DELETE FROM students WHERE student_id = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            // 7. Check whether record was deleted
            if (rows > 0) {
                System.out.println("Student record deleted successfully!");
            } else {
                System.out.println("No record deleted. Student ID not found.");
            }

            // 8. Display remaining students
            System.out.println("\nRemaining Student Records:");

            displayStudents(con);

            // 9. Close connections
            ps.close();
            st.close();
            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // Method to display students
    public static void displayStudents(Connection con)
            throws SQLException {

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery("SELECT * FROM students");

        while (rs.next()) {
            System.out.println(
                rs.getInt("student_id") + " " +
                rs.getString("student_name") + " " +
                rs.getInt("age") + " " +
                rs.getString("department")
            );
        }

        rs.close();
        st.close();
    }
}
