/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package prog;

import javax.swing.*;
import java.util.*;
import java.util.regex.*;
import java.io.*;
import com.google.gson.*;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.*;

/**
 * 
 * author: Alex ST10434183
 */
public class RegAccount {
    
    /*
    Reference: Code structure sourced from ChatGPT (2025).
    ChatGPT was asked to correct the code's structure, including indentation,
    spacing,formatting and add comments.
    */

    static String savedUsername;
    static String savedPassword;
    static String firstName;
    static String lastName;

    // Arrays for messages and info
    public static ArrayList<String> sentMessages = new ArrayList<>();
    public static ArrayList<String> disregardedMessages = new ArrayList<>();
    public static ArrayList<Message> storedMessages = new ArrayList<>();
    public static ArrayList<String> messageHashes = new ArrayList<>();
    public static ArrayList<String> messageIDs = new ArrayList<>();

    public static void main(String[] args) {
        // Load stored messages from JSON on startup
        storedMessages = loadStoredMessagesFromJson();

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

                runMessagingApp();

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

    // ------------------- Messaging App Menu ----------------------//
    public static void runMessagingApp() {
        boolean running = true;

        while (running) {
            String option = JOptionPane.showInputDialog(
                    "Please choose an option:\n1. Send Messages\n2. Show Report\n3. Quit");

            if (option == null) return; // user cancelled

            switch (option) {
                case "1":
                    sendMessagesMenu();
                    break;

                case "2":
                    showReportMenu();
                    break;

                case "3":
                    running = false;
                    JOptionPane.showMessageDialog(null, "Goodbye!");
                    break;

                default:
                    JOptionPane.showMessageDialog(null, "Invalid option. Please try again.");
            }
        }
    }

    // ----------------------------- Send Messages ---------------------------//
    public static void sendMessagesMenu() {
        int num = 0;
        boolean validInput = false;

        while (!validInput) {
            try {
                String input = JOptionPane.showInputDialog("How many messages do you want to send?");
                if (input == null) return;
                num = Integer.parseInt(input.trim());

                if (num <= 0) {
                    JOptionPane.showMessageDialog(null, "Please enter a positive number.");
                } else {
                    validInput = true;
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Invalid input. Please enter a number.");
            }
        }

        for (int i = 0; i < num; i++) {
            String recipient = JOptionPane.showInputDialog("Enter recipient number (e.g. +27831234567)");
            if (recipient == null) return;

            while (recipient.length() > 15 || !recipient.startsWith("+")) {
                recipient = JOptionPane.showInputDialog("Invalid recipient number. Try again:");
                if (recipient == null) return;
            }

            String msgContent = JOptionPane.showInputDialog("Enter your message (max 250 characters):");
            if (msgContent == null) return;

            if (msgContent.length() > 250) {
                JOptionPane.showMessageDialog(null, "Please enter a message of less than 250 characters.");
                i--; // redo this message
                continue;
            }

            Message msg = new Message(recipient, msgContent);

            String[] options = {"Send Message", "Disregard Message", "Store Message to send later"};
            int choice = JOptionPane.showOptionDialog(null,
                    "Choose an action for the message:",
                    "Send Options",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.INFORMATION_MESSAGE,
                    null,
                    options,
                    options[0]);

            if (choice == 0) {
                // Send
                sentMessages.add(msgContent);
                messageHashes.add(msg.createMessageHash());
                messageIDs.add(msg.getMessageID());
                JOptionPane.showMessageDialog(null, "Message sent.");
            } else if (choice == 1) {
                // Disregard
                disregardedMessages.add(msgContent);
                messageHashes.add(msg.createMessageHash());
                messageIDs.add(msg.getMessageID());
                JOptionPane.showMessageDialog(null, "Message disregarded.");
            } else if (choice == 2) {
                // Store
                msg.storeMessage();
                messageHashes.add(msg.createMessageHash());
                messageIDs.add(msg.getMessageID());
                storedMessages.add(msg); // add to in-memory list as well
                JOptionPane.showMessageDialog(null, "Message stored for later.");
            } else {
                JOptionPane.showMessageDialog(null, "No action taken.");
            }
        }
        JOptionPane.showMessageDialog(null, "Total messages sent: " + sentMessages.size());
    }

    // ------------------------ Show Report Menu -----------------------------//
    public static void showReportMenu() {
        boolean showingReportMenu = true;

        while (showingReportMenu) {
            String option = JOptionPane.showInputDialog(
                    "Report Menu - Choose an option:\n" +
                            "1. Show Sent Messages\n" +
                            "2. Show Longest Message\n" +
                            "3. Search for Message ID\n" +
                            "4. Search for a Message by Recipient\n" +
                            "5. Delete Message by Hash\n" +
                            "6. Display Full Report\n" +
                            "7. Back to Home");

            if (option == null) return;

            switch (option) {
                case "1":
                    JOptionPane.showMessageDialog(null, displaySendersAndRecipients());
                    break;

                case "2":
                    JOptionPane.showMessageDialog(null, "Longest Sent Message:\n" + findLongestSentMessage());
                    break;

                case "3":
                    String id = JOptionPane.showInputDialog("Enter Message ID to search:");
                    if (id != null) {
                        JOptionPane.showMessageDialog(null, searchMessageByID(id));
                    }
                    break;

                case "4":
                    String recipient = JOptionPane.showInputDialog("Enter recipient number to search messages:");
                    if (recipient != null) {
                        ArrayList<String> results = searchMessagesByRecipient(recipient);
                        if (results.isEmpty()) {
                            JOptionPane.showMessageDialog(null, "No messages found for recipient " + recipient);
                        } else {
                            StringBuilder sb = new StringBuilder("Messages for " + recipient + ":\n");
                            for (String msg : results) {
                                sb.append(msg).append("\n\n");
                            }
                            JOptionPane.showMessageDialog(null, sb.toString());
                        }
                    }
                    break;

                case "5":
                    String hash = JOptionPane.showInputDialog("Enter Message Hash to delete:");
                    if (hash != null) {
                        JOptionPane.showMessageDialog(null, deleteMessageByHash(hash));
                    }
                    break;

                case "6":
                    JOptionPane.showMessageDialog(null, generateReport());
                    break;

                case "7":
                    showingReportMenu = false;
                    break;

                default:
                    JOptionPane.showMessageDialog(null, "Invalid option. Please try again.");
            }
        }
    }

    // -------------- Array & Report Helper Methods -----------------

    public static String displaySendersAndRecipients() {
    if (sentMessages.isEmpty()) return "No sent messages found.";

    String result = "";
    for (int i = 0; i < sentMessages.size(); i++) {
        result += "Message ID: " + messageIDs.get(i) + "\n" +
                  "Message Hash: " + messageHashes.get(i) + "\n" +
                  "Message: " + sentMessages.get(i) + "\n\n";
    }
    return result;
}


    public static String findLongestSentMessage() {
        if (sentMessages.isEmpty()) return "No sent messages.";
        String longest = sentMessages.get(0);
        for (String msg : sentMessages) {
            if (msg.length() > longest.length()) longest = msg;
        }
        return longest;
    }

    public static String searchMessageByID(String id) {
    // First search in storedMessages
    for (Message msg : storedMessages) {
        if (msg.getMessageID().equals(id)) {
            return "Recipient: " + msg.getRecipient() + "\nMessage: " + msg.getMessage();
        }
    }

    // Then check in sentMessages
    for (int i = 0; i < messageIDs.size(); i++) {
        if (messageIDs.get(i).equals(id)) {
            return "Recipient: Unknown (not stored)\nMessage: " + sentMessages.get(i);
        }
    }

    return "Message ID not found.";
}


    public static ArrayList<String> searchMessagesByRecipient(String recipient) {
        ArrayList<String> results = new ArrayList<>();
        for (Message msg : storedMessages) {
            if (msg.getRecipient().equals(recipient)) {
                results.add(msg.getMessage());
            }
        }
        return results;
    }

    public static String deleteMessageByHash(String hash) {
    // First try deleting from storedMessages
    for (int i = 0; i < storedMessages.size(); i++) {
        Message msg = storedMessages.get(i);
        if (msg.createMessageHash().equals(hash)) {
            storedMessages.remove(i);
            rewriteStoredMessagesJson();
            return "Message \"" + msg.getMessage() + "\" successfully deleted.";
        }
    }

    // Then try deleting from sentMessages
    for (int i = 0; i < messageHashes.size(); i++) {
        if (messageHashes.get(i).equals(hash)) {
            String removedMsg = sentMessages.remove(i);
            messageHashes.remove(i);
            messageIDs.remove(i);
            return "Message \"" + removedMsg + "\" successfully deleted from sent messages.";
        }
    }

    return "Message not found.";
}


    public static String generateReport() {
    if (sentMessages.isEmpty()) return "No sent messages to report.";

    String report = "";
    for (int i = 0; i < sentMessages.size(); i++) {
        report += "Message ID: " + messageIDs.get(i) + "\n" +
                  "Message Hash: " + messageHashes.get(i) + "\n" +
                  "Message: " + sentMessages.get(i) + "\n\n";
    }
    return report;
}


    // ----------------- File IO Helpers ------------------

    // Reads stored messages from JSON file into storedMessages array
    public static ArrayList<Message> loadStoredMessagesFromJson() {
        Gson gson = new Gson();
        try {
            File file = new File("storedMessages.json");
            if (file.exists()) {
                FileReader reader = new FileReader(file);
                Type listType = new TypeToken<ArrayList<Message>>() {}.getType();
                ArrayList<Message> messages = gson.fromJson(reader, listType);
                reader.close();
                if (messages != null) {
                    // Also update message hashes and IDs arrays on load
                    for (Message msg : messages) {
                        messageHashes.add(msg.createMessageHash());
                        messageIDs.add(msg.getMessageID());
                    }
                    return messages;
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error reading stored messages: " + e.getMessage());
        }
        return new ArrayList<>();
    }

    // Rewrites storedMessages.json after deletion or changes
    public static void rewriteStoredMessagesJson() {
        Gson gson = new Gson();
        try {
            FileWriter writer = new FileWriter("storedMessages.json");
            gson.toJson(storedMessages, writer);
            writer.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error updating stored messages file: " + e.getMessage());
        }
    }

    // --------------- Validation & Login Methods ---------------------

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


//-------------------------Finallllyy-----------------------------------------//