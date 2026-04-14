/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

import com.mycompany.registrations.Login;
import java.util.Scanner;


/**
 *
 * @author Student
 */
public class Registrations {

  
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String firstName, lastName, username, password, cellPhoneNumber;

        // Capture first name
        do {
            System.out.println("Enter first name (Only letters, no numbers or empty input):");
            firstName = scanner.nextLine();
            if (!firstName.matches("^[A-Za-z]+$")) {
                System.out.println(" enter letters only and do not leave it blank.\n");
            }
        } while (!firstName.matches("^[A-Za-z]+$"));
        System.out.println(" successfully captured.\n");

        // Capture last name
        do {
            System.out.println("Enter last name (Only letters, no numbers or empty input):");
            lastName = scanner.nextLine();
            if (!lastName.matches("^[A-Za-z]+$")) {
                System.out.println(" enter letters only and do not leave it blank.\n");
            }
        } while (!lastName.matches("^[A-Za-z]+$"));
        System.out.println(" successfully captured.\n");

        System.out.println("Hello " + firstName + " " + lastName);

        // Create Login object
        Login login = new Login();

        // Capture username
        do {
            System.out.println("Enter username (Must contain an underscore and be no more than 5 characters):");
            username = scanner.nextLine();
            if (!login.checkUserName(username)) {
                System.out.println("Username is not correctly formatted. Please ensure it contains an underscore and is no more than five characters.\n");
            }
        } while (!login.checkUserName(username));
        System.out.println("Username successfully captured.\n");

        // Capture password
        do {
            System.out.println("Enter password (At least 8 characters, a capital letter, a number, and a special character):");
            password = scanner.nextLine();
            if (!login.checkPasswordComplexity(password)) {
                System.out.println("Password is not correctly formatted. Please ensure it meets all complexity requirements.\n");
            }
        } while (!login.checkPasswordComplexity(password));
        System.out.println("Password successfully captured.\n");

        // Capture cell phone number
        do {
            System.out.println("Enter cell phone number (Must start with +27 and be followed by 9 digits):");
            cellPhoneNumber = scanner.nextLine();
            if (!login.checkCellPhoneNumber(cellPhoneNumber)) {
                System.out.println("Cell phone number incorrectly formatted. Please ensure it starts with +27 and has 9 digits.\n");
            }
        } while (!login.checkCellPhoneNumber(cellPhoneNumber));
        System.out.println("Cell phone number successfully added.\n");

        // Register user
        System.out.println(login.registerUser(username, password, cellPhoneNumber, firstName, lastName));

        // Login attempt
        String enteredUser, enteredPass;
        boolean loginSuccess;

        do {
            System.out.println("\nNow please log in.");

            System.out.print("Enter username: ");
            enteredUser = scanner.nextLine();

            System.out.print("Enter password: ");
            enteredPass = scanner.nextLine();

            loginSuccess = login.loginUser(enteredUser, enteredPass);

            if (!loginSuccess) {
                System.out.println("\nLogin failed! Username or password is incorrect. Please try again.");
            }
        } while (!loginSuccess);

        System.out.println(login.returnLoginStatus(loginSuccess));

        scanner.close();
    }
}