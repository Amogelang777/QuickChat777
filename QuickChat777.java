/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.quickchat777;

import javax.swing.JOptionPane;
import java.security.MessageDigest;
import java.util.ArrayList; 
import java.util.Random;
import java.util.Scanner;

   
    

class ChatApp {
    
 String username;
 String password;
 String CellphoneNumber;
 String firstName;
 String lastName;

//Username method 
    public static boolean Checkusername(String Username) {
        return Username.contains("_") && Username.length() <= 5;
    }

    //Password method 
    public static boolean Checkpassword(String password) {
        boolean hasUpper = false;
        boolean hasNumber = false;
        boolean hasSpecial = false;

        if (password.length() < 8) {
            return false;
        }
        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) {
            } else if (!Character.isDigit(c)) {
                hasUpper = true;
            } else if (Character.isDigit(c)) {
                hasNumber = true;
            } else if (!Character.isDigit(c)) {
                hasSpecial = true;
            }
        }
        return hasUpper && hasNumber && hasSpecial;

    }
// 

    public static boolean Checkcellphone(String cellphone) {
        if (cellphone.startsWith("+27") && cellphone.length() == 12) {
            for (int i = 3; i < cellphone.length(); i++) {
                if (!Character.isDigit(cellphone.charAt(i))) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    //REGISTER METHOD 
    public static void register() {

        System.out.println("Enter first name");
        String firstName = scan.nextLine();

        System.out.println("Enter last name");
        String LastName = scan.nextLine();

        //Username
        System.out.println("Enter username");
        String username = scan.nextLine();

        if (Checkusername(username)) {
            System.out.println("Username successfully captured");
        } else {
            System.out.println("Username is not correctly formated");
            return;
        }
        //Cellphone 
        System.out.println("Enter cellphone number ");
        String cellphone = scan.nextLine();

        if (Checkcellphone(cellphone)) {
            System.out.println("Cellphone number successfully captured");
        } else {
            System.out.println("Cellphone number is not correctly formatted");
        }

    }
    //LOGIN METHOD 

    public static void login() {

        System.out.println("Enter username");
        String username = scan.nextLine();

        System.out.println("Enter password");
        String password = scan.nextLine();

        if (username.equals(username) && password.equals(password))
        {
            System.out.println("Welcome, it is great to see you again.");
        } else {
            System.out.println("Username or password is incorrect,please try again");

        }

    }
    public class Message {

    static String messageID;
    static String recipientNumber;
    static String message;
    static String messageHash;
    static String messageStatus;

    static ArrayList<String> sentMessages = new ArrayList<>();
    static int totalMessages = 0;

    // Constructor
    public Message(String recipientNumber, String message) {
        this.messageID = generateMessageID();
        this.recipientNumber = recipientNumber;
        this.message = message;
        this.messageHash = createMessageHash();
    }

    // Auto generate message ID
    private String generateMessageID() {
           Random random = new Random();
        int num = 100000 + random.nextInt(900000);
        return "MSG" + num;
    }

    // Check message ID length
    public boolean checkMessageID() {
        return messageID.length() <= 10;
    }

    // Check recipient number
    public String checkRecipientCell() {

        if ((recipientNumber.startsWith("+27") || recipientNumber.startsWith("0"))
                && recipientNumber.length() <= 13) {
            return "Cell phone number successfully captured.";
        } else {
            return "Cell phone number is incorrectly formatted.";
        }
    }

    // Create message hash
    public String createMessageHash() {

        String[] words = message.split(" ");

        String firstWord = words[0];
        String lastWord = words[words.length - 1];

        return messageID.substring(0, 2).toUpperCase()
                + ":" + totalMessages
                + ":" + firstWord.toUpperCase()
                + lastWord.toUpperCase();
    }

    // Send, Store or Discard message
    public String SentMessage() {
   
        Scanner input = new Scanner(System.in);

        System.out.println("send message");
         System.out.println("store message");      
          System.out.println("Disregard Message");     
                
                
                

        int choice = input.nextInt();

        switch (choice) {

            case 1:
                messageStatus = "Sent";
                sentMessages.add(message);
                totalMessages++;
                return "Message successfully sent.";

            case 2:
                messageStatus = "Stored";
                StoreMessage();
                return "Message successfully stored.";

            case 3:
                messageStatus = "Disregarded";
                return "Message discarded.";

            default:
                return "Invalid option selected.";
        }
    }

    // Print all sent messages
    public String printMessage() {
System.out.println("/n=====MESSAGE DETAILS=====");

        return """
                -----------------------------------
                Message ID: """ + messageID +
                "\nRecipient: " + recipientNumber +
                "\nMessage: " + message +
                "\nMessage Hash: " + messageHash +
                "\nMessage Status: " + messageStatus +
                "\n-----------------------------------";
    }

    // Return total messages sent
    public int returnTotalMessages() {
        return totalMessages;
    }

    // Store message in JSON file
    public void StoreMessage() throws IOException {

        JSON jsonArray = new JSON();

        JSONObject messageDetails = new JSONObject();

        messageDetails.put("MessageID", messageID);
        messageDetails.put("Recipient", recipientNumber);
        messageDetails.put("Message", message);
        messageDetails.put("MessageHash", messageHash);
        messageDetails.put("Status", messageStatus);

        jsonArray.add(messageDetails);

        try (FileWriter file = new FileWriter("storedMessages.json")) {

            file.write(jsonArray.toJSONString());
            file.flush();

        }    }

    // Main Method
    public static void main(String[] args) {

        // Message 1
        Message msg1 = new Message (
                "+27718693002",
                "Hi Mike can you join us for dinner"
        );

        System.out.println(msg1.checkMessageID());
        System.out.println(msg1.checkRecipientCell());
        System.out.println("Hash: " + msg1.createMessageHash());

        System.out.println(msg1.SentMessage());

        System.out.println(msg1.printMessage());

        System.out.println("Total Sent Messages: "
                + msg1.returnTotalMessages());

        // Message 2
        Message msg2 = new Message(
                "08575975889",
                "Hi Keegan ,did you receive the payment?"
        );

        System.out.println(msg2.checkMessageID());
        System.out.println(msg2.checkRecipientCell());
        System.out.println("Hash: " + msg2.createMessageHash());

        System.out.println(msg2.SentMessage());

        System.out.println(msg2.printMessage());

        System.out.println("Total Sent Messages: "
                + msg2.returnTotalMessages());
    }
}

/**
 *
 * @author student
 */
public class QuickChat777 {

  public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter first name:");
        String firstName = scan.nextLine();
        System.out.println("Enter last name:");
        String LastName = scan.nextLine();
        System.out.println("Enter username");
        String username = scan.nextLine();
        if (Checkusername(username)) {
            System.out.println("Username succesfully captured");
        } else {
            System.out.println("Username is not correctly formated,please ensure it contains an underscore and is no more than 5 characters long");
            return;
        }
        //cellphone 
        System.out.println("Enter cellphone number");
        String cellphone = scan.nextLine();

        if (Checkcellphone(cellphone) && Checkusername(cellphone)) {
            System.out.println("Cellphone number successfully captured ");
        } else {
            System.out.println("Cellphone number is not incorrectly formatted or does not contain international code");

        }
         scan.close();
    }
} 


// Test Data Message 1-5
],  {
recipients[0] = "+278345578916";
messages[0] = "Did you get the cake?";
flags[0] = "Sent";
messageIDs[0] = "MSG001";
hashes[0] = generateHash(messages[0]);
},
        {
recipients[1] = "+27838884567";
messages[1] = "Where are you? you are late! I have asked you to be on time.";
flags[1] = "Stored";
messageIDs[1] = "MSG002";
hashes[1] = generateHash(messages[1]);
        }
        {
recipients[2] = "+27838884567";
messages[2] = "yohoooo, I am at your gato";
flags[2] = "Disregard";
messageIDs[2] = "MSG003";
hashes[2] = generateHash(messages[2]);
        }
        {
recipients[3] = "0838884567";
messages[3] = "It is dinner time!";
flags[3] = "Sent";
messageIDs[3] = "MSG004";
hashes[3] = generateHash(messages[3]);
{
}
recipients[4] = "+27838884567";
messages[4] = "Ok, I am leaving without you";
flags[4] = "Stored";
messageIDs[4] = "MSG005";
hashes[4] = generateHash(messages[4]);
]
},
// Task 4: Automated Unit Tests using the test data above
runUnitTests();

