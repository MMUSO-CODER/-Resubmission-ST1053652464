import java.util.ArrayList;
import java.util.Scanner;

// ─── Message class ────────────────────────────────────────────────────────────
class Message {
    private String recipient;
    private String messageText;
    private String flag;
    private String messageHash;
    private String messageID;

    public Message(String recipient, String messageText, String flag) {
        this.recipient = recipient;
        this.messageText = messageText;
        this.flag = flag;
        this.messageHash = generateHash();
        this.messageID = generateID();
    }

    private String generateHash() {
        int hash = 0;
        for (char c : messageText.toCharArray()) {
            hash = (hash * 31 + c) % 10000;
        }
        return String.format("%04d", Math.abs(hash));
    }

    private String generateID() {
        return recipient.replaceAll("[^0-9]", "");
    }

    public String getRecipient()   { return recipient; }
    public String getMessageText() { return messageText; }
    public String getFlag()        { return flag; }
    public String getMessageHash() { return messageHash; }
    public String getMessageID()   { return messageID; }
}

// ─── MessageManager class ─────────────────────────────────────────────────────
class MessageManager {
    private ArrayList<String> sentMessages        = new ArrayList<>();
    private ArrayList<String> disregardedMessages = new ArrayList<>();
    private ArrayList<String> storedMessages      = new ArrayList<>();
    private ArrayList<String> messageHashes       = new ArrayList<>();
    private ArrayList<String> messageIDs          = new ArrayList<>();
    private ArrayList<Message> allMessages        = new ArrayList<>();

    public String addMessage(String recipient, String messageText, String flag) {
        if (!isValidRecipient(recipient)) {
            return "Invalid recipient. Must start with 0 or +27 and be 10 digits.";
        }
        if (messageText.length() > 250) return "Message too long (max 250 characters).";
        if (messageText.isEmpty())      return "Message cannot be empty.";

        Message msg = new Message(recipient, messageText, flag);
        allMessages.add(msg);
        messageHashes.add(msg.getMessageHash());
        messageIDs.add(msg.getMessageID());

        switch (flag.toLowerCase()) {
            case "sent":      sentMessages.add(messageText);
                              return "Message sent! Hash: " + msg.getMessageHash();
            case "stored":    storedMessages.add(messageText);
                              return "Message stored! Hash: " + msg.getMessageHash();
            case "disregard": disregardedMessages.add(messageText);
                              return "Message disregarded. Hash: " + msg.getMessageHash();
            default:          return "Unknown flag. Use Sent, Stored, or Disregard.";
        }
    }

    private boolean isValidRecipient(String r) {
        if (r == null || r.isEmpty()) return false;
        String digits = r.replaceAll("[^0-9]", "");
        if (r.startsWith("+27")) return digits.length() == 11;
        if (r.startsWith("0"))   return digits.length() == 10;
        return false;
    }

    public String displayStoredSenderRecipient() {
        StringBuilder sb = new StringBuilder("=== Stored Messages ===\n");
        boolean found = false;
        for (Message m : allMessages) {
            if (m.getFlag().equalsIgnoreCase("stored")) {
                sb.append("Recipient: ").append(m.getRecipient())
                  .append(" | Message: ").append(m.getMessageText()).append("\n");
                found = true;
            }
        }
        if (!found) sb.append("No stored messages found.\n");
        return sb.toString();
    }

    public String displayLongestMessage() {
        if (allMessages.isEmpty()) return "No messages available.";
        Message longest = allMessages.get(0);
        for (Message m : allMessages) {
            if (m.getMessageText().length() > longest.getMessageText().length()) {
                longest = m;
            }
        }
        return "Longest message: \"" + longest.getMessageText() + "\"";
    }

    public String searchByMessageID(String id) {
        for (Message m : allMessages) {
            if (m.getMessageID().equals(id)) {
                return "Recipient: " + m.getRecipient() + " | Message: \"" + m.getMessageText() + "\"";
            }
        }
        return "Message ID " + id + " not found.";
    }

    public String searchByRecipient(String recipient) {
        StringBuilder sb = new StringBuilder("=== Messages for " + recipient + " ===\n");
        boolean found = false;
        for (Message m : allMessages) {
            if (m.getRecipient().equals(recipient)) {
                sb.append("\"").append(m.getMessageText()).append("\" [").append(m.getFlag()).append("]\n");
                found = true;
            }
        }
        if (!found) return "No messages found for: " + recipient;
        return sb.toString();
    }

    public String deleteByHash(String hash) {
        for (int i = 0; i < allMessages.size(); i++) {
            if (allMessages.get(i).getMessageHash().equals(hash)) {
                Message removed = allMessages.remove(i);
                messageHashes.remove(hash);
                messageIDs.remove(removed.getMessageID());
                switch (removed.getFlag().toLowerCase()) {
                    case "sent":      sentMessages.remove(removed.getMessageText()); break;
                    case "stored":    storedMessages.remove(removed.getMessageText()); break;
                    case "disregard": disregardedMessages.remove(removed.getMessageText()); break;
                }
                return "\"" + removed.getMessageText() + "\" deleted successfully.";
            }
        }
        return "Hash " + hash + " not found.";
    }

