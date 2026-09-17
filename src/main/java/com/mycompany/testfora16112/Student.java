/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.testfora16112;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * Represents a Student and provides methods for managing student information.
 * This class includes methods for capturing, searching, deleting, and reporting
 * student data. Also includes a constructor and getter/setter methods for
 * accessing and modifying student attributes.
 *
 * @author Contributor
 */
public class Student {

    // Attributes of a Student
    private String id;
    private String name;
    private int age;
    private String email;
    private String course;

    // Display the main menu
    public void displayMenu() {
        System.out.println("\nSTUDENT MANAGEMENT APPLICATION");
        System.out.println("**********************************************************");
        System.out.println("Enter (1) to launch menu or any other key to exit");
        System.out.println("Please select one of the following menu items:");
        System.out.println("(1) Capture a new student.");
        System.out.println("(2) Search for a student.");
        System.out.println("(3) Delete a student.");
        System.out.println("(4) Print student report.");
        System.out.println("(5) Exit Application.");
    }

    // Method to capture and save a new student
    public void saveStudent(Scanner scn, ArrayList<Student> students) {
        // Input student information
        System.out.println("\nCAPTURE A NEW STUDENT");
        System.out.print("Enter the student id: ");
        String id = scn.nextLine();
        System.out.print("Enter the student name: ");
        String name = scn.nextLine();
        int age = getValidAge(scn); // Call the getValidAge method to handle age input validation
        System.out.print("Enter the student email: ");
        String email;
        while (true) {
            email = scn.nextLine();
            if (email.contains("@")) {
                break;
            } else {
                System.out.println("Invalid email. Please enter a valid email address.");
                System.out.print("Enter the student email: ");
            }
        }
        System.out.print("Enter the student course: ");
        String course = scn.nextLine();

        // Create a new Student object and add it to the list
        Student student = new Student(id, name, age, email, course);
        students.add(student);

        System.out.println("Student details have been successfully saved.");
    }

    // Method to search for a student by ID
    public void searchStudent(Scanner scnStu, ArrayList<Student> students) {
        System.out.println("\nSEARCH FOR A STUDENT");
        System.out.print("Enter the student id: ");
        String idToSearch = scnStu.nextLine();

        // Iterate through the list of students and print details if ID matches
        for (Student student : students) {
            if (student.getId().equals(idToSearch)) {
                System.out.println("Student found:");
                System.out.println("ID: " + student.getId());
                System.out.println("Name: " + student.getName());
                System.out.println("Age: " + student.getAge());
                System.out.println("Email: " + student.getEmail());
                System.out.println("Course: " + student.getCourse());
                return;
            }
        }
        System.out.println("Student not found.");
    }

    // Method to delete a student by ID
    public void deleteStudent(Scanner scnDel, ArrayList<Student> students) {
        System.out.println("\nDELETE A STUDENT");
        System.out.print("Enter the student id to delete: ");
        String idToDelete = scnDel.nextLine();

        // Iterate through the list of students and delete if ID matches
        for (Student student : students) {
            if (student.getId().equals(idToDelete)) {
                System.out.println("Student found:");
                System.out.println("ID: " + student.getId());
                System.out.println("Name: " + student.getName());
                System.out.print("Do you want to delete this student? (yes/no): ");
                String confirmation = scnDel.nextLine();
                if (confirmation.equalsIgnoreCase("yes")) {
                    students.remove(student);
                    System.out.println("Student deleted.");
                } else {
                    System.out.println("Student not deleted.");
                }
                return;
            }
        }
        System.out.println("Student not found.");
    }

    // Method to print a report of all students
    public void studentReport(ArrayList<Student> students) {
        System.out.println("\nSTUDENT REPORT");
        for (Student stu : students) {
            System.out.println("ID: " + stu.getId());
            System.out.println("Name: " + stu.getName());
            System.out.println("Age: " + stu.getAge());
            System.out.println("Email: " + stu.getEmail());
            System.out.println("Course: " + stu.getCourse());
            System.out.println("------------------------------");
        }
    }

    // Method to exit the application
    public void exitStudentApplication() {
        System.out.println("\nExiting Student Application. Goodbye!");
        System.exit(0);
    }

    public int getValidAge(Scanner scn) {
        int age;
        while (true) {
            try {
                System.out.print("Enter the student age: ");
                age = Integer.parseInt(scn.nextLine());
                if (age >= 16) {
                    break;
                } else {
                    System.out.println("Invalid age. Age must be 16 or greater.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid age (numbers only).");
            }
        }
        return age;
    }

    // Constructor for creating a new Student object
    public Student(String id, String name, int age, String email, String course) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.email = email;
        this.course = course;
    }

    // Getter method for retrieving the student ID
    public String getId() {
        return id;
    }

    // Setter method for modifying the student ID
    public void setId(String id) {
        this.id = id;
    }

    // Getter method for retrieving the student name
    public String getName() {
        return name;
    }

    // Setter method for modifying the student name
    public void setName(String name) {
        this.name = name;
    }

    // Getter method for retrieving the student age
    public int getAge() {
        return age;
    }

    // Setter method for modifying the student age
    public void setAge(int age) {
        this.age = age;
    }

    // Getter method for retrieving the student email
    public String getEmail() {
        return email;
    }

    // Setter method for modifying the student email
    public void setEmail(String email) {
        this.email = email;
    }

    // Getter method for retrieving the student course
    public String getCourse() {
        return course;
    }

    // Setter method for modifying the student course
    public void setCourse(String course) {
        this.course = course;
    }
}
