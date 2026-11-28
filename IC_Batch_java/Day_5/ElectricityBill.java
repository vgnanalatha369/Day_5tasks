
import java.sql.*;
import java.util.Scanner;

public class ElectricityBill {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/clg_db";
        String user = "root";
        String password = "Admin@123";

        try {
            // 1. Establish connection
            Connection con = DriverManager.getConnection(url, user, password);

            // 2. Create table
            Statement st = con.createStatement();

            st.executeUpdate(
                "CREATE TABLE IF NOT EXISTS electricity_bills (" +
                "bill_id INT PRIMARY KEY, " +
                "customer_name VARCHAR(100), " +
                "units_consumed INT, " +
                "amount DOUBLE, " +
                "payment_status VARCHAR(20))"
            );

            // 3. Insert bill details
            System.out.print("Enter Bill ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Customer Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Units Consumed: ");
            int units = sc.nextInt();

            System.out.print("Enter Amount: ");
            double amount = sc.nextDouble();
            sc.nextLine();

            System.out.print("Enter Payment Status (Paid/Unpaid): ");
            String status = sc.nextLine();

            String insert = "INSERT INTO electricity_bills VALUES(?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(insert);

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setInt(3, units);
            ps.setDouble(4, amount);
            ps.setString(5, status);

            ps.executeUpdate();

            System.out.println("Bill inserted successfully!");

            // 4. Display all bills
            System.out.println("\nAll Electricity Bills:");

            displayBills(con, "SELECT * FROM electricity_bills");

            // 5. Search bill using ID
            System.out.print("\nEnter Bill ID to search: ");
            int searchId = sc.nextInt();

            PreparedStatement search = con.prepareStatement(
                "SELECT * FROM electricity_bills WHERE bill_id = ?"
            );

            search.setInt(1, searchId);

            ResultSet rs = search.executeQuery();

            if (rs.next()) {
                System.out.println("Bill ID: " + rs.getInt("bill_id"));
                System.out.println("Customer: " + rs.getString("customer_name"));
                System.out.println("Units: " + rs.getInt("units_consumed"));
                System.out.println("Amount: " + rs.getDouble("amount"));
                System.out.println("Status: " + rs.getString("payment_status"));
            } else {
                System.out.println("Bill not found!");
            }

            // 6. Display unpaid bills
            System.out.println("\nUnpaid Bills:");

            displayBills(con,
                "SELECT * FROM electricity_bills WHERE payment_status = 'Unpaid'");

            // 7. Customers who consumed more than 200 units
            System.out.println("\nCustomers Consuming More Than 200 Units:");

            displayBills(con,
                "SELECT * FROM electricity_bills WHERE units_consumed > 200");

            // 8. Update payment status
            System.out.print("\nEnter Bill ID to update payment: ");
            int updateId = sc.nextInt();

            PreparedStatement update = con.prepareStatement(
                "UPDATE electricity_bills SET payment_status = 'Paid' WHERE bill_id = ?"
            );

            update.setInt(1, updateId);

            int rows = update.executeUpdate();

            if (rows > 0) {
                System.out.println("Payment status updated successfully!");
            } else {
                System.out.println("Bill ID not found!");
            }

            // 9. Display total unpaid amount
            String totalQuery =
                "SELECT SUM(amount) AS total FROM electricity_bills " +
                "WHERE payment_status = 'Unpaid'";

            ResultSet totalRs = st.executeQuery(totalQuery);

            if (totalRs.next()) {
                System.out.println("\nTotal Unpaid Amount: " +
                    totalRs.getDouble("total"));
            }

            // 10. Close connections
            rs.close();
            totalRs.close();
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

    // Method to display bills
    public static void displayBills(Connection con, String query)
            throws SQLException {

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery(query);

        while (rs.next()) {
            System.out.println(
                rs.getInt("bill_id") + " " +
                rs.getString("customer_name") + " " +
                rs.getInt("units_consumed") + " " +
                rs.getDouble("amount") + " " +
                rs.getString("payment_status")
            );
        }

        rs.close();
        st.close();
    }
}
