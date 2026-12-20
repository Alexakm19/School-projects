/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package chatapp;
import javax.swing.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 *
 * @author Edvania Rodrigues
 */
public class Chatapp {

        static String savedUsername;
        static String savedPassword;
        static String firstName;
        static String lastName;
        
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
     
        savedUsername = JOptionPane.showInputDialog(null, "Enter username");
        while (!checkUsername(savedUsername)) {
            savedUsername = JOptionPane.showInputDialog(null,
                    "Username is not correctly formatted. Please ensure that your username contains an underscore and is no more than five characters in length.");
        }
        JOptionPane.showMessageDialog(null, "Username successfully captured.");

        savedPassword = JOptionPane.showInputDialog(null, "Please enter password");
        while (!checkPasswordComplexity(savedPassword)) {
            savedPassword = JOptionPane.showInputDialog(null,
                    "Password is not correctly formatted. Please ensure that it contains at least eight characters, a capital letter, a number, and a special character.");
        }
        JOptionPane.showMessageDialog(null, "Password successfully captured.");

        String cellNumber = JOptionPane.showInputDialog(null, "Please enter Cell Phone Number");
        while (!checkCellPhoneNumber(cellNumber)) {
            cellNumber = JOptionPane.showInputDialog(null,
                    "Cell phone number incorrectly formatted or missing international code. Example: +27831234567");
        }
        JOptionPane.showMessageDialog(null, "Cell number successfully added.");

        firstName = JOptionPane.showInputDialog(null, "Please enter your First Name");
        lastName = JOptionPane.showInputDialog(null, "Please enter your Surname");

        JOptionPane.showMessageDialog(null,
                "Hello, welcome " + firstName + " " + lastName + " (" + savedUsername + "), " + cellNumber);

        int maxAttempts = 3;
        int attempts = 0;
        boolean loggedIn = false;

        while (attempts < maxAttempts && !loggedIn) {
            String loginUsername = JOptionPane.showInputDialog(null, "To login, please enter username");
            String loginPassword = JOptionPane.showInputDialog(null, "To login, please enter password");

            if (loginUser(loginUsername, loginPassword)) {
                JOptionPane.showMessageDialog(null,
                        "Welcome " + firstName + " " + lastName + ", it is great to see you.");
                JOptionPane.showMessageDialog(null, "Welcome to QuickChat.");
                loggedIn = true;

            } else {
                attempts++;
                if (attempts < maxAttempts) {
                    JOptionPane.showMessageDialog(null,
                            "Username or password incorrect. Attempt " + attempts + " of " + maxAttempts + ". Please try again.");
                } else {
                    JOptionPane.showMessageDialog(null,
                            "Maximum login attempts exceeded. Please try again later.");
                }
            }
        }
    }
    
    public static boolean checkUsername(String username) {
        return username != null && username.contains("_") && username.length() <= 5;
    }

    public static boolean checkPasswordComplexity(String password) {
        if (password == null || password.length() < 8) return false;

        boolean hasCapital = false, hasNumber = false, hasSpecial = false;

        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) hasCapital = true;
            else if (Character.isDigit(c)) hasNumber = true;
            else if (!Character.isLetterOrDigit(c)) hasSpecial = true;
        }

        return hasCapital && hasNumber && hasSpecial;
    }

    public static boolean checkCellPhoneNumber(String cell) {
        if (cell == null) return false;
        String regex = "^\\+[0-9]{10,11}$";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(cell);
        return matcher.matches();
    }

    public static boolean loginUser(String username, String password) {
        return username != null && password != null && username.equals(savedUsername) && password.equals(savedPassword);
    }

    public static void setStoredUsername(String username) {
        savedUsername = username;
    }

    public static void setStoredPassword(String password) {
        savedPassword = password;
    }
    
}
