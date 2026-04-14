package com.mycompany.registrations;



import java.util.regex.Pattern;

public class Login {
    // These variables store the data after registration
    private String username;
    private String password;
    private String firstName;
    private String lastName;

    // --- TASK 3 METHODS ---

    public boolean checkUserName(String username) {
        return username.contains("_") && username.length() <= 5;
    }

    public boolean checkPasswordComplexity(String password) {
        String regex = "^(?=.*[A-Z])(?=.*[0-9])(?=.*[@#$%^&+=!]).{8,}$";
        return Pattern.compile(regex).matcher(password).matches();
    }

    public boolean checkCellPhoneNumber(String cell) {
        // Regex for SA: +27 followed by 9 digits
        String regex = "^\\+27\\d{9}$"; 
        return Pattern.compile(regex).matcher(cell).matches();
    }

    public String registerUser(String user, String pass, String cell, String fName, String lName) {
        if (!checkUserName(user)) {
            return "Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.";
        } 
        if (!checkPasswordComplexity(pass)) {
            return "Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";
        }
        if (!checkCellPhoneNumber(cell)) {
            return "Cell phone number incorrectly formatted or does not contain international code.";
        }

        // Linking data: save the inputs to the class variables
        this.username = user;
        this.password = pass;
        this.firstName = fName;
        this.lastName = lName;
        return "The conditions have been met, and the user has been registered successfully.";
    }

    public boolean loginUser(String enteredUser, String enteredPass) {
        return enteredUser.equals(this.username) && enteredPass.equals(this.password);
    }

    public String returnLoginStatus(boolean isLoggedIn) {
        if (isLoggedIn) {
            return "Welcome " + firstName + ", " + lastName + " it is great to see you again.";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }
}
