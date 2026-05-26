/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.messagepart2;

import java.util.Random;

/**
 *
 * @author Student
 */
public class MESSAGEPART2 {

    // --- Instance Variables (State fields) ---
    private String messageID;
    private int messageNumber;
    private String recipientCell;
    private String messageBody;
    private String messageHash;
    private String deliveryStatus;

    /**
     * STAGE 1 OF LIFECYCLE: OBJECT BIRTH (Constructor) This initializes the
     * object's initial state in memory.
     */
    public MESSAGEPART2(int messageNumber) {
        this.messageNumber = messageNumber;
        this.messageID = generateRandomID();
        this.deliveryStatus = "Unknown";
    }

    /**
     * Internal helper method where your Random logic is safely encapsulated.
     */
    private String generateRandomID() {
        Random random = new Random(); // Fixed: Lives safely inside a method block
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 10; i++) {
            sb.append(random.nextInt(10));
        }
        return sb.toString();
    }

    // --- STAGE 2 OF LIFECYCLE: MUTATION & VALIDATION ---
    public boolean checkMessageID() {
        return this.messageID != null && this.messageID.length() <= 10;
    }

    public String checkRecipientCell(String cellNumber) {
        if (cellNumber != null && cellNumber.length() >= 10 && cellNumber.length() <= 15 && cellNumber.startsWith("+")) {
            this.recipientCell = cellNumber;
            return "Valid Recipient";
        } else {
            return "Invalid Recipient: Must start with (+) and be between 10-15 characters.";
        }
    }

    public String validateAndSetMessage(String body) {
        if (body == null || body.trim().isEmpty() || body.length() > 250) {
            return "Please enter a message of less than 250 characters.";
        }
        this.messageBody = body;
        return "Message sent";
    }

    // --- STAGE 3 OF LIFECYCLE: OPERATIONAL PROCESSING ---
    public String createMessageHash() {
        if (this.messageID == null || this.messageBody == null || this.messageBody.trim().isEmpty()) {
            this.messageHash = "00:" + this.messageNumber + ":UNKNOWN";
            return this.messageHash;
        }

        String firstTwoDigits = this.messageID.substring(0, 2);
        String cleanBody = this.messageBody.trim();
        String[] words = cleanBody.split("\\s+");

        String firstWord = words[0];
        String lastWord = words[words.length - 1];

        String rawHash = firstTwoDigits + ":" + this.messageNumber + ":" + firstWord + lastWord;
        this.messageHash = rawHash.toUpperCase();
        return this.messageHash;
    }

    public String sentMessage(int menuChoice) {
        switch (menuChoice) {
            case 1:
                this.deliveryStatus = "Sent";
                return "Message successfully sent";
            case 2:
                this.deliveryStatus = "Disregarded";
                return "Message disregarded";
            case 3:
                this.deliveryStatus = "Stored";
                return "Message successfully stored";
            default:
                this.deliveryStatus = "Unknown";
                return "Invalid processing selection choice.";
        }
    }

    // --- STAGE 4 OF LIFECYCLE: SERIALIZATION & OUTPUT ---
    public String printMessages() {
        return "----------------------------------------\n"
                + "Message ID:    " + this.messageID + "\n"
                + "Message Hash:  " + (this.messageHash != null ? this.messageHash : "N/A") + "\n"
                + "Recipient:     " + (this.recipientCell != null ? this.recipientCell : "N/A") + "\n"
                + "Message:       " + (this.messageBody != null ? this.messageBody : "N/A") + "\n"
                + "Status:        " + this.deliveryStatus + "\n"
                + "----------------------------------------";
    }

    public String storeMessageAsJSON() {
        String safeBody = (this.messageBody != null) ? this.messageBody.replace("\"", "\\\"") : "";
        return "{\n"
                + "  \"messageID\": \"" + this.messageID + "\",\n"
                + "  \"messageNumber\": " + this.messageNumber + ",\n"
                + "  \"recipientCell\": \"" + (this.recipientCell != null ? this.recipientCell : "") + "\",\n"
                + "  \"messageBody\": \"" + safeBody + "\",\n"
                + "  \"messageHash\": \"" + (this.messageHash != null ? this.messageHash : "") + "\",\n"
                + "  \"deliveryStatus\": \"" + this.deliveryStatus + "\"\n"
                + "}";
    }

    // --- System Accessor Getters ---
    public String getMessageID() {
        return messageID;
    }

    public String getMessageHash() {
        return messageHash;
    }

    public String getDeliveryStatus() {
        return deliveryStatus;
    }

    // --- APPLICATION ENTRY EXECUTION POINT ---
    public static void main(String[] args) {
        System.out.println("=== Running Message1 Application Lifecycle Demo ===\n");

        // 1. Birth: Instantiate object
        MESSAGEPART2 testMessage = new MESSAGEPART2(1);

        // 2. Growth: Set data properties via validation
        testMessage.checkRecipientCell("+27821234567");
        testMessage.validateAndSetMessage("Welcome to the final submission program workflow!");

        // 3. Maturity: Process business rules
        testMessage.createMessageHash();
        testMessage.sentMessage(1);

        // 4. End-of-Life: Print reports before object is discarded from RAM
        System.out.println(testMessage.printMessages());
    }
} // This closing bracket must be the absolute last line of code in the file

    
 class MainJava { // Matches your actual NetBeans file name exactly

    // Instance Variables
    private String messageID;
    private int messageNumber;
    private String recipientCell;
    private String messageBody;
    private String messageHash;
    private String deliveryStatus;

    /**
     * Constructor initializing a new Message stage.
     *
     * @param messageNumber The current cumulative loop counter index.
     */
    public MainJava(int messageNumber) {
        this.messageNumber = messageNumber;
        this.messageID = generateRandomID();
        this.deliveryStatus = "Unknown";
    }

    /**
     * Internal utility to create a random ten-digit identifier string.
     */
    private String generateRandomID() {
        Random random = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 10; i++) {
            sb.append(random.nextInt(10));
        }
        return sb.toString();
    }

    // --- Validation & Generation Logic ---
    public boolean checkMessageID() {
        return this.messageID != null && this.messageID.length() <= 10;
    }

    public String checkRecipientCell(String cellNumber) {
        if (cellNumber != null && cellNumber.length() >= 10 && cellNumber.length() <= 15 && cellNumber.startsWith("+")) {
            this.recipientCell = cellNumber;
            return "Valid Recipient";
        } else {
            return "Invalid Recipient: Must start with a country code (+) and be between 10-15 characters.";
        }
    }

    public String validateAndSetMessage(String body) {
        if (body == null || body.trim().isEmpty() || body.length() > 250) {
            return "Please enter a message of less than 250 characters.";
        }
        this.messageBody = body;
        return "Message sent";
    }

    public String createMessageHash() {
        if (this.messageID == null || this.messageBody == null || this.messageBody.trim().isEmpty()) {
            this.messageHash = "00:" + this.messageNumber + ":UNKNOWN";
            return this.messageHash;
        }

        String firstTwoDigits = this.messageID.substring(0, 2);
        String cleanBody = this.messageBody.trim();
        String[] words = cleanBody.split("\\s+");

        String firstWord = words[0];
        String lastWord = words[words.length - 1];

        String rawHash = firstTwoDigits + ":" + this.messageNumber + ":" + firstWord + lastWord;
        this.messageHash = rawHash.toUpperCase();
        return this.messageHash;
    }

    public String sentMessage(int menuChoice) {
        switch (menuChoice) {
            case 1:
                this.deliveryStatus = "Sent";
                return "Message successfully sent";
            case 2:
                this.deliveryStatus = "Disregarded";
                return "Message disregarded";
            case 3:
                this.deliveryStatus = "Stored";
                return "Message successfully stored";
            default:
                this.deliveryStatus = "Unknown";
                return "Invalid processing selection choice.";
        }
    }

    public String printMessages() {
        return "----------------------------------------\n"
                + "Message ID:    " + this.messageID + "\n"
                + "Message Hash:  " + (this.messageHash != null ? this.messageHash : "N/A") + "\n"
                + "Recipient:     " + (this.recipientCell != null ? this.recipientCell : "N/A") + "\n"
                + "Message:       " + (this.messageBody != null ? this.messageBody : "N/A") + "\n"
                + "Status:        " + this.deliveryStatus + "\n"
                + "----------------------------------------";
    }

    public String storeMessageAsJSON() {
        String safeBody = (this.messageBody != null) ? this.messageBody.replace("\"", "\\\"") : "";

        return "{\n"
                + "  \"messageID\": \"" + this.messageID + "\",\n"
                + "  \"messageNumber\": " + this.messageNumber + ",\n"
                + "  \"recipientCell\": \"" + (this.recipientCell != null ? this.recipientCell : "") + "\",\n"
                + "  \"messageBody\": \"" + safeBody + "\",\n"
                + "  \"messageHash\": \"" + (this.messageHash != null ? this.messageHash : "") + "\",\n"
                + "  \"deliveryStatus\": \"" + this.deliveryStatus + "\"\n"
                + "}";
    }

    // --- System Accessor Getters ---
    public String getMessageID() {
        return messageID;
    }

    public String getMessageHash() {
        return messageHash;
    }

    public String getDeliveryStatus() {
        return deliveryStatus;
    }

    // --- Application Entry Execution Point ---
    public static void main(String[] args) {
        System.out.println("=== Running MainJava Application Demo ===\n");

        MainJava testMessage = new MainJava(1);

        System.out.println("Validating Cell: " + testMessage.checkRecipientCell("+27821234567"));
        System.out.println("Validating Body: " + testMessage.validateAndSetMessage("Welcome to the final submission program workflow!"));

        testMessage.createMessageHash();
        testMessage.sentMessage(1);

        System.out.println("\n--- TEXT OUTPUT FORMAT ---");
        System.out.println(testMessage.printMessages());

        System.out.println("\n--- JSON STORAGE FORMAT ---");
        System.out.println(testMessage.storeMessageAsJSON());
    }
}

    
    

    class MessageTest { // Matches your actual NetBeans file name exactly

    // --- Instance Variables (State Fields) ---
    private String messageID;
    private int messageNumber;
    private String recipientCell;
    private String messageBody;
    private String messageHash;
    private String deliveryStatus;

    /**
     * Constructor initializing a new Message stage.
     */
    public MessageTest(int messageNumber) {
        this.messageNumber = messageNumber;
        this.messageID = generateRandomID();
        this.deliveryStatus = "Unknown";
    }

    /**
     * Internal utility to create a random ten-digit identifier string.
     */
    private String generateRandomID() {
        Random random = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 10; i++) {
            sb.append(random.nextInt(10));
        }
        return sb.toString();
    }

    // --- Validation & Generation Logic ---
    public boolean checkMessageID() {
        return this.messageID != null && this.messageID.length() <= 10;
    }

    public String checkRecipientCell(String cellNumber) {
        if (cellNumber != null && cellNumber.length() >= 10 && cellNumber.length() <= 15 && cellNumber.startsWith("+")) {
            this.recipientCell = cellNumber;
            return "Valid Recipient";
        } else {
            return "Invalid Recipient: Must start with a country code (+) and be between 10-15 characters.";
        }
    }

    public String validateAndSetMessage(String body) {
        if (body == null || body.trim().isEmpty() || body.length() > 250) {
            return "Please enter a message of less than 250 characters.";
        }
        this.messageBody = body;
        return "Message sent";
    }

    public String createMessageHash() {
        if (this.messageID == null || this.messageBody == null || this.messageBody.trim().isEmpty()) {
            this.messageHash = "00:" + this.messageNumber + ":UNKNOWN";
            return this.messageHash;
        }

        String firstTwoDigits = this.messageID.substring(0, 2);
        String cleanBody = this.messageBody.trim();
        String[] words = cleanBody.split("\\s+");

        String firstWord = words[0];
        String lastWord = words[words.length - 1];

        String rawHash = firstTwoDigits + ":" + this.messageNumber + ":" + firstWord + lastWord;
        this.messageHash = rawHash.toUpperCase();
        return this.messageHash;
    }

    public String sentMessage(int menuChoice) {
        switch (menuChoice) {
            case 1:
                this.deliveryStatus = "Sent";
                return "Message successfully sent";
            case 2:
                this.deliveryStatus = "Disregarded";
                return "Message disregarded";
            case 3:
                this.deliveryStatus = "Stored";
                return "Message successfully stored";
            default:
                this.deliveryStatus = "Unknown";
                return "Invalid processing selection choice.";
        }
    }

    public String printMessages() {
        return "----------------------------------------\n"
                + "Message ID:    " + this.messageID + "\n"
                + "Message Hash:  " + (this.messageHash != null ? this.messageHash : "N/A") + "\n"
                + "Recipient:     " + (this.recipientCell != null ? this.recipientCell : "N/A") + "\n"
                + "Message:       " + (this.messageBody != null ? this.messageBody : "N/A") + "\n"
                + "Status:        " + this.deliveryStatus + "\n"
                + "----------------------------------------";
    }

    public String storeMessageAsJSON() {
        String safeBody = (this.messageBody != null) ? this.messageBody.replace("\"", "\\\"") : "";

        return "{\n"
                + "  \"messageID\": \"" + this.messageID + "\",\n"
                + "  \"messageNumber\": " + this.messageNumber + ",\n"
                + "  \"recipientCell\": \"" + (this.recipientCell != null ? this.recipientCell : "") + "\",\n"
                + "  \"messageBody\": \"" + safeBody + "\",\n"
                + "  \"messageHash\": \"" + (this.messageHash != null ? this.messageHash : "") + "\",\n"
                + "  \"deliveryStatus\": \"" + this.deliveryStatus + "\"\n"
                + "}";
    }

    // --- System Accessor Getters ---
    public String getMessageID() {
        return messageID;
    }

    public String getMessageHash() {
        return messageHash;
    }

    public String getDeliveryStatus() {
        return deliveryStatus;
    }

    // --- Integrated Test Suite Runner ---
    public static void runSystemUnitTests() {
        System.out.println("\n========================================");
        System.out.println("       RUNNING SYSTEM UNIT TESTS        ");
        System.out.println("========================================");
        int passedTests = 0;

        // Test 1: Message Length Success
        try {
            MessageTest msg = new MessageTest(0);
            String res = msg.validateAndSetMessage("Hi Mike, can you join us for dinner tonight?");
            if ("Message sent".equals(res)) {
                System.out.println("[PASS] Test 1: Message Length Success Verification.");
                passedTests++;
            } else {
                System.out.println("[FAIL] Test 1: Unexpected response string returned.");
            }
        } catch (Exception e) {
            System.out.println("[FAIL] Test 1 encountered an exception.");
        }

        // Test 2: Message Length Failure Boundary
        try {
            MessageTest msg = new MessageTest(1);
            StringBuilder invalidPayload = new StringBuilder();
            for (int i = 0; i < 251; i++) {
                invalidPayload.append("A");
            }
            String res = msg.validateAndSetMessage(invalidPayload.toString());
            if ("Please enter a message of less than 250 characters.".equals(res)) {
                System.out.println("[PASS] Test 2: Message Length Out-Of-Bounds Check.");
                passedTests++;
            } else {
                System.out.println("[FAIL] Test 2: Upper validation boundary breached.");
            }
        } catch (Exception e) {
            System.out.println("[FAIL] Test 2 encountered an exception.");
        }

        // Test 3: Hash Architecture Format
        try {
            MessageTest msg = new MessageTest(0);
            msg.checkRecipientCell("+27718693002");
            msg.validateAndSetMessage("Hi Mike, can you join us for dinner tonight?");
            String hash = msg.createMessageHash();
            if (hash != null && hash.contains(":0:") && hash.endsWith("TONIGHT?")) {
                System.out.println("[PASS] Test 3: Structural Hash Token Fingerprint Validation.");
                passedTests++;
            } else {
                System.out.println("[FAIL] Test 3: Generated hash string structural sequence mismatch.");
            }
        } catch (Exception e) {
            System.out.println("[FAIL] Test 3 encountered an exception.");
        }

        // Test 4: Workflow Delivery State Selection
        try {
            MessageTest msg = new MessageTest(0);
            String act1 = msg.sentMessage(1);
            boolean check1 = "Message successfully sent".equals(act1) && "Sent".equals(msg.getDeliveryStatus());

            String act2 = msg.sentMessage(2);
            boolean check2 = "Message disregarded".equals(act2) && "Disregarded".equals(msg.getDeliveryStatus());

            if (check1 && check2) {
                System.out.println("[PASS] Test 4: Workflow Delivery State State Assignments.");
                passedTests++;
            } else {
                System.out.println("[FAIL] Test 4: Invalid fallback handling values mapped.");
            }
        } catch (Exception e) {
            System.out.println("[FAIL] Test 4 encountered an exception.");
        }

        System.out.println("----------------------------------------");
        System.out.println("TEST RESULTS: " + passedTests + " / 4 PASSED");
        System.out.println("========================================\n");
    }

    // --- Application Entry Execution Point ---
    public static void main(String[] args) {
        System.out.println("=== Running MessageTestJava Application Demo ===");

        MessageTest testMessage = new MessageTest(1);
        System.out.println("Validating Cell: " + testMessage.checkRecipientCell("+27821234567"));
        System.out.println("Validating Body: " + testMessage.validateAndSetMessage("Welcome to the final submission program workflow!"));

        testMessage.createMessageHash();
        testMessage.sentMessage(1);

        System.out.println("\n--- TEXT OUTPUT FORMAT ---");
        System.out.println(testMessage.printMessages());

        System.out.println("\n--- JSON STORAGE FORMAT ---");
        System.out.println(testMessage.storeMessageAsJSON());

        // Automatically runs your 4 required unit test simulations here!
        runSystemUnitTests();
    }
}

        
    