    public String displayFullReport() {
        if (allMessages.isEmpty()) return "No messages to display.";
        StringBuilder sb = new StringBuilder();
        sb.append("========================================\n");
        sb.append("         FULL MESSAGE REPORT\n");
        sb.append("========================================\n");
        for (int i = 0; i < allMessages.size(); i++) {
            Message m = allMessages.get(i);
            sb.append("Message ").append(i + 1).append(":\n");
            sb.append("  ID       : ").append(m.getMessageID()).append("\n");
            sb.append("  Recipient: ").append(m.getRecipient()).append("\n");
            sb.append("  Message  : ").append(m.getMessageText()).append("\n");
            sb.append("  Flag     : ").append(m.getFlag()).append("\n");
            sb.append("  Hash     : ").append(m.getMessageHash()).append("\n");
            sb.append("----------------------------------------\n");
        }
        sb.append("Total: ").append(allMessages.size())
          .append(" | Sent: ").append(sentMessages.size())
          .append(" | Stored: ").append(storedMessages.size())
          .append(" | Disregarded: ").append(disregardedMessages.size()).append("\n");
        return sb.toString();
    }

    public ArrayList<String> getSentMessages()        { return sentMessages; }
    public ArrayList<String> getDisregardedMessages() { return disregardedMessages; }
    public ArrayList<String> getStoredMessages()      { return storedMessages; }
    public ArrayList<String> getMessageHashes()       { return messageHashes; }
    public ArrayList<String> getMessageIDs()          { return messageIDs; }
    public ArrayList<Message> getAllMessages()         { return allMessages; }
}

// ─── Main class (entry point) ─────────────────────────────────────────────────
public class Main {

    static Scanner scanner = new Scanner(System.in);
    static MessageManager manager = new MessageManager();

    public static void main(String[] args) {
        loadTestData();

        int choice = -1;
        while (choice != 0) {
            printMainMenu();
            choice = getIntInput("Enter choice: ");
            switch (choice) {
                case 1: sendMessageMenu();    break;
                case 2: showArrays();         break;
                case 3: showQuickStats();     break;
                case 4: storedMessagesMenu(); break;
                case 0: System.out.println("Goodbye!"); break;
                default: System.out.println("Invalid option.");
            }
        }
        scanner.close();
    }

    static void printMainMenu() {
        System.out.println("\n==============================");
        System.out.println("       MESSAGING APP");
        System.out.println("==============================");
        System.out.println(" 1. Send / Add a Message");
        System.out.println(" 2. View Arrays");
        System.out.println(" 3. Quick Stats");
        System.out.println(" 4. Stored Messages Menu");
        System.out.println(" 0. Exit");
        System.out.println("==============================");
    }

    static void sendMessageMenu() {
        System.out.print("Recipient: ");
        String recipient = scanner.nextLine().trim();
        System.out.print("Message: ");
        String text = scanner.nextLine().trim();
        System.out.print("Flag (Sent/Stored/Disregard): ");
        String flag = scanner.nextLine().trim();
        System.out.println(manager.addMessage(recipient, text, flag));
    }

    static void showArrays() {
        System.out.println("\n--- Arrays ---");
        System.out.println("Sent:        " + manager.getSentMessages());
        System.out.println("Disregarded: " + manager.getDisregardedMessages());
        System.out.println("Stored:      " + manager.getStoredMessages());
        System.out.println("Hashes:      " + manager.getMessageHashes());
        System.out.println("IDs:         " + manager.getMessageIDs());
    }

    static void showQuickStats() {
        System.out.println("\n--- Stats ---");
        System.out.println("Total: "       + manager.getAllMessages().size());
        System.out.println("Sent: "        + manager.getSentMessages().size());
        System.out.println("Stored: "      + manager.getStoredMessages().size());
        System.out.println("Disregarded: " + manager.getDisregardedMessages().size());
    }

    static void storedMessagesMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Stored Messages Menu ---");
            System.out.println(" a. Display sender & recipient");
            System.out.println(" b. Display longest message");
            System.out.println(" c. Search by message ID");
            System.out.println(" d. Search by recipient");
            System.out.println(" e. Delete by message hash");
            System.out.println(" f. Full report");
            System.out.println(" 0. Back");
            System.out.print("Choice: ");
            String input = scanner.nextLine().trim().toLowerCase();

            switch (input) {
                case "a" -> System.out.println(manager.displayStoredSenderRecipient());
                case "b" -> System.out.println(manager.displayLongestMessage());
                case "c" -> {
                    System.out.print("Enter message ID: ");
                    System.out.println(manager.searchByMessageID(scanner.nextLine().trim()));
                }
                case "d" -> {
                    System.out.print("Enter recipient: ");
                    System.out.println(manager.searchByRecipient(scanner.nextLine().trim()));
                }
                case "e" -> {
                    System.out.print("Enter hash: ");
                    System.out.println(manager.deleteByHash(scanner.nextLine().trim()));
                }
                case "f" -> System.out.println(manager.displayFullReport());
                case "0" -> back = true;
                default -> System.out.println("Invalid option.");
            }
        }
    }

     static void loadTestData() {
        manager.addMessage("+27834557896", "Did you get the cake?",                                        "Sent");
        manager.addMessage("+27838884567", "Where are you? You are late! I have asked you to be on time.", "Stored");
        manager.addMessage("+27834484567", "Yohoooo, I am at your gate.",                                  "Disregard");
        manager.addMessage("0838884567",   "It is dinner time!",                                           "Sent");
        manager.addMessage("+27838884567", "Ok, I am leaving without you.",                                "Stored");
        System.out.println("Test data loaded.");
    }

    static int getIntInput(String prompt) {
        System.out.print(prompt);
        try { return Integer.parseInt(scanner.nextLine().trim()); }
        catch (NumberFormatException e) { return -1; }
    }
}
