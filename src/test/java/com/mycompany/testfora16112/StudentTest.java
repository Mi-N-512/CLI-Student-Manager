/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package com.mycompany.testfora16112;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.After;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import org.junit.Test;
import java.util.ArrayList;
import java.util.Scanner;

public class StudentTest {

    private ByteArrayOutputStream outputStream;
    private PrintStream savedOutput;

    @After
    public void restoreOutput() { System.setOut(savedOutput); }

    private Student student;
    private ArrayList<Student> students;
    private Scanner scanner;

    @Before
    public void setUp() {
        savedOutput = System.out;
        outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));
        student = new Student("", "", 18, "sample@example.invalid", "");
        students = new ArrayList<>();
        scanner = new Scanner(System.in);
    }

    @Test
    public void testSaveStudent() {
        // Mock user input
        String input = "123\nJohn Doe\n18\nsample@example.invalid\nMath";
        scanner = new Scanner(input);

        student.saveStudent(scanner, students);

        assertEquals(1, students.size());
        assertEquals("123", students.get(0).getId());
    }

    @Test
    public void testSearchStudent() {
        Student student1 = new Student("123", "John Doe", 18, "sample@example.invalid", "Math");
        students.add(student1);

        // Mock user input
        String input = "123";
        scanner = new Scanner(input);

        student.searchStudent(scanner, students);

        // Capture System.out output for testing
        String output = outputStream.toString().trim();

        assertTrue(output.contains("Student found:"));
        assertTrue(output.contains("ID: 123"));
        assertTrue(output.contains("Name: John Doe"));
        assertTrue(output.contains("Age: 18"));
        assertTrue(output.contains("Email: sample@example.invalid"));
        assertTrue(output.contains("Course: Math"));
    }

    @Test
    public void testDeleteStudent() {
        Student student1 = new Student("123", "John Doe", 18, "sample@example.invalid", "Math");
        students.add(student1);

        // Mock user input
        String input = "123\nyes";
        scanner = new Scanner(input);

        student.deleteStudent(scanner, students);

        assertEquals(0, students.size());
    }

    @Test
    public void testStudentReport() {
        Student student1 = new Student("123", "John Doe", 18, "sample@example.invalid", "Math");
        students.add(student1);

        // Capture System.out output for testing
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outputStream));

        student.studentReport(students);

        // Reset System.out to original
        System.setOut(originalOut);

        String output = outputStream.toString().trim();

        assertTrue(output.contains("ID: 123"));
        assertTrue(output.contains("Name: John Doe"));
        assertTrue(output.contains("Age: 18"));
        assertTrue(output.contains("Email: sample@example.invalid"));
        assertTrue(output.contains("Course: Math"));
    }

    @Test
    public void testGetValidAge() {
        String input = "15\n16";
        scanner = new Scanner(input);
        int age = student.getValidAge(scanner);
        assertEquals(16, age);
    }

    @Test
    public void testGetId() {
        student.setId("123");
        assertEquals("123", student.getId());
    }

    @Test
    public void testSetId() {
        student.setId("123");
        assertEquals("123", student.getId());
    }

    @Test
    public void testGetName() {
        student.setName("John Doe");
        assertEquals("John Doe", student.getName());
    }

    @Test
    public void testSetName() {
        student.setName("John Doe");
        assertEquals("John Doe", student.getName());
    }

    @Test
    public void testGetAge() {
        student.setAge(18);
        assertEquals(18, student.getAge());
    }

    @Test
    public void testSetAge() {
        student.setAge(18);
        assertEquals(18, student.getAge());
    }

    @Test
    public void testGetEmail() {
        student.setEmail("sample@example.invalid");
        assertEquals("sample@example.invalid", student.getEmail());
    }

    @Test
    public void testSetEmail() {
        student.setEmail("sample@example.invalid");
        assertEquals("sample@example.invalid", student.getEmail());
    }

    @Test
    public void testGetCourse() {
        student.setCourse("Math");
        assertEquals("Math", student.getCourse());
    }

    @Test
    public void testSetCourse() {
        student.setCourse("Math");
        assertEquals("Math", student.getCourse());
    }
}

