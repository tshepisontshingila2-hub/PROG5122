package chat.app;

import javax.swing.JOptionPane;

public class ChatApp {

    public static void main(String[] args) {
        Registration registration = new Registration();
        registration.userInput();

        Message message = new Message();

        while (true) {
            String userInput = JOptionPane.showInputDialog(
                    "Welcome to QuickChat! Choose an option:\n" +
                            "1: Send Message\n" +
                            "2: Show Recently Sent Message\n" +
                            "3: Display Message Report\n" +
                            "4: Search Message by Recipient\n" +
                            "5: Delete Message by Hash\n" +
                            "6: Quit\n" +
                            "Enter your choice (1-6):");

            if (userInput == null) {
                JOptionPane.showMessageDialog(null, "Goodbye!");
                break;
            }

            int choice;
            try {
                choice = Integer.parseInt(userInput.trim());
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Invalid input. Please enter a number between 1 and 6.");
                continue;
            }

            switch (choice) {
                case 1: // Send Message
                    String numStr = JOptionPane.showInputDialog("How many messages would you like to send?");
                    int numberOfMessages;
                    try {
                        numberOfMessages = Integer.parseInt(numStr.trim());
                        if (numberOfMessages <= 0) throw new NumberFormatException();
                    } catch (Exception e) {
                        JOptionPane.showMessageDialog(null, "Invalid number of messages.");
                        break;
                    }
                    message.sendMessages(numberOfMessages);
                    break;

                case 2: // Show Recently Sent Message
                    String recentMessage = message.getRecentlySentMessage();
                    JOptionPane.showMessageDialog(null, recentMessage);
                    break;

                case 3: // Display Full Message Report
                    String report = message.displayFullReport();
                    JOptionPane.showMessageDialog(null, report);
                    break;

                case 4: // Search Messages by Recipient
                    String recipient = JOptionPane.showInputDialog("Enter recipient phone number (+27):");
                    if (recipient != null && !recipient.isBlank()) {
                        String searchResult = message.searchByRecipient(recipient.trim());
                        JOptionPane.showMessageDialog(null, searchResult);
                    }
                    break;

                case 5: // Delete Message by Hash
                    String hashToDelete = JOptionPane.showInputDialog("Enter the Message Hash to delete:");
                    if (hashToDelete != null && !hashToDelete.isBlank()) {
                        String deleteResult = message.deleteMessageByHash(hashToDelete.trim());
                        JOptionPane.showMessageDialog(null, deleteResult);
                    }
                    break;

                case 6: // Quit
                    JOptionPane.showMessageDialog(null, "Goodbye!");
                    return;

                default:
                    JOptionPane.showMessageDialog(null, "Invalid choice. Please select a number between 1 and 6.");
            }
        }
    }
}
