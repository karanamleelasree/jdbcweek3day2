
import java.sql.*;
import java.util.Scanner;

public class Task6_LibraryManagement {

    static Scanner sc = new Scanner(System.in);

    static Connection connect() throws SQLException {
        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/library_db",
            "root", "your_password"
        );
    }

    public static void main(String[] args) {

        try {
            Connection con = connect();

            while (true) {
                System.out.println("\n1.Insert  2.Display  3.Search");
                System.out.println("4.Update  5.Delete  6.Available Books  7.Exit");

                System.out.print("Enter choice: ");
                int ch = sc.nextInt();
                sc.nextLine();

                if (ch == 1) {
                    System.out.print("Book name: ");
                    String name = sc.nextLine();

                    System.out.print("Author: ");
                    String author = sc.nextLine();

                    System.out.print("Price: ");
                    double price = sc.nextDouble();

                    System.out.print("Available copies: ");
                    int copies = sc.nextInt();

                    PreparedStatement ps = con.prepareStatement(
                        "INSERT INTO books(book_name,author,price,available_copies) VALUES(?,?,?,?)"
                    );

                    ps.setString(1, name);
                    ps.setString(2, author);
                    ps.setDouble(3, price);
                    ps.setInt(4, copies);

                    ps.executeUpdate();
                    System.out.println("Book inserted!");
                    ps.close();

                } else if (ch == 2 || ch == 6) {

                    String sql = ch == 2 ?
                        "SELECT * FROM books" :
                        "SELECT * FROM books WHERE available_copies > 0";

                    Statement st = con.createStatement();
                    ResultSet rs = st.executeQuery(sql);

                    while (rs.next()) {
                        System.out.println(
                            rs.getInt("book_id") + " " +
                            rs.getString("book_name") + " " +
                            rs.getString("author") + " " +
                            rs.getDouble("price") + " " +
                            rs.getInt("available_copies")
                        );
                    }

                    rs.close();
                    st.close();

                } else if (ch == 3) {

                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();

                    PreparedStatement ps = con.prepareStatement(
                        "SELECT * FROM books WHERE book_id=?"
                    );
                    ps.setInt(1, id);

                    ResultSet rs = ps.executeQuery();

                    if (rs.next()) {
                        System.out.println(rs.getString("book_name") +
                            " | " + rs.getString("author") +
                            " | " + rs.getDouble("price") +
                            " | " + rs.getInt("available_copies"));
                    } else {
                        System.out.println("Book not found!");
                    }

                    rs.close();
                    ps.close();

                } else if (ch == 4) {

                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();

                    System.out.print("New price: ");
                    double price = sc.nextDouble();

                    System.out.print("New available copies: ");
                    int copies = sc.nextInt();

                    PreparedStatement ps = con.prepareStatement(
                        "UPDATE books SET price=?, available_copies=? WHERE book_id=?"
                    );

                    ps.setDouble(1, price);
                    ps.setInt(2, copies);
                    ps.setInt(3, id);

                    int rows = ps.executeUpdate();
                    System.out.println(rows > 0 ? "Book updated!" : "Book not found!");
                    ps.close();

                } else if (ch == 5) {

                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();

                    PreparedStatement ps = con.prepareStatement(
                        "DELETE FROM books WHERE book_id=?"
                    );
                    ps.setInt(1, id);

                    int rows = ps.executeUpdate();
                    System.out.println(rows > 0 ? "Book deleted!" : "Book not found!");
                    ps.close();

                } else if (ch == 7) {
                    break;
                } else {
                    System.out.println("Invalid choice!");
                }
            }

            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
