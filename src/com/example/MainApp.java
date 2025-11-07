package com.example;

import com.example.config.AppConfig;
import com.example.model.Student;
import com.example.model.Course;
import com.example.service.FeeService;
import com.example.service.StudentService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.List;
import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class);
        StudentService studentService = ctx.getBean(StudentService.class);
        FeeService feeService = ctx.getBean(FeeService.class);

        Scanner sc = new Scanner(System.in);
        boolean running = true;

        System.out.println("=== Online Student Management System (Spring + Hibernate) ===");

        while (running) {
            System.out.println("\nChoose an option:");
            System.out.println("1) Add Course");
            System.out.println("2) Add Student");
            System.out.println("3) Assign Course to Student");
            System.out.println("4) List Students");
            System.out.println("5) Update Student Name");
            System.out.println("6) Delete Student");
            System.out.println("7) Pay Fees (Transactional)");
            System.out.println("8) Refund Fees (Transactional)");
            System.out.println("9) Exit");
            System.out.print("Enter choice: ");

            int choice = -1;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception ignored) {}

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Course name: ");
                        String cname = sc.nextLine();
                        System.out.print("Duration (hours): ");
                        int dur = Integer.parseInt(sc.nextLine());
                        Course c = studentService.addCourse(cname, dur);
                        System.out.println("Added: " + c);
                        break;
                    case 2:
                        System.out.print("Student name: ");
                        String name = sc.nextLine();
                        System.out.print("Initial balance: ");
                        double bal = Double.parseDouble(sc.nextLine());
                        Student s = studentService.addStudent(name, bal);
                        System.out.println("Added: " + s);
                        break;
                    case 3:
                        System.out.print("Student ID: ");
                        int sid = Integer.parseInt(sc.nextLine());
                        System.out.print("Course ID: ");
                        int cid = Integer.parseInt(sc.nextLine());
                        studentService.assignCourse(sid, cid);
                        System.out.println("Assigned course " + cid + " to student " + sid);
                        break;
                    case 4:
                        List<Student> list = studentService.listStudents();
                        if (list.isEmpty()) System.out.println("No students found.");
                        else list.forEach(System.out::println);
                        break;
                    case 5:
                        System.out.print("Student ID: ");
                        int usid = Integer.parseInt(sc.nextLine());
                        System.out.print("New name: ");
                        String newName = sc.nextLine();
                        studentService.updateStudentName(usid, newName);
                        System.out.println("Updated student " + usid);
                        break;
                    case 6:
                        System.out.print("Student ID: ");
                        int dsid = Integer.parseInt(sc.nextLine());
                        studentService.deleteStudent(dsid);
                        System.out.println("Deleted student " + dsid);
                        break;
                    case 7:
                        System.out.print("Student ID: ");
                        int psid = Integer.parseInt(sc.nextLine());
                        System.out.print("Amount: ");
                        double payAmt = Double.parseDouble(sc.nextLine());
                        feeService.payFees(psid, payAmt);
                        System.out.println("Payment successful.");
                        break;
                    case 8:
                        System.out.print("Student ID: ");
                        int rsid = Integer.parseInt(sc.nextLine());
                        System.out.print("Amount: ");
                        double refAmt = Double.parseDouble(sc.nextLine());
                        feeService.refundFees(rsid, refAmt);
                        System.out.println("Refund successful.");
                        break;
                    case 9:
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid choice. Try again.");
                }
            } catch (Exception ex) {
                System.out.println("Error: " + ex.getMessage());
            }
        }

        sc.close();
        ctx.close();
        System.out.println("Goodbye!");
    }
}
