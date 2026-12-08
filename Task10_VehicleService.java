
import java.sql.*;
import java.util.Scanner;

public class Task10_VehicleService {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/vehicle_db",
                "root", "your_password"
            );

            while (true) {
                System.out.println("\n1.Register Service  2.Display  3.Search Vehicle");
                System.out.println("4.Update Status  5.Update Charges  6.Delete Completed  7.Exit");

                System.out.print("Enter choice: ");
                int ch = sc.nextInt();
                sc.nextLine();

                if (ch == 1) {

                    System.out.print("Customer name: ");
                    String name = sc.nextLine();

                    System.out.print("Vehicle number: ");
                    String number = sc.nextLine();

                    System.out.print("Vehicle model: ");
                    String model = sc.nextLine();

                    System.out.print("Service type: ");
                    String type = sc.nextLine();

                    System.out.print("Service charge: ");
                    double charge = sc.nextDouble();
                    sc.nextLine();

                    if (charge < 0) {
                        System.out.println("Charge cannot be negative!");
                        continue;
                    }

                    System.out.print("Service status: ");
                    String status = sc.nextLine();

                    PreparedStatement ps = con.prepareStatement(
                        "INSERT INTO vehicle_services(customer_name,vehicle_number,vehicle_model,service_type,service_charge,service_status) VALUES(?,?,?,?,?,?)"
                    );

                    ps.setString(1, name);
                    ps.setString(2, number);
                    ps.setString(3, model);
                    ps.setString(4, type);
                    ps.setDouble(5, charge);
                    ps.setString(6, status);

                    ps.executeUpdate();
                    System.out.println("Service registered!");
                    ps.close();

                } else if (ch == 2 || ch == 3) {

                    String sql;

                    if (ch == 2) {
                        sql = "SELECT * FROM vehicle_services";
                        Statement st = con.createStatement();
                        ResultSet rs = st.executeQuery(sql);
                        display(rs);
                        rs.close();
                        st.close();
                    } else {
                        System.out.print("Enter Vehicle Number: ");
                        String number = sc.nextLine();

                        PreparedStatement ps = con.prepareStatement(
                            "SELECT * FROM vehicle_services WHERE vehicle_number=?"
                        );
                        ps.setString(1, number);

                        ResultSet rs = ps.executeQuery();
                        display(rs);

                        rs.close();
                        ps.close();
                    }

                } else if (ch == 4 || ch == 5) {

                    System.out.print("Enter Service ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    String sql;

                    if (ch == 4) {
                        System.out.print("New status: ");
                        String status = sc.nextLine();

                        sql = "UPDATE vehicle_services SET service_status=? WHERE service_id=?";
                        PreparedStatement ps = con.prepareStatement(sql);
                        ps.setString(1, status);
                        ps.setInt(2, id);

                        int rows = ps.executeUpdate();
                        System.out.println(rows > 0 ? "Status updated!" : "Service not found!");
                        ps.close();

                    } else {
                        System.out.print("New service charge: ");
                        double charge = sc.nextDouble();

                        if (charge < 0) {
                            System.out.println("Charge cannot be negative!");
                            continue;
                        }

                        sql = "UPDATE vehicle_services SET service_charge=? WHERE service_id=?";
                        PreparedStatement ps = con.prepareStatement(sql);
                        ps.setDouble(1, charge);
                        ps.setInt(2, id);

                        int rows = ps.executeUpdate();
                        System.out.println(rows > 0 ? "Charge updated!" : "Service not found!");
                        ps.close();
                    }

                } else if (ch == 6) {

                    PreparedStatement ps = con.prepareStatement(
                        "DELETE FROM vehicle_services WHERE service_status=?"
                    );
                    ps.setString(1, "Completed");

                    int rows = ps.executeUpdate();
                    System.out.println(rows + " completed service records deleted.");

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
        boolean found = false;

        while (rs.next()) {
            found = true;
            System.out.println(
                rs.getInt("service_id") + " " +
                rs.getString("customer_name") + " " +
                rs.getString("vehicle_number") + " " +
                rs.getString("vehicle_model") + " " +
                rs.getString("service_type") + " " +
                rs.getDouble("service_charge") + " " +
                rs.getString("service_status")
            );
        }

        if (!found) {
            System.out.println("No service records found!");
        }
    }
}
