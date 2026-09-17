/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.testfora16112;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author Contributor
 */
public class TestforA16112 {
    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();
        Scanner menuSelect = new Scanner(System.in);
        Student student = new Student("", "", 0, "", "");

        while (true) {
            student.displayMenu();
            String choice = menuSelect.nextLine();

            switch (choice) {
                case "1":
                    student.saveStudent(menuSelect, students);
                    break;
                case "2":
                    student.searchStudent(menuSelect, students);
                    break;
                case "3":
                    student.deleteStudent(menuSelect, students);
                    break;
                case "4":
                    student.studentReport(students);
                    break;
                case "5":
                    student.exitStudentApplication();
                    break;
                default:
                    System.exit(0);
                    
            }//switch case
            
        }//while loop
        
    }//end of main
 
}//end of class
