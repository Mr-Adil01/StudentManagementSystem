
package studentmanagement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StudentDAO {

    // Check Student ID Exists
    public boolean isStudentExists(int id) {

        String sql = "SELECT id FROM students WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Add Student
    public void addStudent(int id, String name, String course) {

        if (id <= 0) {
            System.out.println("Invalid Student ID!");
            return;
        }

        if (isStudentExists(id)) {
            System.out.println("Student ID Already Exists!");
            return;
        }

        if (name == null || name.trim().isEmpty()) {
            System.out.println("Student Name Cannot Be Empty!");
            return;
        }

        if (course == null || course.trim().isEmpty()) {
            System.out.println("Course Cannot Be Empty!");
            return;
        }

        String sql = "INSERT INTO students (id, name, course) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.setString(2, name.trim());
            ps.setString(3, course.trim());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student Added Successfully!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // View All Students
    public void viewStudents() {

        String sql = "SELECT * FROM students";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Course: " + rs.getString("course"));
                System.out.println("----------------------");
            }

            if (!found) {
                System.out.println("No Students Found!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Update Student
    public void updateStudent(int id, String name, String course) {

        if (id <= 0) {
            System.out.println("Invalid Student ID!");
            return;
        }

        if (name == null || name.trim().isEmpty()) {
            System.out.println("Student Name Cannot Be Empty!");
            return;
        }

        if (course == null || course.trim().isEmpty()) {
            System.out.println("Course Cannot Be Empty!");
            return;
        }

        String sql = "UPDATE students SET name = ?, course = ? WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name.trim());
            ps.setString(2, course.trim());
            ps.setInt(3, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student Updated Successfully!");
            } else {
                System.out.println("Student Not Found!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Delete Student
    public void deleteStudent(int id) {

        if (id <= 0) {
            System.out.println("Invalid Student ID!");
            return;
        }

        String sql = "DELETE FROM students WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student Deleted Successfully!");
            } else {
                System.out.println("Student Not Found!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Search Student By ID
    public void searchStudentById(int id) {

        if (id <= 0) {
            System.out.println("Invalid Student ID!");
            return;
        }

        String sql = "SELECT * FROM students WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    System.out.println("Student Found!");
                    System.out.println("ID: " + rs.getInt("id"));
                    System.out.println("Name: " + rs.getString("name"));
                    System.out.println("Course: " + rs.getString("course"));
                    System.out.println("----------------------");

                } else {
                    System.out.println("Student Not Found!");
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Search Student By Name
    public void searchStudentByName(String name) {

        if (name == null || name.trim().isEmpty()) {
            System.out.println("Student Name Cannot Be Empty!");
            return;
        }

        String sql = "SELECT * FROM students WHERE name = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name.trim());

            try (ResultSet rs = ps.executeQuery()) {

                boolean found = false;

                while (rs.next()) {

                    found = true;

                    System.out.println("Student Found!");
                    System.out.println("ID: " + rs.getInt("id"));
                    System.out.println("Name: " + rs.getString("name"));
                    System.out.println("Course: " + rs.getString("course"));
                    System.out.println("----------------------");
                }

                if (!found) {
                    System.out.println("Student Name Not Found!");
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Main Method: Testing
    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();
        dao.addStudent(102, "Atif", "Spring Boot");
        dao.updateStudent(102, "Atif", "Java Bekend");
        dao.deleteStudent(102);
        dao.addStudent(103, "Mohhamad", "Java");
        dao.viewStudents();
        dao.searchStudentById(103);

    }
}




