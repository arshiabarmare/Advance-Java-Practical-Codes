import java.sql.*;
import java.util.Scanner;

public class Q1
{
    public static void main(String[] args)
    {
        try
        {
            // Load Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connect to Database
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/student_db",
                    "root",
                    "root"
            );

            Scanner sc = new Scanner(System.in);

            int choice;

            do
            {
                System.out.println("\n----- STUDENT MANAGEMENT SYSTEM -----");
                System.out.println("1. Insert Student");
                System.out.println("2. Display Students");
                System.out.println("3. Update Student");
                System.out.println("4. Delete Student");
                System.out.println("5. Exit");

                System.out.print("Enter your choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                Statement stmt = con.createStatement();

                switch(choice)
                {
                    // INSERT
                    case 1:

                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Age: ");
                        int age = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Course: ");
                        String course = sc.nextLine();

                        System.out.print("Enter Marks: ");
                        int marks = sc.nextInt();

                        String insertQuery = "INSERT INTO students(name, age, course, marks) VALUES ('"
                                + name + "', "
                                + age + ", '"
                                + course + "', "
                                + marks + ")";

                        stmt.executeUpdate(insertQuery);

                        System.out.println("Student Inserted Successfully!");
                        break;

                    // DISPLAY
                    case 2:

                        ResultSet rs = stmt.executeQuery("SELECT * FROM students");

                        System.out.println("\n----- STUDENT DETAILS -----");

                        while(rs.next())
                        {
                            System.out.println("ID: " + rs.getInt("id"));
                            System.out.println("Name: " + rs.getString("name"));
                            System.out.println("Age: " + rs.getInt("age"));
                            System.out.println("Course: " + rs.getString("course"));
                            System.out.println("Marks: " + rs.getInt("marks"));
                            System.out.println("-------------------------");
                        }

                        rs.close();
                        break;

                    // UPDATE
                    case 3:

                        System.out.print("Enter Student ID: ");
                        int updateId = sc.nextInt();

                        System.out.print("Enter New Marks: ");
                        int newMarks = sc.nextInt();

                        String updateQuery = "UPDATE students SET marks = "
                                + newMarks + " WHERE id = " + updateId;

                        int updated = stmt.executeUpdate(updateQuery);

                        if(updated > 0)
                            System.out.println("Student Updated Successfully!");
                        else
                            System.out.println("Student ID Not Found!");

                        break;

                    // DELETE
                    case 4:

                        System.out.print("Enter Student ID to Delete: ");
                        int deleteId = sc.nextInt();

                        String deleteQuery = "DELETE FROM students WHERE id = " + deleteId;

                        int deleted = stmt.executeUpdate(deleteQuery);

                        if(deleted > 0)
                            System.out.println("Student Deleted Successfully!");
                        else
                            System.out.println("Student ID Not Found!");

                        break;

                    // EXIT
                    case 5:

                        System.out.println("Exiting Program...");
                        break;

                    default:

                        System.out.println("Invalid Choice!");
                }

                stmt.close();

            } while(choice != 5);

            con.close();
            sc.close();
        }
        catch(Exception e)
        {
            System.out.println("Error: " + e);
        }
    }
}