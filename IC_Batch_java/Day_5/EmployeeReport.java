
import java.sql.*;
import java.util.Scanner;

public class EmployeeReport {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/report_db";
        String user = "root";
        String password = "Admin@123";

        try {
            // 1. Establish connection
            Connection con = DriverManager.getConnection(url, user, password);

            // 2. Create employee table
            Statement st = con.createStatement();

            st.executeUpdate(
                "CREATE TABLE IF NOT EXISTS employees (" +
                "employee_id INT PRIMARY KEY, " +
                "employee_name VARCHAR(100), " +
                "department VARCHAR(50), " +
                "salary DOUBLE)"
            );

            // 3. Insert 10 employee records
            st.executeUpdate(
                "INSERT IGNORE INTO employees VALUES " +
                "(1,'Ravi','IT',50000)," +
                "(2,'Priya','HR',40000)," +
                "(3,'Kiran','IT',60000)," +
                "(4,'Sneha','Finance',45000)," +
                "(5,'Arun','HR',35000)," +
                "(6,'Divya','IT',55000)," +
                "(7,'Manoj','Finance',50000)," +
                "(8,'Keerthi','Sales',30000)," +
                "(9,'Rahul','Sales',40000)," +
                "(10,'Suresh','Finance',55000)"
            );

            System.out.println("Employee records inserted successfully!");

            // 4. Display employees by selected department
            System.out.print("\nEnter Department Name: ");
            String dept = sc.nextLine();

            String searchQuery =
                "SELECT * FROM employees WHERE department = ?";

            PreparedStatement ps = con.prepareStatement(searchQuery);
            ps.setString(1, dept);

            ResultSet rs = ps.executeQuery();

            System.out.println("\nEmployees in " + dept + " Department:");

            boolean found = false;

            while (rs.next()) {
                found = true;

                System.out.println(
                    rs.getInt("employee_id") + " " +
                    rs.getString("employee_name") + " " +
                    rs.getString("department") + " " +
                    rs.getDouble("salary")
                );
            }

            if (!found) {
                System.out.println("No employees found!");
            }

            // 5. Count employees in each department
            System.out.println("\nDepartment-wise Employee Count:");

            String countQuery =
                "SELECT department, COUNT(*) AS total " +
                "FROM employees GROUP BY department";

            ResultSet rs2 = st.executeQuery(countQuery);

            while (rs2.next()) {
                System.out.println(
                    rs2.getString("department") + " : " +
                    rs2.getInt("total")
                );
            }

            // 6. Calculate average salary
            System.out.println("\nAverage Employee Salary:");

            String avgQuery =
                "SELECT AVG(salary) AS average_salary FROM employees";

            ResultSet rs3 = st.executeQuery(avgQuery);

            if (rs3.next()) {
                System.out.println(
                    "Average Salary: " +
                    rs3.getDouble("average_salary")
                );
            }

            // 7. Display employees earning above department average
            System.out.println("\nEmployees Above Department Average:");

            String aboveQuery =
                "SELECT * FROM employees e " +
                "WHERE salary > (" +
                "SELECT AVG(salary) FROM employees " +
                "WHERE department = e.department)";

            ResultSet rs4 = st.executeQuery(aboveQuery);

            while (rs4.next()) {
                System.out.println(
                    rs4.getString("employee_name") + " " +
                    rs4.getString("department") + " " +
                    rs4.getDouble("salary")
                );
            }

            // 8. Close resources
            rs.close();
            rs2.close();
            rs3.close();
            rs4.close();
            ps.close();
            st.close();
            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
