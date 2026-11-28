
import java.sql.*;
import java.util.Scanner;

public class SearchProducts {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/search_db";
        String user = "root";
        String password = "Admin@123";

        try {
            // 1. Establish connection
            Connection con = DriverManager.getConnection(url, user, password);

            // 2. Create product table
            Statement st = con.createStatement();

            st.executeUpdate(
                "CREATE TABLE IF NOT EXISTS products (" +
                "product_id INT PRIMARY KEY, " +
                "product_name VARCHAR(100), " +
                "price DOUBLE)"
            );

            // 3. Insert 10 products
            st.executeUpdate(
                "INSERT IGNORE INTO products VALUES " +
                "(1,'Laptop',55000)," +
                "(2,'Mobile',15000)," +
                "(3,'Headphones',2000)," +
                "(4,'Keyboard',1200)," +
                "(5,'Mouse',500)," +
                "(6,'Monitor',12000)," +
                "(7,'Tablet',25000)," +
                "(8,'Smart Watch',3500)," +
                "(9,'Printer',8000)," +
                "(10,'Speaker',3000)"
            );

            System.out.println("Products inserted successfully!");

            // 4. Accept minimum and maximum price
            System.out.print("Enter Minimum Price: ");
            double min = sc.nextDouble();

            System.out.print("Enter Maximum Price: ");
            double max = sc.nextDouble();

            // 5. Search products using BETWEEN
            String sql =
                "SELECT product_name, price FROM products " +
                "WHERE price BETWEEN ? AND ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setDouble(1, min);
            ps.setDouble(2, max);

            // 6. Execute query
            ResultSet rs = ps.executeQuery();

            // 7. Display matching products
            boolean found = false;

            System.out.println("\nProducts Within Price Range:");

            while (rs.next()) {

                found = true;

                System.out.println(
                    "Product Name: " + rs.getString("product_name")
                );

                System.out.println(
                    "Price: " + rs.getDouble("price")
                );

                System.out.println("----------------------");
            }

            // 8. Check whether products are available
            if (!found) {
                System.out.println("No products available in this price range.");
            }

            // 9. Close connections
            rs.close();
            ps.close();
            st.close();
            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
