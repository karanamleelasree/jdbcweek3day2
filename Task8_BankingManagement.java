
import java.sql.*;
import java.util.Scanner;

public class Task8_BankingManagement {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/bank_db",
                "root", "your_password"
            );

            while (true) {
                System.out.println("\n1.Create Account  2.Display  3.Search");
                System.out.println("4.Deposit  5.Withdraw  6.Exit");

                System.out.print("Enter choice: ");
                int ch = sc.nextInt();
                sc.nextLine();

                if (ch == 1) {

                    System.out.print("Account holder: ");
                    String name = sc.nextLine();

                    System.out.print("Account number: ");
                    String number = sc.nextLine();

                    System.out.print("Initial balance: ");
                    double balance = sc.nextDouble();

                    if (balance < 0) {
                        System.out.println("Balance cannot be negative!");
                        continue;
                    }

                    PreparedStatement ps = con.prepareStatement(
                        "INSERT INTO accounts(account_holder,account_number,balance) VALUES(?,?,?)"
                    );

                    ps.setString(1, name);
                    ps.setString(2, number);
                    ps.setBigDecimal(3, new java.math.BigDecimal(balance));

                    ps.executeUpdate();
                    System.out.println("Account created!");
                    ps.close();

                } else if (ch == 2) {

                    Statement st = con.createStatement();
                    ResultSet rs = st.executeQuery("SELECT * FROM accounts");

                    while (rs.next()) {
                        System.out.println(
                            rs.getInt("account_id") + " " +
                            rs.getString("account_holder") + " " +
                            rs.getString("account_number") + " " +
                            rs.getBigDecimal("balance")
                        );
                    }

                    rs.close();
                    st.close();

                } else if (ch == 3 || ch == 4 || ch == 5) {

                    System.out.print("Enter Account Number: ");
                    String number = sc.nextLine();

                    if (ch == 3) {
                        PreparedStatement ps = con.prepareStatement(
                            "SELECT * FROM accounts WHERE account_number=?"
                        );
                        ps.setString(1, number);

                        ResultSet rs = ps.executeQuery();

                        if (rs.next()) {
                            System.out.println("Name: " + rs.getString("account_holder"));
                            System.out.println("Balance: " + rs.getBigDecimal("balance"));
                        } else {
                            System.out.println("Account not found!");
                        }

                        rs.close();
                        ps.close();

                    } else {

                        System.out.print("Enter amount: ");
                        java.math.BigDecimal amount =
                            new java.math.BigDecimal(sc.nextLine());

                        if (amount.compareTo(java.math.BigDecimal.ZERO) <= 0) {
                            System.out.println("Enter a positive amount!");
                            continue;
                        }

                        String sql;

                        if (ch == 4) {
                            sql = "UPDATE accounts SET balance=balance+? WHERE account_number=?";
                        } else {
                            sql = "UPDATE accounts SET balance=balance-? WHERE account_number=? AND balance>=?";
                        }

                        PreparedStatement ps = con.prepareStatement(sql);
                        ps.setBigDecimal(1, amount);
                        ps.setString(2, number);

                        if (ch == 5) {
                            ps.setBigDecimal(3, amount);
                        }

                        int rows = ps.executeUpdate();

                        if (rows > 0)
                            System.out.println(ch == 4 ? "Deposit successful!" : "Withdrawal successful!");
                        else
                            System.out.println("Account not found or insufficient balance!");

                        ps.close();
                    }

                } else if (ch == 6) {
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
