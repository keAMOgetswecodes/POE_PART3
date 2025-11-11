/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package RC;
import java.util.Random;
import javax.swing.JOptionPane;
import java.util.ArrayList;
import java.util.List;

class Message {
    int totalMessages = 0;
    Random random = new Random();
    
    // All the arrays
    private List<String> sentMessages = new ArrayList<>();
    private List<String> disregardedMessages = new ArrayList<>();
    private List<String> storedMessages = new ArrayList<>();
    private List<String> messageHashes = new ArrayList<>();
    private List<String> messageIDs = new ArrayList<>();
    private List<String> recipients = new ArrayList<>();
    private List<String> messageContents = new ArrayList<>();
    private List<String> messageFlags = new ArrayList<>();

    public void sendMessages() {
        int numMessages = Integer.parseInt(JOptionPane.showInputDialog("How many messages to send? "));

        for (int i = 0; i < numMessages; i++) {
            String recipient = JOptionPane.showInputDialog("Enter recipient (+27..): ");
            if (!checkRecipientCell(recipient)) {
                JOptionPane.showMessageDialog(null, "Invalid recipient");
                continue;
            }

            String message = JOptionPane.showInputDialog("Enter message (max 250 chars): ");
            if (checkMessageLength(message).startsWith("Message exceeds")) {
                continue;
            }

            String messageID = generateMessageID();
            String messageHash = createMessageHash(messageID, message, i + 1);

            String details = "Message ID: " + messageID + "\nHash: " + messageHash +
                    "\nRecipient: " + recipient + "\nMessage: " + message;
            JOptionPane.showMessageDialog(null, details);

            String[] options = {"Send", "Store", "Disregard"};
            int choice = JOptionPane.showOptionDialog(null, "Choose action:", "Message Options",
                    JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, options, options[0]);

            String results = sendMessagesOption(choice, messageID, recipient, message, messageHash);
            JOptionPane.showMessageDialog(null, results);
        }
    }

    public String generateMessageID() {
        long id = 1000000000L + random.nextInt(900000000);
        return String.valueOf(id);
    }

    boolean checkRecipientCell(String recipient) {
        return recipient.startsWith("+27") && recipient.length() <= 13;
    }

    public String checkMessageLength(String message) {
        return message.length() > 250 ? "Message too long" : "Message ready";
    }

    public String createMessageHash(String messageID, String message, int count) {
        String[] messageArray = message.split(" ");
        String a = messageArray.length > 0 ? messageArray[0] : "MSG";
        String b = message.length() > 0 ? Character.toString(message.charAt(0)) : "X";
        String c = message.length() > 1 ? Character.toString(message.charAt(1)) : "Y";
        String d = String.valueOf(count + 1);
        String e = messageArray.length > 0 ? messageArray[messageArray.length - 1] : "END";
        return b + c + "," + d + "," + a.toUpperCase() + e.toUpperCase();
    }

    public String sendMessagesOption(int choice, String id, String recipient, String message, String hash) {
        recipients.add(recipient);
        messageContents.add(message);
        messageIDs.add(id);
        messageHashes.add(hash);

        switch (choice) {
            case 0 -> {
                sentMessages.add(message);
                messageFlags.add("Sent");
                totalMessages++;
                return "Message sent!";
            }
            case 1 -> {
                storedMessages.add(message);
                messageFlags.add("Stored");
                totalMessages++;
                return "Message stored!";
            }
            case 2 -> {
                disregardedMessages.add(message);
                messageFlags.add("Disregarded");
                return "Message disregarded.";
            }
            default -> {
                return "Invalid option.";
            }
        }
    }

   
    public void populateTestData() {
        String[] messages = {
            "Did you get the cake?",
            "Where are you? You are late! I have asked you to be on time.", 
            "Yohoooo, I am at your gate.",
            "It is dinner time!",
            "Ok, I am leaving without you."
        };
        
        String[] recipientsList = {
            "+27834557896", "+27838884567", "+27834484567", "083884567", "+27838884567"
        };
        
        
        String[] flags = {"Sent", "Sent", "Disregarded", "Sent", "Stored"};
        
        
        clearAllData();
        
        for (int i = 0; i < messages.length; i++) {
            String id = generateMessageID();
            String hash = createMessageHash(id, messages[i], i);
            
            recipients.add(recipientsList[i]);
            messageContents.add(messages[i]);
            messageIDs.add(id);
            messageHashes.add(hash);
            messageFlags.add(flags[i]);
            
            switch (flags[i]) {
                case "Sent" -> sentMessages.add(messages[i]);
                case "Stored" -> storedMessages.add(messages[i]);
                case "Disregarded" -> disregardedMessages.add(messages[i]);
            }
            totalMessages++;
        }
        JOptionPane.showMessageDialog(null, "Test data loaded! 5 messages added.");
    }

    private void clearAllData() {
        sentMessages.clear();
        disregardedMessages.clear();
        storedMessages.clear();
        messageHashes.clear();
        messageIDs.clear();
        recipients.clear();
        messageContents.clear();
        messageFlags.clear();
        totalMessages = 0;
    }

    
    public List<String> getSentMessages() {
        return new ArrayList<>(sentMessages);
    }

    public String findLongestSentMessage() {
        String longest = "";
        for (int i = 0; i < messageFlags.size(); i++) {
            if ("Sent".equals(messageFlags.get(i))) {
                String msg = messageContents.get(i);
                if (msg.length() > longest.length()) {
                    longest = msg;
                }
            }
        }
        return longest;
    }

    public List<String> searchMessagesByRecipient(String recipient) {
        List<String> result = new ArrayList<>();
        for (int i = 0; i < recipients.size(); i++) {
            if (recipients.get(i).equals(recipient) && 
                ("Sent".equals(messageFlags.get(i)) || "Stored".equals(messageFlags.get(i)))) {
                result.add(messageContents.get(i));
            }
        }
        return result;
    }

    public void displayFullReport() {
        if (messageContents.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No messages found");
            return;
        }

        StringBuilder sb = new StringBuilder();
        sb.append("=== FULL MESSAGE REPORT ===\n\n");
        
        for (int i = 0; i < messageContents.size(); i++) {
            sb.append("Message ").append(i + 1).append(":\n");
            sb.append("  Hash: ").append(messageHashes.get(i)).append("\n");
            sb.append("  ID: ").append(messageIDs.get(i)).append("\n");
            sb.append("  Recipient: ").append(recipients.get(i)).append("\n");
            sb.append("  Status: ").append(messageFlags.get(i)).append("\n");
            sb.append("  Message: ").append(messageContents.get(i)).append("\n\n");
        }

        JOptionPane.showMessageDialog(null, sb.toString());
    }
}


