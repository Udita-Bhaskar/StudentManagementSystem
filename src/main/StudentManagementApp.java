package main;

import com.project.dao.StudentDAO;

import java.sql.*;
import java.util.Scanner;

public class StudentManagementApp implements StudentDAO {

    private static final String URL =
            "jdbc:postgresql://localhost:5432/Studentdb";
    private static final String USER = "postgres";
    private static final String PASSWORD = "2020";

    // Database Connection
    public static Connection getConnection() throws Exception {
        Class.forName("org.postgresql.Driver");
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // Add Student
    @Override
    public void addStudent(int id, String name,
                           String email, int age,
                           String mobile) throws Exception {

        validate(name, email, age, mobile);

        String sql = "INSERT INTO student VALUES (?, ?, ?, ?, ?)";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, email);
            ps.setInt(4, age);
            ps.setString(5, mobile);

            ps.executeUpdate();
            System.out.println("Student Added Successfully!");
        }
    }

    // View Students
    @Override
    public void viewStudents() throws Exception {

        String sql = "SELECT * FROM student";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                        rs.getString("name") + " | " +
                        rs.getString("email") + " | " +
                        rs.getInt("age") + " | " +
                        rs.getString("mobile"));
            }
        }
    }

    // ✅ Update Email by Mobile
    @Override
    public void updateEmailByMobile(String mobile,
                                    String newEmail) throws Exception {

        if (!mobile.matches("\\d{10}"))
            throw new Exception("Mobile must be 10 digits!");

        if (!newEmail.contains("@"))
            throw new Exception("Invalid Email!");

        String sql = "UPDATE student SET email=? WHERE mobile=?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, newEmail);
            ps.setString(2, mobile);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Email Updated Successfully!");
            else
                System.out.println("Student Not Found with this Mobile!");
        }
    }

    // Delete Student
    @Override
    public void deleteStudent(int id) throws Exception {

        String sql = "DELETE FROM student WHERE id=?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Student Deleted Successfully!");
            else
                System.out.println("Student Not Found!");
        }
    }

    // Validation
    public void validate(String name, String email,
                         int age, String mobile) throws Exception {

        if (name.isEmpty() || name.matches(".*\\d.*"))
            throw new Exception("Invalid Name!");

        if (!email.contains("@"))
            throw new Exception("Invalid Email!");

        if (age <= 0)
            throw new Exception("Age must be positive!");

        if (!mobile.matches("\\d{10}"))
            throw new Exception("Mobile must be 10 digits!");
    }

    // Main Method
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentDAO dao = new StudentManagementApp();

        while (true) {

            System.out.println("\n1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Email by Mobile");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");

            int choice = sc.nextInt();

            try {
                switch (choice) {

                    case 1:
                        System.out.print("ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Name: ");
                        String name = sc.nextLine();

                        System.out.print("Email: ");
                        String email = sc.nextLine();

                        System.out.print("Age: ");
                        int age = sc.nextInt();

                        System.out.print("Mobile: ");
                        String mobile = sc.next();

                        dao.addStudent(id, name, email, age, mobile);
                        break;

                    case 2:
                        dao.viewStudents();
                        break;

                    case 3:
                        System.out.print("Enter Mobile: ");
                        String mobileUpdate = sc.next();

                        System.out.print("Enter New Email: ");
                        String newEmail = sc.next();

                        dao.updateEmailByMobile(mobileUpdate, newEmail);
                        break;

                    case 4:
                        System.out.print("Enter ID: ");
                        int did = sc.nextInt();
                        dao.deleteStudent(did);
                        break;

                    case 5:
                        System.exit(0);

                    default:
                        System.out.println("Invalid Choice!");
                }

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

	
}