// Task 2: Stored Messages Menu
while (true) {
String menu = """
STORED MESSAGES MENU
a. Display Sender and Recipient of all Stored Messages
b. Display the Longest Stored Message
c. Search for a Message ID and display Recipient + Message
d. Search for all Messages Stored for a particular Recipient
e. Delete a Message using the Message Hash
f. Display a Report with full details of all Stored Messages
g. Exit
""";
String input = JOptionPane.showInputDialog(menu);
if (input == null) break;
char c = Character.toLowerCase(input.charAt(0));

switch (c) {
case 'a': JOptionPane.showMessageDialog(null, getStoredMessagesString()); break;
case 'b': JOptionPane.showMessageDialog(null, getLongestStoredMessage()); break;
case 'c': searchByID(); break;
case 'd': searchByRecipient(); break;
case 'e': deleteByHash(); break;
case 'f': JOptionPane.showMessageDialog(null, displayFullReport()); break;
case 'g': JOptionPane.showMessageDialog(null, "Program Closed"); return;
default: JOptionPane.showMessageDialog(null, "Invalid Option");
}
}
}

public static String generateHash(String msg) {
try {
MessageDigest md = MessageDigest.getInstance("MD5");
byte[] hashBytes = md.digest(msg.getBytes());
StringBuilder sb = new StringBuilder();
for (byte b : hashBytes) sb.append(String.format("%02x", b));
return sb.toString();
} catch (Exception e) { return "error"; }
}

