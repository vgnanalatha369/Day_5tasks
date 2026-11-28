
import java.sql.*;
import java.util.Scanner;

public class UpdateCustomer {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/ctr_db";
        String user = "root";
        String password = "Admin@123";

        try {

            // 1. Establish connection
            Connection con = DriverManager.getConnection(url, user, password);

            // 2. Create customer table
            Statement st = con.createStatement();

            st.executeUpdate(
                "CREATE TABLE IF NOT EXISTS customers (" +
                "customer_id INT PRIMARY KEY, " +
                "customer_name VARCHAR(100), " +
                "email VARCHAR(100), " +
                "phone VARCHAR(20))"
            );

            // 3. Insert 10 customer records
            st.executeUpdate(
                "INSERT IGNORE INTO customers VALUES " +
                "(1,'Ravi','ravi@gmail.com','9876543210')," +
                "(2,'Priya','priya@gmail.com','9876543211')," +
                "(3,'Kiran','kiran@gmail.com','9876543212')," +
                "(4,'Sneha','sneha@gmail.com','9876543213')," +
                "(5,'Arun','arun@gmail.com','9876543214')," +
                "(6,'Divya','divya@gmail.com','9876543215')," +
                "(7,'Manoj','manoj@gmail.com','9876543216')," +
                "(8,'Keerthi','keerthi@gmail.com','9876543217')," +
                "(9,'Rahul','rahul@gmail.com','9876543218')," +
                "(10,'Suresh','suresh@gmail.com','9876543219')"
            );

            System.out.println("Customer records inserted successfully!");

            // 4. Accept customer ID
            System.out.print("\nEnter Customer ID to search: ");
            int id = sc.nextInt();
            sc.nextLine();

            // 5. Search customer details
            String searchQuery =
                "SELECT * FROM customers WHERE customer_id = ?";

            PreparedStatement search =
                con.prepareStatement(searchQuery);

            search.setInt(1, id);

            ResultSet rs = search.executeQuery();

            if (rs.next()) {

                // 6. Display existing details
                System.out.println("\nExisting Customer Details:");

                System.out.println("Customer ID: " +
                    rs.getInt("customer_id"));

                System.out.println("Customer Name: " +
                    rs.getString("customer_name"));

                System.out.println("Email: " +
                    rs.getString("email"));

                System.out.println("Phone: " +
                    rs.getString("phone"));

                // 7. Accept new contact details
                System.out.print("\nEnter New Email: ");
                String newEmail = sc.nextLine();

                System.out.print("Enter New Phone Number: ");
                String newPhone = sc.nextLine();

                // 8. Update customer details
                String updateQuery =
                    "UPDATE customers SET email = ?, phone = ? " +
                    "WHERE customer_id = ?";

                PreparedStatement update =
                    con.prepareStatement(updateQuery);

                update.setString(1, newEmail);
                update.setString(2, newPhone);
                update.setInt(3, id);

                int rows = update.executeUpdate();

                if (rows > 0) {
                    System.out.println("\nCustomer details updated successfully!");
                } else {
                    System.out.println("\nNo changes were made.");
                }

                update.close();

                // 9. Retrieve updated details
                String finalQuery =
                    "SELECT * FROM customers WHERE customer_id = ?";

                PreparedStatement finalPs =
                    con.prepareStatement(finalQuery);

                finalPs.setInt(1, id);

                ResultSet finalRs = finalPs.executeQuery();

                if (finalRs.next()) {

                    System.out.println("\nUpdated Customer Details:");

                    System.out.println("Customer ID: " +
                        finalRs.getInt("customer_id"));

                    System.out.println("Customer Name: " +
                        finalRs.getString("customer_name"));

                    System.out.println("Email: " +
                        finalRs.getString("email"));

                    System.out.println("Phone: " +
                        finalRs.getString("phone"));
                }

                finalRs.close();
                finalPs.close();

            } else {
                System.out.println("Customer ID not found!");
            }

            // 10. Close resources
            rs.close();
            search.close();
            st.close();
            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
