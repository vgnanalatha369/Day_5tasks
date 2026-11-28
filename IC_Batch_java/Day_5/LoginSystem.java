
import java.sql.*;
import java.util.Scanner;

public class LoginSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/login";
        String user = "root";
        String password = "Admin@123";

        try {

            // 1. Establish connection
            Connection con = DriverManager.getConnection(url, user, password);

            // 2. Create users table
            Statement st = con.createStatement();

            st.executeUpdate(
                "CREATE TABLE IF NOT EXISTS users (" +
                "user_id INT PRIMARY KEY, " +
                "username VARCHAR(50), " +
                "password VARCHAR(255), " +
                "email VARCHAR(100))"
            );

            // 3. User Registration
            System.out.println("----- USER REGISTRATION -----");

            System.out.print("Enter User ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Username: ");
            String username = sc.nextLine();

            System.out.print("Enter Password: ");
            String pass = sc.nextLine();

            System.out.print("Enter Email: ");
            String email = sc.nextLine();

            String insert =
                "INSERT INTO users VALUES(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(insert);

            ps.setInt(1, id);
            ps.setString(2, username);
            ps.setString(3, pass);
            ps.setString(4, email);

            ps.executeUpdate();

            System.out.println("Registration successful!");

            // 4. User Login
            System.out.println("\n----- USER LOGIN -----");

            System.out.print("Enter Username: ");
            String loginUser = sc.nextLine();

            System.out.print("Enter Password: ");
            String loginPass = sc.nextLine();

            // 5. Validate credentials
            String loginQuery =
                "SELECT * FROM users WHERE username = ? AND password = ?";

            PreparedStatement login =
                con.prepareStatement(loginQuery);

            login.setString(1, loginUser);
            login.setString(2, loginPass);

            ResultSet rs = login.executeQuery();

            // 6. Check login result
            if (rs.next()) {
                System.out.println("Login Successful!");
                System.out.println("Welcome " +
                    rs.getString("username"));
            } else {
                System.out.println("Invalid Username or Password!");
            }

            // 7. Close resources
            rs.close();
            ps.close();
            login.close();
            st.close();
            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
