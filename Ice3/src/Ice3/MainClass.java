/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ice3;
import javax.swing.JOptionPane;
/**
 *
 * @author Alex
 */
public class MainClass {
    public static void main(String[] args) {
        // Getting input from user using JOptionPane
        String id = JOptionPane.showInputDialog("Enter Student ID:");
        String firstName = JOptionPane.showInputDialog("Enter First Name:");
        String lastName = JOptionPane.showInputDialog("Enter Last Name:");
        int age = Integer.parseInt(JOptionPane.showInputDialog("Enter Age:"));
        double gpa = Double.parseDouble(JOptionPane.showInputDialog("Enter GPA:"));

        // Creating a student object
        Student student = new Student(id, firstName, lastName, age, gpa);

        // Print initial student details
        student.printStudentDetails();

        // Updating last name and age
        String newLastName = JOptionPane.showInputDialog("Enter new Last Name:");
        int newAge = Integer.parseInt(JOptionPane.showInputDialog("Enter new Age:"));

        student.setLastName(newLastName);
        student.setAge(newAge);

        // Print updated details
        System.out.println("\nUpdated Student Details:");
        student.printStudentDetails();
    }
}
