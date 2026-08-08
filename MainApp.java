package com.miniproject.main;

import com.miniproject.dao.StudentDAO;
import com.miniproject.entity.Student;
import com.miniproject.util.HibernateUtil;

import java.util.List;
import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        StudentDAO studentDAO = new StudentDAO();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== STUDENT MANAGEMENT (Hibernate + JPA) =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. View Student by ID");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter course: ");
                    String course = sc.nextLine();
                    System.out.print("Enter email: ");
                    String email = sc.nextLine();
                    studentDAO.addStudent(new Student(name, course, email));
                }
                case 2 -> {
                    List<Student> students = studentDAO.getAllStudents();
                    System.out.println("---- All Students ----");
                    students.forEach(System.out::println);
                }
                case 3 -> {
                    System.out.print("Enter ID: ");
                    int id = Integer.parseInt(sc.nextLine());
                    Student student = studentDAO.getStudentById(id);
                    System.out.println(student != null ? student : "Not found.");
                }
                case 4 -> {
                    System.out.print("Enter ID to update: ");
                    int id = Integer.parseInt(sc.nextLine());
                    Student student = studentDAO.getStudentById(id);
                    if (student != null) {
                        System.out.print("Enter new name: ");
                        student.setName(sc.nextLine());
                        System.out.print("Enter new course: ");
                        student.setCourse(sc.nextLine());
                        System.out.print("Enter new email: ");
                        student.setEmail(sc.nextLine());
                        studentDAO.updateStudent(student);
                    } else {
                        System.out.println("Student not found.");
                    }
                }
                case 5 -> {
                    System.out.print("Enter ID to delete: ");
                    int id = Integer.parseInt(sc.nextLine());
                    studentDAO.deleteStudent(id);
                }
                case 6 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid choice.");
            }
        } while (choice != 6);

        HibernateUtil.shutdown();
        sc.close();
    }
}
