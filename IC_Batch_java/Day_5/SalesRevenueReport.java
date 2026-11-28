
import java.sql.*;
import java.util.Scanner;

public class SalesRevenueReport {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            // 1. Establish connection
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/revenue",
                "root",
                "Admin@123"
            );

            Statement st = con.createStatement();

            // 2. Create sales table
            String createTable = "CREATE TABLE IF NOT EXISTS sales (" +
                "sale_id INT PRIMARY KEY, " +
                "product_name VARCHAR(100), " +
                "quantity INT, " +
                "amount DOUBLE, " +
                "sale_date DATE)";

            st.executeUpdate(createTable);

            // 3. Insert 15 sales records
            String insert = "INSERT IGNORE INTO sales VALUES (?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(insert);

            String[] products = {
                "Laptop", "Mobile", "Keyboard", "Mouse", "Monitor",
                "Tablet", "Printer", "Headphones", "Speaker", "Camera",
                "Laptop", "Mobile", "Keyboard", "Mouse", "Monitor"
            };

            double[] amounts = {
                50000, 20000, 1500, 800, 12000,
                15000, 10000, 2500, 3000, 25000,
                55000, 22000, 1800, 900, 14000
            };

            for (int i = 0; i < 15; i++) {

                ps.setInt(1, i + 1);
                ps.setString(2, products[i]);
                ps.setInt(3, 1);
                ps.setDouble(4, amounts[i]);
                ps.setDate(5, Date.valueOf(
                    "2026-11-" + String.format("%02d", (i % 5) + 1)
                ));

                ps.executeUpdate();
            }

            System.out.println("15 sales records inserted successfully.");

            // 4. Display all sales
            System.out.println("\n----- ALL SALES RECORDS -----");

            ResultSet rs = st.executeQuery("SELECT * FROM sales");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("sale_id") + "  " +
                    rs.getString("product_name") + "  " +
                    rs.getInt("quantity") + "  " +
                    rs.getDouble("amount") + "  " +
                    rs.getDate("sale_date")
                );
            }

            // 5. Total revenue
            rs = st.executeQuery(
                "SELECT SUM(amount) AS total_revenue FROM sales"
            );

            if (rs.next()) {
                System.out.println("\nTotal Revenue: " +
                    rs.getDouble("total_revenue"));
            }

            // 6. Average sales amount
            rs = st.executeQuery(
                "SELECT AVG(amount) AS average_sales FROM sales"
            );

            if (rs.next()) {
                System.out.println("Average Sales: " +
                    rs.getDouble("average_sales"));
            }

            // 7. Highest sales amount
            rs = st.executeQuery(
                "SELECT MAX(amount) AS highest_sales FROM sales"
            );

            if (rs.next()) {
                System.out.println("Highest Sales: " +
                    rs.getDouble("highest_sales"));
            }

            // 8. Lowest sales amount
            rs = st.executeQuery(
                "SELECT MIN(amount) AS lowest_sales FROM sales"
            );

            if (rs.next()) {
                System.out.println("Lowest Sales: " +
                    rs.getDouble("lowest_sales"));
            }

            // 9. Count total transactions
            rs = st.executeQuery(
                "SELECT COUNT(*) AS total_transactions FROM sales"
            );

            if (rs.next()) {
                System.out.println("Total Transactions: " +
                    rs.getInt("total_transactions"));
            }

            // 10. Search sales by date
            System.out.print("\nEnter date (YYYY-MM-DD): ");
            String inputDate = sc.nextLine();

            String search = "SELECT * FROM sales WHERE sale_date = ?";

            PreparedStatement searchPs = con.prepareStatement(search);

            searchPs.setDate(1, Date.valueOf(inputDate));

            rs = searchPs.executeQuery();

            System.out.println("\n----- SALES ON " + inputDate + " -----");

            boolean found = false;

            while (rs.next()) {
                found = true;

                System.out.println(
                    rs.getInt("sale_id") + "  " +
                    rs.getString("product_name") + "  " +
                    rs.getDouble("amount") + "  " +
                    rs.getDate("sale_date")
                );
            }

            if (!found) {
                System.out.println("No sales found on this date.");
            }

            // Close connection
            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
