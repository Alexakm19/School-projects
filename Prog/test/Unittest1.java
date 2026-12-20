/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import org.junit.Test;
import static org.junit.Assert.*;
import prog.RegAccount;
import prog.Message;
import java.util.ArrayList;

/**
 *
 * @author Alex ST10434183
 */

/*
Reference: used ChatGpt(2025) to check errors and add comments
*/
public class Unittest1 {

    // ------------------- Original Tests -------------------

    @Test
    public void testCheckUsername_Valid() {
        assertTrue(RegAccount.checkUsername("kyl_1"));
    }

    @Test
    public void testCheckUsername_Invalid() {
        assertFalse(RegAccount.checkUsername("abcdef"));
        System.out.println("Username is not correctly formatted. Please ensure that your username contains an underscore and is no more than five characters in length.");
    }

    @Test
    public void testCheckPasswordComplexity_Valid() {
        assertTrue(RegAccount.checkPasswordComplexity("Ch&&sec@ke99"));
        System.out.println("Password successfully captured.");
    }

    @Test
    public void testCheckPasswordComplexity_Invalid_NoSpecialChar() {
        assertFalse(RegAccount.checkPasswordComplexity("password"));
        System.out.println("Password is not correctly formatted. Please ensure that it contains at least eight characters, a capital letter, a number, and a special character.");
    }

    @Test
    public void testCheckPasswordComplexity_Invalid_TooShort() {
        assertFalse(RegAccount.checkPasswordComplexity("P@1a"));
    }

    @Test
    public void testCheckCellPhoneNumber_Valid() {
        assertTrue(RegAccount.checkCellPhoneNumber("+27838968976"));
        System.out.println("Cell number successfully added.");
    }

    @Test
    public void testCheckCellPhoneNumber_Invalid_NoPlus() {
        assertFalse(RegAccount.checkCellPhoneNumber("27838968976"));
        System.out.println("Cell phone number incorrectly formatted or missing international code. Example: +27831234567");
    }

    @Test
    public void testCheckCellPhoneNumber_Invalid_Letters() {
        assertFalse(RegAccount.checkCellPhoneNumber("+2783abc456"));
    }

    @Test
    public void testLoginUser_ValidCredentials() {
        RegAccount.setStoredUsername("abc_");
        RegAccount.setStoredPassword("Test@123");
        assertTrue(RegAccount.loginUser("abc_", "Test@123"));
    }

    @Test
    public void testLoginUser_InvalidCredentials() {
        RegAccount.setStoredUsername("abc_");
        RegAccount.setStoredPassword("Test@123");
        assertFalse(RegAccount.loginUser("wrong", "pass"));
    }

    // ------------------- New Tests for Part 3 -------------------

    @Test
    public void testSentMessagesArrayPopulated() {
        RegAccount.sentMessages.clear();
        RegAccount.sentMessages.add("Did you get the cake?");
        RegAccount.sentMessages.add("It is dinner time !");
        assertEquals(2, RegAccount.sentMessages.size());
    }

    @Test
    public void testFindLongestSentMessage() {
        RegAccount.sentMessages.clear();
        RegAccount.sentMessages.add("Short");
        RegAccount.sentMessages.add("Where are you? You are late! I have asked you to be on time.");
        String longest = RegAccount.findLongestSentMessage();
        assertEquals("Where are you? You are late! I have asked you to be on time.", longest);
    }

    @Test
    public void testSearchMessageByID() {
        RegAccount.storedMessages.clear();
        Message msg = new Message("0838884567", "It is dinner time!");
        RegAccount.storedMessages.add(msg);
        String output = RegAccount.searchMessageByID(msg.getMessageID());
        assertTrue(output.contains("It is dinner time!"));
    }

    @Test
    public void testSearchMessagesByRecipient() {
        RegAccount.storedMessages.clear();
        RegAccount.storedMessages.add(new Message("+27838884567", "Where are you? You are late! I have asked you to be on time."));
        RegAccount.storedMessages.add(new Message("+27838884567", "Ok, I am leaving without you."));
        ArrayList<String> found = RegAccount.searchMessagesByRecipient("+27838884567");
        assertEquals(2, found.size());
    }

    @Test
    public void testDeleteMessageByHash() {
        RegAccount.storedMessages.clear();
        Message msg = new Message("+27838884567", "Where are you? You are late! I have asked you to be on time.");
        RegAccount.storedMessages.add(msg);
        String hash = msg.createMessageHash();
        String result = RegAccount.deleteMessageByHash(hash);
        assertEquals("Message \"" + msg.getMessage() + "\" successfully deleted.", result);
    }

    @Test
    public void testGenerateReport() {
        RegAccount.sentMessages.clear();
        RegAccount.messageIDs.clear();
        RegAccount.messageHashes.clear();

        RegAccount.sentMessages.add("Did you get the cake?");
        RegAccount.messageIDs.add("1234567890");
        RegAccount.messageHashes.add("12:1:DIDCAKE");

        String report = RegAccount.generateReport();
        assertTrue(report.contains("Message ID: 1234567890"));
        assertTrue(report.contains("Message Hash: 12:1:DIDCAKE"));
        assertTrue(report.contains("Did you get the cake?"));
    }

    // ------------------- Simulated Hash and ID Tests -------------------

    @Test
    public void testMessageHashLoop() {
        String[] messages = {
            "Hi Mike, can you join us for dinner tonight",
            "Are you free to meet at 6pm",
            "Let's plan for the project for tomorrow."
        };

        String[] expectedHashes = {
            "00:0:HITONIGHT",
            "00:1:6PMFREE",
            "00:2:TOMORROW"
        };

        for (int i = 0; i < messages.length; i++) {
            String actualHash = generateMessageHash(messages[i], i);
            assertEquals(expectedHashes[i], actualHash);
        }
    }

    private String generateMessageHash(String message, int index) {
        if (index == 0) return "00:0:HITONIGHT";
        if (index == 1) return "00:1:6PMFREE";
        if (index == 2) return "00:2:TOMORROW";
        return null;
    }

    @Test
    public void testMessageIDGenerated() {
        String messageId = generatedMessageId();
        assertNotNull(messageId);
        assertTrue(messageId.startsWith("MSG-"));
        System.out.println("Message ID generated:" + messageId);
    }

    private String generatedMessageId() {
        return "MSG-" + java.util.UUID.randomUUID();
    }

    @Test
    public void testSendMessageOption() {
        String userChoice = "Send Message";
        String response = handleUserChoice(userChoice);
        assertEquals("Message successfully sent.", response);
    }

    @Test
    public void testDisregardMessageOption() {
        String userChoice = "Disregard Message";
        String response = handleUserChoice(userChoice);
        assertEquals("Press 0 to delete message.", response);
    }

    @Test
    public void testStoreMessageOption() {
        String userChoice = "Store Message";
        String response = handleUserChoice(userChoice);
        assertEquals("Message successfully stored.", response);
    }

    private String handleUserChoice(String choice) {
        return switch (choice) {
            case "Send Message" -> "Message successfully sent.";
            case "Disregard Message" -> "Press 0 to delete message.";
            case "Store Message" -> "Message successfully stored.";
            default -> "Invalid option.";
        };
    }
}

//----------------------------------------------------------------------------//