public static String getStoredMessagesString() {
String output = "";
for (int i = 0; i < count; i++)
if (flags[i].equalsIgnoreCase("Stored"))
output += "Recipient: " + recipients[i] + "\nMessage: " + messages[i] + "\n\n";
return output.isEmpty()? "No stored messages" : output;
}

public static String getLongestStoredMessage() {
String longest = "";
for (int i = 0; i < count; i++)
if (flags[i].equalsIgnoreCase("Stored") && messages[i].length() > longest.length())
longest = messages[i];
return longest.isEmpty()? "No stored messages" : longest;
}

public static void searchByRecipient() {
String search = JOptionPane.showInputDialog("Enter recipient number:");
String found = "";
for (int i = 0; i < count; i++)
if (recipients[i].equals(search) && flags[i].equalsIgnoreCase("Stored"))
found += messages[i] + "\n\n";
JOptionPane.showMessageDialog(null, found.isEmpty()? "No messages found." : found);
}

public static void searchByID() {
String searchID = JOptionPane.showInputDialog("Enter Message ID:");
for (int i = 0; i < count; i++)
if (messageIDs[i].equalsIgnoreCase(searchID) && flags[i].equalsIgnoreCase("Stored")) {
JOptionPane.showMessageDialog(null, "Recipient: " + recipients[i] + "\nMessage: " + messages[i]);
return;
}
JOptionPane.showMessageDialog(null, "Message ID not found.");
}

public static boolean deleteByHash(String hashToDelete) {
for (int i = 0; i < count; i++)
if (hashes[i].equalsIgnoreCase(hashToDelete) && flags[i].equalsIgnoreCase("Stored")) {
flags[i] = "Deleted";
messages[i] = "";
return true;
}
return false;
}

public static void deleteByHash() {
String deleteHash = JOptionPane.showInputDialog("Enter Hash to Delete:");
if (deleteByHash(deleteHash))
JOptionPane.showMessageDialog(null, "Message successfully deleted.");
else
JOptionPane.showMessageDialog(null, "Hash not found.");
}

public static String displayFullReport() {
String report = "=== STORED MESSAGES REPORT ===\n\n";
for (int i = 0; i < count; i++)
if (flags[i].equalsIgnoreCase("Stored"))
report += "Message ID: " + messageIDs[i] + "\nRecipient: " + recipients[i] +
"\nMessage: " + messages[i] + "\nHash: " + hashes[i] + "\n-------------------------\n";

return report.equals("=== STORED MESSAGES REPORT ===\n\n")? "No stored messages" : report;
}

// Task 4: Unit Tests using assertEquals logic
public static void runUnitTests() {
// Test 1: Sent Messages array correctly populated
int sentCount = 0;
for (int i = 0; i < count; i++) if (flags[i].equalsIgnoreCase("Sent")) sentCount++;
assert sentCount == 2 : "Test 1 Failed: Expected 2 Sent messages";

// Test 2: Display longest stored message
assert getLongestStoredMessage().equals("Where are you? you are late! I have asked you to be on time.") : "Test 2 Failed";
    String[] hashes = null;

// Test 3: Delete message using hash
assert deleteByHash(hashes[1]) == true : "Test 3 Failed";
assert flags[1].equals("Deleted") : "Test 3 Failed";

// Test 4: Display report shows Message Hash, Recipient, Message
String report = displayFullReport();
assert report.contains("MSG005") : "Test 4 Failed";

JOptionPane.showMessageDialog(null, "All Unit Tests Passed");
}
 
