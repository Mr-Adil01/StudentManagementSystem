
package studentmanagement;

import java.util.Scanner;

public class StudentManagementApp {

    // Reusable method for integer input
    private static Integer readInt(Scanner sc, String prompt, String errorMessage) {

        System.out.print(prompt);

        String input = sc.nextLine().trim();

        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            System.out.println(errorMessage);
            return null;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentDAO dao = new StudentDAO();

        while (true) {

            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Search Student By ID");
            System.out.println("6. Search Student By Name");
            System.out.println("7. Exit");

            Integer choice = readInt(
                sc,
                "Enter Your Choice: ",
                "Invalid Input! Please Enter Numbers Only."
            );

            if (choice == null) {
                continue;
            }

            switch (choice) {

                // ADD STUDENT
                case 1:

                    Integer id = readInt(
                        sc,
                        "Enter Student ID: ",
                        "Invalid ID! Please Enter Numbers Only."
                    );

                    if (id == null) {
                        break;
                    }

                    if (id <= 0) {
                        System.out.println("Invalid Student ID!");
                        break;
                    }

                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    if (name.trim().isEmpty()) {
                        System.out.println("Student Name Cannot Be Empty!");
                        break;
                    }

                    System.out.print("Enter Course: ");
                    String course = sc.nextLine();

                    if (course.trim().isEmpty()) {
                        System.out.println("Course Cannot Be Empty!");
                        break;
                    }

                    dao.addStudent(id, name, course);
                    break;

                // VIEW STUDENTS
                case 2:

                    dao.viewStudents();
                    break;

                // UPDATE STUDENT
                case 3:

                    Integer updateId = readInt(
                        sc,
                        "Enter Student ID: ",
                        "Invalid ID! Please Enter Numbers Only."
                    );

                    if (updateId == null) {
                        break;
                    }

                    if (updateId <= 0) {
                        System.out.println("Invalid Student ID!");
                        break;
                    }

                    System.out.print("Enter New Name: ");
                    String newName = sc.nextLine();

                    if (newName.trim().isEmpty()) {
                        System.out.println("Student Name Cannot Be Empty!");
                        break;
                    }

                    System.out.print("Enter New Course: ");
                    String newCourse = sc.nextLine();

                    if (newCourse.trim().isEmpty()) {
                        System.out.println("Course Cannot Be Empty!");
                        break;
                    }

                    dao.updateStudent(updateId, newName, newCourse);
                    break;

                // DELETE STUDENT
                case 4:

                    Integer deleteId = readInt(
                        sc,
                        "Enter Student ID: ",
                        "Invalid ID! Please Enter Numbers Only."
                    );

                    if (deleteId == null) {
                        break;
                    }

                    if (deleteId <= 0) {
                        System.out.println("Invalid Student ID!");
                        break;
                    }

                    System.out.println("\nAre you sure you want to delete?");
                    System.out.println("1. Yes");
                    System.out.println("2. No");

                    Integer confirm = readInt(
                        sc,
                        "Enter Choice: ",
                        "Invalid Confirmation Choice!"
                    );

                    if (confirm == null) {
                        break;
                    }

                    if (confirm == 1) {
                        dao.deleteStudent(deleteId);
                    } else if (confirm == 2) {
                        System.out.println("Student Deletion Cancelled!");
                    } else {
                        System.out.println("Invalid Confirmation Choice!");
                    }

                    break;

                // SEARCH BY ID
                case 5:

                    Integer searchId = readInt(
                        sc,
                        "Enter Student ID: ",
                        "Invalid ID! Please Enter Numbers Only."
                    );

                    if (searchId == null) {
                        break;
                    }

                    if (searchId <= 0) {
                        System.out.println("Invalid Student ID!");
                        break;
                    }

                    dao.searchStudentById(searchId);
                    break;

                // SEARCH BY NAME
                case 6:

                    System.out.print("Enter Student Name: ");
                    String searchName = sc.nextLine();

                    if (searchName.trim().isEmpty()) {
                        System.out.println("Student Name Cannot Be Empty!");
                        break;
                    }

                    dao.searchStudentByName(searchName);
                    break;

                // EXIT
                case 7:

                    System.out.println("Thank You! Application Closed.");
                    sc.close();
                    return;

                default:

                    System.out.println("Invalid Choice! Try Again.");
            }
        }
    }
}
