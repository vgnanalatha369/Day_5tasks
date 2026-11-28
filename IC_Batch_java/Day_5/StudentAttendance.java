
import java.sql.*;
import java.util.Scanner;

public class StudentAttendance {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/attendance";
        String user = "root";
        String password = "Admin@123";

        try {
            // 1. Establish connection
            Connection con = DriverManager.getConnection(url, user, password);

            // 2. Create attendance table
            Statement st = con.createStatement();

            st.executeUpdate(
                "CREATE TABLE IF NOT EXISTS attendance (" +
                "attendance_id INT PRIMARY KEY, " +
                "student_id INT, " +
                "student_name VARCHAR(100), " +
                "total_classes INT, " +
                "attended_classes INT, " +
                "attendance_percentage DOUBLE)"
            );

            // 3. Insert attendance details
            System.out.print("Enter Attendance ID: ");
            int aid = sc.nextInt();

            System.out.print("Enter Student ID: ");
            int sid = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Student Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Total Classes: ");
            int total = sc.nextInt();

            System.out.print("Enter Attended Classes: ");
            int attended = sc.nextInt();

            double percentage = (attended * 100.0) / total;

            String insert = "INSERT INTO attendance VALUES(?,?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(insert);

            ps.setInt(1, aid);
            ps.setInt(2, sid);
            ps.setString(3, name);
            ps.setInt(4, total);
            ps.setInt(5, attended);
            ps.setDouble(6, percentage);

            ps.executeUpdate();

            System.out.println("Attendance inserted successfully!");

            // 4. Display all attendance records
            System.out.println("\nAll Attendance Records:");

            displayAttendance(con,
                "SELECT * FROM attendance");

            // 5. Search attendance using student ID
            System.out.print("\nEnter Student ID to search: ");
            int searchId = sc.nextInt();

            PreparedStatement search = con.prepareStatement(
                "SELECT * FROM attendance WHERE student_id = ?"
            );

            search.setInt(1, searchId);

            ResultSet rs = search.executeQuery();

            if (rs.next()) {
                System.out.println("Student Name: " +
                    rs.getString("student_name"));

                System.out.println("Total Classes: " +
                    rs.getInt("total_classes"));

                System.out.println("Attended Classes: " +
                    rs.getInt("attended_classes"));

                System.out.println("Attendance Percentage: " +
                    rs.getDouble("attendance_percentage"));
            } else {
                System.out.println("Student not found!");
            }

            // 6. Update attendance after a new class
            System.out.print("\nEnter Student ID to update: ");
            int updateId = sc.nextInt();

            String updateQuery =
                "UPDATE attendance SET " +
                "total_classes = total_classes + 1, " +
                "attended_classes = attended_classes + 1, " +
                "attendance_percentage = " +
                "((attended_classes + 1) * 100.0) / " +
                "(total_classes + 1) " +
                "WHERE student_id = ?";

            PreparedStatement update = con.prepareStatement(updateQuery);

            update.setInt(1, updateId);

            int rows = update.executeUpdate();

            if (rows > 0) {
                System.out.println("Attendance updated successfully!");
            } else {
                System.out.println("Student ID not found!");
            }

            // 7. Display students below 75%
            System.out.println("\nStudents Below 75% Attendance:");

            displayAttendance(con,
                "SELECT * FROM attendance WHERE attendance_percentage < 75");

            // 8. Display students above 90%
            System.out.println("\nStudents Above 90% Attendance:");

            displayAttendance(con,
                "SELECT * FROM attendance WHERE attendance_percentage > 90");

            // 9. Close resources
            rs.close();
            ps.close();
            search.close();
            update.close();
            st.close();
            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // Method to display attendance
    public static void displayAttendance(Connection con, String query)
            throws SQLException {

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery(query);

        while (rs.next()) {
            System.out.println(
                rs.getInt("attendance_id") + " " +
                rs.getInt("student_id") + " " +
                rs.getString("student_name") + " " +
                rs.getInt("total_classes") + " " +
                rs.getInt("attended_classes") + " " +
                rs.getDouble("attendance_percentage") + "%"
            );
        }

        rs.close();
        st.close();
    }
}
