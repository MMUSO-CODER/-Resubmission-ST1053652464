public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Welcome to QuickChat");

        System.out.println("How many messages do you want to send?");

        int num = input.nextInt();

        input.nextLine();

        int total = 0;

        while (true) {

            System.out.println("\n1. Send Message");

            System.out.println("2. Show Recently Sent");

            System.out.println("3. Quit");

            System.out.print("Choose: ");

            int option = input.nextInt();

            input.nextLine();

            if (option == 1) {

                for (int i = 0; i < num; i++) {

                    System.out.print("Recipient Number: ");

                    String recipient = input.nextLine();

                    System.out.print("Message: ");

                    String text = input.nextLine();

                    Message msg = new Message(recipient, text);

                    if (!msg.checkRecipientCell()) {

                        System.out.println("Cell phone number incorrectly formatted.");

                        continue;

                    }

                    if (!msg.checkMessageLength()) {

                        continue;

                    }

                    System.out.println("\n1. Send");

                    System.out.println("2. Discard");

                    System.out.println("3. Store");

                    int choice = input.nextInt();

                    input.nextLine();

                    System.out.println(msg.sendMessage(choice));

                    msg.printMessage();

                    total++;

                }

                System.out.println("Total Messages Sent: " + total);

            } else if (option == 2) {

                System.out.println("Coming Soon.");

            } else if (option == 3) {

                System.out.println("Goodbye.");

                break;

            } else {

                System.out.println("Invalid Option");
                
                class Message {

    private String messageID;

    private String recipient;

    private String message;

    public Message(String recipient, String message) {

        this.recipient = recipient;

        this.message = message;

        Random rand = new Random();

        messageID = String.valueOf(1000000000L + Math.abs(rand.nextLong()) % 9000000000L);

    }

    public boolean checkRecipientCell() {

        return recipient.startsWith("+") && recipient.length() <= 12;

    }

    public boolean checkMessageLength() {

        if (message.length() <= 250) {

            return true;

        }

        System.out.println("Message exceeds 250 characters.");

        return false;

    }

    public String createMessageHash() {

        String[] words = message.split(" ");

        String first = words[0].toUpperCase();

        String last = words[words.length - 1].toUpperCase();

        return messageID.substring(0, 2) + ":0:" + first + last;

    }

    public String sendMessage(int option) {

        switch (option) {

            case 1:

                return "Message successfully sent.";

            case 2:

                return "Press 0 to delete the message.";

            case 3:

                return "Message successfully stored.";

            default:

                return "Invalid option.";

        }

    }

    public void printMessage() {
        System.out.println("\nMessage ID: " + messageID);
         System.out.println("Message Hash: " + createMessageHash());     
         System.out.println("Recipient: " + recipient);              
         System.out.println("Message: " + message);
    }
    public int returnTotalMessages () {
    }
                

            
    

