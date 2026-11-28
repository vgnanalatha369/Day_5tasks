
import java.sql.*;

public class CustomerPurchaseReport {

    public static void main(String[] args) {

        try {
            // 1. Establish connection
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/purchase",
                "root",
                "Admin@123"
            );

            Statement st = con.createStatement();

            // 2. Create customers table
            st.executeUpdate(
                "CREATE TABLE IF NOT EXISTS customers (" +
                "customer_id INT PRIMARY KEY, " +
                "customer_name VARCHAR(100), " +
                "email VARCHAR(100))"
            );

            // 3. Create products table
            st.executeUpdate(
                "CREATE TABLE IF NOT EXISTS products (" +
                "product_id INT PRIMARY KEY, " +
                "product_name VARCHAR(100), " +
                "price DOUBLE)"
            );

            // 4. Create orders table
            st.executeUpdate(
                "CREATE TABLE IF NOT EXISTS orders (" +
                "order_id INT PRIMARY KEY, " +
                "customer_id INT, " +
                "product_id INT, " +
                "quantity INT, " +
                "total_amount DOUBLE, " +
                "FOREIGN KEY (customer_id) REFERENCES customers(customer_id), " +
                "FOREIGN KEY (product_id) REFERENCES products(product_id))"
            );

            // 5. Insert customer records
            String customerSQL =
                "INSERT IGNORE INTO customers VALUES (?, ?, ?)";

            PreparedStatement cps =
                con.prepareStatement(customerSQL);

            String[][] customers = {
                {"1", "Rahul", "rahul@gmail.com"},
                {"2", "Priya", "priya@gmail.com"},
                {"3", "Kiran", "kiran@gmail.com"},
                {"4", "Sneha", "sneha@gmail.com"},
                {"5", "Arjun", "arjun@gmail.com"}
            };

            for (String[] c : customers) {
                cps.setInt(1, Integer.parseInt(c[0]));
                cps.setString(2, c[1]);
                cps.setString(3, c[2]);
                cps.executeUpdate();
            }

            // 6. Insert product records
            String productSQL =
                "INSERT IGNORE INTO products VALUES (?, ?, ?)";

            PreparedStatement pps =
                con.prepareStatement(productSQL);

            Object[][] products = {
                {1, "Laptop", 50000.0},
                {2, "Mobile", 20000.0},
                {3, "Headphones", 2500.0},
                {4, "Keyboard", 1500.0},
                {5, "Mouse", 800.0}
            };

            for (Object[] p : products) {
                pps.setInt(1, (int) p[0]);
                pps.setString(2, (String) p[1]);
                pps.setDouble(3, (double) p[2]);
                pps.executeUpdate();
            }

            // 7. Insert order records
            String orderSQL =
                "INSERT IGNORE INTO orders VALUES (?, ?, ?, ?, ?)";

            PreparedStatement ops =
                con.prepareStatement(orderSQL);

            int[][] orderDetails = {
                {1, 1, 1, 1},
                {2, 1, 2, 2},
                {3, 2, 3, 1},
                {4, 2, 4, 2},
                {5, 3, 5, 3},
                {6, 4, 1, 1},
                {7, 4, 3, 2}
            };

            for (int[] o : orderDetails) {
                ops.setInt(1, o[0]);
                ops.setInt(2, o[1]);
                ops.setInt(3, o[2]);
                ops.setInt(4, o[3]);

                // Calculate total amount
                double price = 0;

                PreparedStatement pricePS =
                    con.prepareStatement(
                        "SELECT price FROM products WHERE product_id = ?"
                    );

                pricePS.setInt(1, o[2]);

                ResultSet priceRS = pricePS.executeQuery();

                if (priceRS.next()) {
                    price = priceRS.getDouble("price");
                }

                ops.setDouble(5, price * o[3]);
                ops.executeUpdate();

                priceRS.close();
                pricePS.close();
            }

            System.out.println("Records inserted successfully.");

            // 8. Customer names with purchased products
            System.out.println("\n--- CUSTOMER PURCHASE DETAILS ---");

            String query =
                "SELECT c.customer_name, p.product_name, " +
                "o.quantity, o.total_amount " +
                "FROM customers c " +
                "INNER JOIN orders o ON c.customer_id = o.customer_id " +
                "INNER JOIN products p ON o.product_id = p.product_id";

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println(
                    rs.getString("customer_name") + " | " +
                    rs.getString("product_name") + " | " +
                    rs.getInt("quantity") + " | " +
                    rs.getDouble("total_amount")
                );
            }

            // 9. Display all customers including customers without orders
            System.out.println("\n--- ALL CUSTOMERS ---");

            String allCustomers =
                "SELECT c.customer_id, c.customer_name, " +
                "p.product_name, o.quantity, o.total_amount " +
                "FROM customers c " +
                "LEFT JOIN orders o ON c.customer_id = o.customer_id " +
                "LEFT JOIN products p ON o.product_id = p.product_id";

            PreparedStatement ps2 =
                con.prepareStatement(allCustomers);

            ResultSet rs2 = ps2.executeQuery();

            while (rs2.next()) {
                System.out.println(
                    rs2.getInt("customer_id") + " | " +
                    rs2.getString("customer_name") + " | " +
                    rs2.getString("product_name") + " | " +
                    rs2.getInt("quantity") + " | " +
                    rs2.getDouble("total_amount")
                );
            }

            // 10. Total number of orders for each customer
            System.out.println("\n--- CUSTOMER ORDER COUNT ---");

            String countQuery =
                "SELECT c.customer_name, COUNT(o.order_id) AS total_orders " +
                "FROM customers c " +
                "LEFT JOIN orders o ON c.customer_id = o.customer_id " +
                "GROUP BY c.customer_id, c.customer_name";

            PreparedStatement ps3 =
                con.prepareStatement(countQuery);

            ResultSet rs3 = ps3.executeQuery();

            while (rs3.next()) {
                System.out.println(
                    rs3.getString("customer_name") +
                    " : " + rs3.getInt("total_orders")
                );
            }

            // Close connection
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
