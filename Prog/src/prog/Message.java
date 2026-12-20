package prog;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import javax.swing.*;
import java.io.FileWriter;
import java.io.IOException;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 *
 * @author Alex ST10434183
 */
public class Message {
    private static int totalMessages = 0;

    private final String messageID;
    private final String recipient;
    private final String message;
    private final String messageHash;

    // Constructor
    public Message(String recipient, String message) {
        this.messageID = generateMessageID();
        this.recipient = recipient;
        this.message = message;
        this.messageHash = createMessageHash();
        totalMessages++;
    }

    // Generate 10-digit messageID string (leading zeros if needed)
    private String generateMessageID() {
        Random rand = new Random();
        long num = (long)(rand.nextDouble() * 1_000_000_0000L);  // max 10-digit number
        return String.format("%010d", num);
    }

    public boolean checkMessageID() {
        return messageID.length() == 10;
    }

    public int checkRecipientCell() {
        if (recipient.startsWith("+") && recipient.length() >= 10 && recipient.length() <= 11) {
            return 1;
        }
        return 0;
    }

    public String createMessageHash() {
        String[] words = message.trim().split("\\s+");
        String firstWord = words.length > 0 ? words[0] : "";
        String lastWord = words.length > 1 ? words[words.length - 1] : firstWord;
        return (messageID.substring(0, 2) + ":" + totalMessages + ":" + firstWord + lastWord).toUpperCase();
    }

    public String sendMessage() {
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
            return "Message sent.";
        } else if (choice == 1) {
            return "Message disregarded.";
        } else if (choice == 2) {
            storeMessage();
            return "Message stored for later.";
        }
        return "No action taken.";
    }

    // Return details of this message in a formatted string
    public String printMessageDetails() {
        return "Message ID: " + messageID + "\n" +
               "Message Hash: " + messageHash + "\n" +
               "Recipient: " + recipient + "\n" +
               "Message: " + message;
    }

    public static String printMessages(ArrayList<Message> sentMessages) {
        StringBuilder result = new StringBuilder();
        for (Message msg : sentMessages) {
            result.append(msg.printMessageDetails()).append("\n\n");
        }
        return result.toString();
    }

    public static int returnTotalMessages() {
        return totalMessages;
    }

    // Append messages to JSON array file
    public void storeMessage() {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        File file = new File("storedMessages.json");
        List<Message> messagesList;

        try {
            if (file.exists()) {
                FileReader reader = new FileReader(file);
                Message[] existingMessages = gson.fromJson(reader, Message[].class);
                reader.close();

                if (existingMessages != null) {
                    messagesList = new ArrayList<>(List.of(existingMessages));
                } else {
                    messagesList = new ArrayList<>();
                }
            } else {
                messagesList = new ArrayList<>();
            }

            messagesList.add(this);

            FileWriter writer = new FileWriter(file);
            gson.toJson(messagesList, writer);
            writer.close();

        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error storing message: " + e.getMessage());
        }
    }

    // ------------------ Getters -------------------
    public String getMessageID() {
        return messageID;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

}