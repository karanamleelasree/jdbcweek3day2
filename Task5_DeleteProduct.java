
import java.sql.*;
import java.util.Scanner;

public class Task5_DeleteProduct {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/inventory_db";
        String user = "root";
        String password = "your_password";

        try {
            Connection con = DriverManager.getConnection(url, user, password);
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter Product ID to delete: ");
            int id = sc.nextInt();

            String sql = "DELETE FROM products WHERE product_id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            System.out.println("Rows deleted: " + rows);

            if (rows > 0)
                System.out.println("Product deleted successfully!");
            else
                System.out.println("Product not found!");

            System.out.println("\nRemaining Products:");

            ResultSet rs = con.createStatement().executeQuery("SELECT * FROM products");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("product_id") + " " +
                    rs.getString("product_name") + " " +
                    rs.getString("category") + " " +
                    rs.getDouble("price") + " " +
                    rs.getInt("quantity")
                );
            }

            rs.close();
            ps.close();
            con.close();
            sc.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
