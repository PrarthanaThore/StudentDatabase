package studentdatabase;

import java.sql.*;
import java.util.Scanner;

public class StudentRecordSystem {

    private static final String URL = "jdbc:mysql://localhost:3306/student_db";
    private static final String USER = "root";
    private static final String PASSWORD = "root";

    private static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            while (true) {
                System.out.println("\n===== Student Database =====");
                System.out.println("1.Add  2.View  3.Update  4.Delete  5.Search  6.Exit");
                System.out.print("Enter choice: ");
                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        addStudent(sc);
                        break;
                    case 2:
                        viewStudents();
                        break;
                    case 3:
                        updateStudent(sc);
                        break;
                    case 4:
                        deleteStudent(sc);
                        break;
                    case 5:
                        searchStudent(sc);
                        break;
                    case 6:
                        System.out.println("Goodbye!");
                        return;
                    default:
                        System.out.println("Invalid choice!");
                        break;
                }
            }
        }
    }

    private static void addStudent(Scanner sc) {
        try (Connection con = getConnection()) {
            System.out.print("ID: "); int id = sc.nextInt();
            sc.nextLine();
            System.out.print("Name: ");
            String name = sc.nextLine();
            System.out.print("Age: ");
            int age = sc.nextInt(); sc.nextLine();
            System.out.print("Course: ");
            String course = sc.nextLine();
            System.out.print("Email: ");
            String email = sc.nextLine();
            System.out.print("Contact: ");
            String contact = sc.nextLine();

            String sql = "INSERT INTO student (id,name,age,course,email,contact_No) VALUES (?,?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1,id); ps.setString(2,name); ps.setInt(3,age);
            ps.setString(4,course); ps.setString(5,email); ps.setString(6,contact);

            System.out.println(ps.executeUpdate() + " student added!");
        } catch (Exception e) { e.printStackTrace(); }
    }

    private static void viewStudents() {
        try (Connection con = getConnection()) {
            ResultSet rs = con.createStatement().executeQuery("SELECT * FROM student");
            while (rs.next()) printStudent(rs);
        } catch (Exception e) { e.printStackTrace(); }
    }

    private static void updateStudent(Scanner sc) {
        try (Connection con = getConnection()) {
            System.out.print("ID to update: "); int id = sc.nextInt(); sc.nextLine();
            System.out.print("New Course: "); String course = sc.nextLine();
            System.out.print("New Contact: "); String contact = sc.nextLine();

            String sql = "UPDATE student SET course=?, contact_No=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1,course); ps.setString(2,contact); ps.setInt(3,id);

            System.out.println(ps.executeUpdate() > 0 ? "Updated!" : "ID not found.");
        } catch (Exception e) { e.printStackTrace(); }
    }

    private static void deleteStudent(Scanner sc) {
        try (Connection con = getConnection()) {
            System.out.print("ID to delete: "); int id = sc.nextInt(); sc.nextLine();
            PreparedStatement ps = con.prepareStatement("DELETE FROM student WHERE id=?");
            ps.setInt(1,id);
            System.out.println(ps.executeUpdate() > 0 ? "Deleted!" : "ID not found.");
        } catch (Exception e) { e.printStackTrace(); }
    }

    private static void searchStudent(Scanner sc) {
        try (Connection con = getConnection()) {
            System.out.print("ID to search: "); int id = sc.nextInt(); sc.nextLine();
            PreparedStatement ps = con.prepareStatement("SELECT * FROM student WHERE id=?");
            ps.setInt(1,id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) printStudent(rs);
            else System.out.println("ID not found.");
        } catch (Exception e) { e.printStackTrace(); }
    }

    private static void printStudent(ResultSet rs) throws SQLException {
        System.out.println("ID: " + rs.getInt("id") +
                ", Name: " + rs.getString("name") +
                ", Age: " + rs.getInt("age") +
                ", Course: " + rs.getString("course") +
                ", Email: " + rs.getString("email") +
                ", Contact: " + rs.getString("contact_No"));
    }
}
