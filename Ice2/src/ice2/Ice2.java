/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
// Package declaration
package ice2;

// Import the JOptionPane class for GUI input and output
import javax.swing.JOptionPane;

/**
 * Main class for the Ice2 application.
 * This program calculates the weekly salary of an employee and considers deductions for dependents.
 *
 * @author Alex
 */
public class Ice2 {

    /**
     * The main method, which serves as the entry point for the application.
     *
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Display a welcome message to the user
        JOptionPane.showMessageDialog(null, "Hello, welcome to my application! ", 
                "Welcome", JOptionPane.INFORMATION_MESSAGE);

        // Prompt the user to enter the employee's hourly wage
        String employeeWage = JOptionPane.showInputDialog(null, "Enter employee's hourly wage ");

        // Convert the input string to a double to allow for calculations
        double weeklySalary = Double.parseDouble(employeeWage);

        // Calculate the weekly salary based on a 45-hour workweek
        double calculation = (weeklySalary * 45);

        // Prompt the user to enter the number of dependents
        String dependentsInput = JOptionPane.showInputDialog(null, "How many dependents? ");

        // Convert the input string to an integer for further calculations
        int dependents = Integer.parseInt(dependentsInput);

        // Display the calculated weekly salary and the number of dependents
        JOptionPane.showMessageDialog(null, "Weekly Salary: $ " + calculation + 
                "\nDeductions will be made for " + dependents + " dependents ");
    }
}

//---------------------YEAAAAAAHHHH-iM-FINAAAALLLY-DONE-----------------------//