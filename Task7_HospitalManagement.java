
import java.sql.*;
import java.util.Scanner;

public class Task7_HospitalManagement {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/hospital_db",
                "root", "your_password"
            );

            while (true) {
                System.out.println("\n1.Register  2.Display  3.Search");
                System.out.println("4.Update  5.Delete  6.Search by Doctor  7.Exit");

                System.out.print("Enter choice: ");
                int ch = sc.nextInt();
                sc.nextLine();

                if (ch == 1) {
                    System.out.print("Patient name: ");
                    String name = sc.nextLine();

                    System.out.print("Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Disease: ");
                    String disease = sc.nextLine();

                    System.out.print("Doctor name: ");
                    String doctor = sc.nextLine();

                    System.out.print("Consultation fee: ");
                    double fee = sc.nextDouble();

                    PreparedStatement ps = con.prepareStatement(
                        "INSERT INTO patients(patient_name,age,disease,doctor_name,consultation_fee) VALUES(?,?,?,?,?)"
                    );

                    ps.setString(1, name);
                    ps.setInt(2, age);
                    ps.setString(3, disease);
                    ps.setString(4, doctor);
                    ps.setDouble(5, fee);

                    ps.executeUpdate();
                    System.out.println("Patient registered!");
                    ps.close();

                } else if (ch == 2 || ch == 6) {

                    String sql;

                    if (ch == 2) {
                        sql = "SELECT * FROM patients";
                    } else {
                        System.out.print("Enter Doctor name: ");
                        String doctor = sc.nextLine();

                        sql = "SELECT * FROM patients WHERE doctor_name=?";
                        PreparedStatement ps = con.prepareStatement(sql);
                        ps.setString(1, doctor);

                        ResultSet rs = ps.executeQuery();
                        display(rs);
                        rs.close();
                        ps.close();
                        continue;
                    }

                    Statement st = con.createStatement();
                    ResultSet rs = st.executeQuery(sql);
                    display(rs);
                    rs.close();
                    st.close();

                } else if (ch == 3) {

                    System.out.print("Enter Patient ID: ");
                    int id = sc.nextInt();

                    PreparedStatement ps = con.prepareStatement(
                        "SELECT * FROM patients WHERE patient_id=?"
                    );
                    ps.setInt(1, id);

                    ResultSet rs = ps.executeQuery();
                    display(rs);
                    rs.close();
                    ps.close();

                } else if (ch == 4) {

                    System.out.print("Patient ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("New Doctor name: ");
                    String doctor = sc.nextLine();

                    System.out.print("New consultation fee: ");
                    double fee = sc.nextDouble();

                    PreparedStatement ps = con.prepareStatement(
                        "UPDATE patients SET doctor_name=?,consultation_fee=? WHERE patient_id=?"
                    );

                    ps.setString(1, doctor);
                    ps.setDouble(2, fee);
                    ps.setInt(3, id);

                    int rows = ps.executeUpdate();
                    System.out.println(rows > 0 ? "Patient updated!" : "Patient not found!");
                    ps.close();

                } else if (ch == 5) {

                    System.out.print("Patient ID: ");
                    int id = sc.nextInt();

                    PreparedStatement ps = con.prepareStatement(
                        "DELETE FROM patients WHERE patient_id=?"
                    );
                    ps.setInt(1, id);

                    int rows = ps.executeUpdate();
                    System.out.println(rows > 0 ? "Patient deleted!" : "Patient not found!");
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
                rs.getInt("patient_id") + " " +
                rs.getString("patient_name") + " " +
                rs.getInt("age") + " " +
                rs.getString("disease") + " " +
                rs.getString("doctor_name") + " " +
                rs.getDouble("consultation_fee")
            );
        }

        if (!found) {
            System.out.println("No patient records found!");
        }
    }
}
