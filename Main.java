package studentmanagement;

import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.ArrayList;

public class Main {

    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n======= STUDENT MANAGEMENT SYSTEM =======");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student By ID");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.println("7. Search Student By Name");
            System.out.println("Enter your choice:");

            try {
                choice = sc.nextInt();

            } catch (InputMismatchException e) {

                System.out.println("Please enter numbers only!");
                sc.nextLine();
                choice = 0;
            }

            switch (choice) {

            case 1:
                addStudent();
                break;

            case 2:
                viewStudents();
                break;

            case 3:
                searchStudent();
                break;

            case 4:
                updateStudent();
                break;

            case 5:
                deleteStudent();
                break;

            case 6:
                System.out.println("Thank you for using our system!");
                break;

            case 7:
                searchStudentByName();
                break;

            default:
                System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }

    // ADD STUDENT
    static void addStudent() {

        System.out.println("Enter ID:");

        int id;

        try {
            id = sc.nextInt();
            sc.nextLine();

        } catch (InputMismatchException e) {

            System.out.println("Invalid ID! Please enter numbers only.");
            sc.nextLine();
            return;
        }

        if (id <= 0) {
            System.out.println("ID must be greater than zero!");
            return;
        }

        for (Student s : students) {

            if (s.getId() == id) {
                System.out.println("Student ID already exists!");
                return;
            }
        }

        System.out.println("Enter Name:");
        String name = sc.nextLine();

        if (name.trim().isEmpty()) {
            System.out.println("Name cannot be empty!");
            return;
        }

        System.out.println("Enter Course:");
        String course = sc.nextLine();

        if (course.trim().isEmpty()) {
            System.out.println("Course cannot be empty!");
            return;
        }

        Student s = new Student(id, name, course);
        students.add(s);

        System.out.println("Student Added Successfully!");
    }

    // VIEW STUDENTS
    static void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("No Student Found!");
            return;
        }

        System.out.println("Total Students: " + students.size());

        for (Student s : students) {
            s.display();
        }
    }

    // SEARCH STUDENT BY ID
    static void searchStudent() {

        System.out.println("Enter Student ID:");

        int id;

        try {
            id = sc.nextInt();

        } catch (InputMismatchException e) {

            System.out.println("Invalid ID! Please enter numbers only.");
            sc.nextLine();
            return;
        }

        for (Student s : students) {

            if (s.getId() == id) {

                System.out.println("Student Found!");
                s.display();
                return;
            }
        }

        System.out.println("Student Not Found!");
    }

    // UPDATE STUDENT
    static void updateStudent() {

        System.out.println("Enter Student ID:");

        int id;

        try {
            id = sc.nextInt();
            sc.nextLine();

        } catch (InputMismatchException e) {

            System.out.println("Invalid ID! Please enter numbers only.");
            sc.nextLine();
            return;
        }

        for (Student s : students) {

            if (s.getId() == id) {

                System.out.println("Enter New Name:");
                String name = sc.nextLine();

                if (name.trim().isEmpty()) {
                    System.out.println("Name cannot be empty!");
                    return;
                }

                System.out.println("Enter New Course:");
                String course = sc.nextLine();

                if (course.trim().isEmpty()) {
                    System.out.println("Course cannot be empty!");
                    return;
                }

                s.setName(name);
                s.setCourse(course);

                System.out.println("Student Updated Successfully!");
                return;
            }
        }

        System.out.println("Student Not Found!");
    }

    // DELETE STUDENT
    static void deleteStudent() {

        System.out.println("Enter Student ID:");

        int id;

        try {
            id = sc.nextInt();

        } catch (InputMismatchException e) {

            System.out.println("Invalid ID! Please enter numbers only.");
            sc.nextLine();
            return;
        }

        boolean removed = students.removeIf(s -> s.getId() == id);

        if (removed) {
            System.out.println("Student Deleted Successfully!");

        } else {
            System.out.println("Student Not Found!");
        }
    }

    // SEARCH STUDENT BY NAME
    static void searchStudentByName() {

        sc.nextLine();

        System.out.println("Enter Student Name:");
        String name = sc.nextLine();

        boolean found = false;

        for (Student s : students) {

            if (s.getName().equalsIgnoreCase(name)) {

                System.out.println("Student Found!");
                s.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("Student Not Found!");
        }
    }
}

