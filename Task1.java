import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class Task1{
    public static void main(String[] args) {
        String url ="jdbc:mysql://localhost:3306/student_db";
        String username ="root";
        String password = "jyosna";
        try{
            Connection con = DriverManager.getConnection(url,username,password);
            Scanner sc =new Scanner(System.in);
            String sql ="insert into students(student_name,email,department,marks) values(?,?,?,?,?)";
            PreparedStatement ps=con.prepareStatement(sql);
            for(int i=1;i<=5;i++){
                System.out.println("Enter student"+i+"details:");
                System.out.println("Name:");
                ps.setString(1, sc.nextLine());
                System.out.println("Email:");
                ps.setString(2,sc.nextLine());
                System.out.println("Department:");
                ps.setString(3,sc.nextLine());
                System.out.println("Marks:");
                ps.setDouble(4,sc.nextDouble());
                int rows = ps.executeUpdate();
                if(rows>0){
                    System.out.println("Student inserted successfully!!");
                }
                else{
                    System.out.println("Insertion failed:");
                }
            }
                ps.close();
                con.close();
                sc.close();
             
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
}