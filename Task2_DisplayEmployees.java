
import java.sql.*;

public class Task2_DisplayEmployees {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/company_db";
        String user = "root";
        String password = "your_password";

        try {
            Connection con = DriverManager.getConnection(url, user, password);

            String sql = "SELECT * FROM employees";
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(sql);

            System.out.println("ID\tName\tDesignation\tDepartment\tSalary");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("employee_id") + "\t" +
                    rs.getString("employee_name") + "\t" +
                    rs.getString("designation") + "\t" +
                    rs.getString("department") + "\t" +
                    rs.getDouble("salary")
                );
            }

            rs.close();
            st.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
