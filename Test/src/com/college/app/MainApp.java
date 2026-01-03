package com.college.app;

import java.util.Scanner;
import com.college.model.Student;
import com.college.service.StudentService;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Student Name:");
        String name = sc.nextLine();

        System.out.println("Enter Age:");
        int age = sc.nextInt();

        System.out.println("Enter Contact Number:");
        long contact = sc.nextLong();
        sc.nextLine();

        System.out.println("Enter Student Id:");
        String studentId = sc.nextLine();

        System.out.println("Enter Department:");
        String department = sc.nextLine();

        System.out.println("Enter Course Name:");
        String courseName = sc.nextLine();

        System.out.println("Enter Course Fee:");
        double fee = sc.nextDouble();

        Student student = new Student(studentId, department, courseName);
        student.setName(name);
        student.setAge(age);
        student.setContactNumber(contact);
        StudentService service = new StudentService();
        double discount = service.calculateDiscountedFee(fee, department);
        double finalFee = fee - discount;

        System.out.println("\n--- Student Details ---");
        student.displayStudentDetails();
        System.out.println("Original Fee: " + fee);
        System.out.println("Discount Applied: " + discount);
        System.out.println("Final Payable Fee: " + finalFee);

        sc.close();
    }
}
