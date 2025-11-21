package chat.app;
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;
import javax.swing.JOptionPane;


/**
 *
 * @author RC_Student_Lab
 */
public class Message {

    private ArrayList<MessageRecord> sentMessages;
    private ArrayList<MessageRecord> disregardedMessages;
    private ArrayList<MessageRecord> storedMessages;

    private ArrayList<String> messageHashes;
    private ArrayList<String> messageIds;

    private int messageCount;
    private boolean testMode; // if true, skip GUI dialogs for testing

    public Message() {
        this(false);
    }

    public Message(boolean testMode) {
        this.testMode = testMode;
        sentMessages = new ArrayList<>();
        disregardedMessages = new ArrayList<>();
        storedMessages = new ArrayList<>();
        messageHashes = new ArrayList<>();
        messageIds = new ArrayList<>();
        messageCount = 0;
    }

    // -------------------- BASIC GETTERS --------------------
    public ArrayList<MessageRecord> getSentMessages() {
        return sentMessages;
    }

    public String getRecentlySentMessage() {
        if (sentMessages.isEmpty()) return "No messages sent yet.";
        return displayMessageDetails(sentMessages.get(sentMessages.size() - 1));
    }

    // -------------------- MESSAGE VALIDATION --------------------
    public String validateMessageLength(String messageContent) {
        if (messageContent.length() > 250) {
            int excess = messageContent.length() - 250;
            return "Message exceeds 250 characters by " + excess + ". Reduce size.";
        }
        return "Message ready to send.";
    }
    // -------------------- HANDLE USER ACTION --------------------
public String handleUserAction(String action) {
    switch (action) {
        case "Send Message":
            return "Message Sent!";
        case "Disregard Message":
            return "Message disregarded. It was not sent.";
        case "Store Message":
            return "Message successfully stored.";
        default:
            return "Invalid action.";
    }
}

    // -------------------- REPORTING --------------------
    public String displayLongestMessage() {
        if (sentMessages.isEmpty()) return "No messages sent yet.";

        String longest = "";
        for (MessageRecord m : sentMessages) {
            if (m.getMessageContent().length() > longest.length()) {
                longest = m.getMessageContent();
            }
        }

        return "Longest Sent Message:\n" + longest;
    }

    public String searchByMessageId(String messageId) {
        for (MessageRecord m : sentMessages) {
            if (m.getMessageId().equals(messageId)) {
                return "Message found:\n" + displayMessageDetails(m);
            }
        }
        return "Message ID not found.";
    }

    public String searchByRecipient(String recipient) {
        StringBuilder sb = new StringBuilder("Messages sent to: " + recipient + "\n");
        boolean found = false;

        for (MessageRecord m : sentMessages) {
            if (m.getRecipient().equals(recipient)) {
                sb.append(displayMessageDetails(m)).append("\n");
                found = true;
            }
        }

        if (!found) return "No messages sent to " + recipient;
        return sb.toString().trim();
    }

    public String displayFullReport() {
        if (sentMessages.isEmpty()) return "Full Message Report:\nNo messages sent yet.";

        StringBuilder sb = new StringBuilder("Full Message Report:\n");
        for (MessageRecord m : sentMessages) {
            sb.append(displayMessageDetails(m)).append("\n\n");
        }
        return sb.toString().trim();
    }

    // -------------------- DELETE MESSAGE BY HASH --------------------
    public String deleteMessageByHash(String hash) {
        for (int i = 0; i < sentMessages.size(); i++) {
            MessageRecord m = sentMessages.get(i);

            if (m.getMessageHash().equals(hash)) {
                messageIds.remove(m.getMessageId());
                messageHashes.remove(m.getMessageHash());
                sentMessages.remove(i);
                return "Message deleted successfully.";
            }
        }
        return "Message Hash not found.";
    }

    // -------------------- SENDING MESSAGES --------------------
    // Skip GUI prompts in test mode
    public void sendMessages(int numberOfMessages) {
        if (testMode) return; // skip GUI messages during unit tests

        for (int i = 0; i < numberOfMessages; i++) {
            String recipient = getValidRecipient();
            if (recipient == null) return;

            String content = getValidMessageContent();
            if (content == null) return;

            String messageId = generateRandom10DigitNumber();
            String hash = createMessageHash(messageId, content);

            MessageRecord record = new MessageRecord(messageId, messageCount + 1, recipient, content, hash);

            Object[] options = {"Send Message", "Disregard Message", "Store Message to send later"};

            int choice = JOptionPane.showOptionDialog(
                    null,
                    "What would you like to do with this message?",
                    "Choose an option",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.INFORMATION_MESSAGE,
                    null,
                    options,
                    options[0]
            );

            switch (choice) {
                case 0:
                    sentMessages.add(record);
                    messageHashes.add(hash);
                    messageIds.add(messageId);
                    messageCount++;
                    JOptionPane.showMessageDialog(null, "Message Sent!\n" + displayMessageDetails(record));
                    break;
                case 1:
                    disregardedMessages.add(record);
                    JOptionPane.showMessageDialog(null, "Message disregarded.");
                    break;
                case 2:
                    storedMessages.add(record);
                    JOptionPane.showMessageDialog(null, "Message stored for later.");
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "No action taken.");
            }
        }
    }

    // -------------------- UTIL METHODS --------------------
    public boolean checkRecipientCell(String recipient) {
        return recipient != null && recipient.matches("^\\+27\\d{9}$");
    }

    private String getValidRecipient() {
        while (true) {
            String r = JOptionPane.showInputDialog("Enter recipient (+27):");
            if (r == null) return null;
            if (checkRecipientCell(r)) return r;
            JOptionPane.showMessageDialog(null, "Invalid phone number.");
        }
    }

    private String getValidMessageContent() {
        while (true) {
            String msg = JOptionPane.showInputDialog("Enter your message (max 250 chars):");
            if (msg == null) return null;
            if (msg.length() <= 250) return msg;
            JOptionPane.showMessageDialog(null, "Message exceeds 250 characters.");
        }
    }

    private String generateRandom10DigitNumber() {
        return String.valueOf((long) (Math.random() * 9000000000L + 1000000000L));
    }

    private String createMessageHash(String id, String content) {
        String[] words = content.split(" ");
        String first = words[0].toUpperCase();
        String last = words[words.length - 1].toUpperCase();
        return id.substring(0, 2) + ":" + messageCount + ":" + first + last;
    }

    private String displayMessageDetails(MessageRecord m) {
        return "Message ID: " + m.getMessageId()
                + "\nMessage Hash: " + m.getMessageHash()
                + "\nRecipient: " + m.getRecipient()
                + "\nMessage: " + m.getMessageContent();
    }

    // -------------------- INTERNAL MESSAGE CLASS --------------------
    public class MessageRecord {
        private final String messageId;
        private final int messageCount;
        private final String recipient;
        private final String content;
        private final String hash;

        public MessageRecord(String id, int count, String rec, String msg, String h) {
            this.messageId = id;
            this.messageCount = count;
            this.recipient = rec;
            this.content = msg;
            this.hash = h;
        }

        public String getMessageId() { return messageId; }
        public String getMessageHash() { return hash; }
        public String getRecipient() { return recipient; }
        public String getMessageContent() { return content; }
    }
}