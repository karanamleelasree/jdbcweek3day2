
import java.sql.*;
import java.util.Scanner;

public class Task9_CourseEnrollment {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/course_db",
                "root", "your_password"
            );

            while (true) {
                System.out.println("\n1.Insert  2.Display  3.Search by Email");
                System.out.println("4.Update Amount Paid  5.Delete  6.Pending Fees  7.Exit");

                System.out.print("Enter choice: ");
                int ch = sc.nextInt();
                sc.nextLine();

                if (ch == 1) {

                    System.out.print("Student name: ");
                    String name = sc.nextLine();

                    System.out.print("Email: ");
                    String email = sc.nextLine();

                    System.out.print("Course name: ");
                    String course = sc.nextLine();

                    System.out.print("Course fee: ");
                    double fee = sc.nextDouble();

                    System.out.print("Amount paid: ");
                    double paid = sc.nextDouble();

                    if (fee < 0 || paid < 0 || paid > fee) {
                        System.out.println("Invalid fee or payment!");
                        continue;
                    }

                    String status = paid >= fee ? "Paid" : "Pending";

                    PreparedStatement ps = con.prepareStatement(
                        "INSERT INTO enrollments(student_name,email,course_name,course_fee,amount_paid,status) VALUES(?,?,?,?,?,?)"
                    );

                    ps.setString(1, name);
                    ps.setString(2, email);
                    ps.setString(3, course);
                    ps.setDouble(4, fee);
                    ps.setDouble(5, paid);
                    ps.setString(6, status);

                    ps.executeUpdate();
                    System.out.println("Enrollment successful!");
                    ps.close();

                } else if (ch == 2 || ch == 6) {

                    String sql = ch == 2 ?
                        "SELECT * FROM enrollments" :
                        "SELECT * FROM enrollments WHERE amount_paid < course_fee";

                    Statement st = con.createStatement();
                    ResultSet rs = st.executeQuery(sql);

                    display(rs);

                    rs.close();
                    st.close();

                } else if (ch == 3) {

                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();

                    PreparedStatement ps = con.prepareStatement(
                        "SELECT * FROM enrollments WHERE email=?"
                    );
                    ps.setString(1, email);

                    ResultSet rs = ps.executeQuery();
                    display(rs);

                    rs.close();
                    ps.close();

                } else if (ch == 4) {

                    System.out.print("Enrollment ID: ");
                    int id = sc.nextInt();

                    System.out.print("New amount paid: ");
                    double paid = sc.nextDouble();

                    PreparedStatement ps = con.prepareStatement(
                        "UPDATE enrollments SET amount_paid=?, status=CASE WHEN ? >= course_fee THEN 'Paid' ELSE 'Pending' END WHERE enrollment_id=? AND ? >= 0 AND ? <= course_fee"
                    );

                    ps.setDouble(1, paid);
                    ps.setDouble(2, paid);
                    ps.setInt(3, id);
                    ps.setDouble(4, paid);
                    ps.setDouble(5, paid);

                    int rows = ps.executeUpdate();
                    System.out.println(rows > 0 ? "Payment updated!" : "Invalid amount or enrollment not found!");
                    ps.close();

                } else if (ch == 5) {

                    System.out.print("Enrollment ID: ");
                    int id = sc.nextInt();

                    PreparedStatement ps = con.prepareStatement(
                        "DELETE FROM enrollments WHERE enrollment_id=?"
                    );
                    ps.setInt(1, id);

                    int rows = ps.executeUpdate();
                    System.out.println(rows > 0 ? "Enrollment deleted!" : "Enrollment not found!");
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

    static void display(ResultSet rs) throws SQLException {
        while (rs.next()) {
            System.out.println(
                rs.getInt("enrollment_id") + " " +
                rs.getString("student_name") + " " +
                rs.getString("email") + " " +
                rs.getString("course_name") + " " +
                rs.getDouble("course_fee") + " " +
                rs.getDouble("amount_paid") + " " +
                rs.getString("status")
            );
        }
    }
}
