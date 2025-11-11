/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package RC;

class Login {
    private static String firstName;
    private static String lastName;
    private static String username;
    private static String password;
    private static String CellphoneNumber;

    public boolean checkUsername(String username) {
        return username.length() <= 5 && username.contains("_");
    }

    public boolean checkPasswordComplexity(String password) {
        boolean hasLength = password.length() >= 8;
        boolean hasUppercase = password.matches(".*[A-Z].*");
        boolean hasNumbers = password.matches(".*[0-9].*");
        boolean hasSpecialCharacters = password.chars().anyMatch(c -> !Character.isLetterOrDigit(c));
        return hasLength && hasUppercase && hasNumbers && hasSpecialCharacters;
    }

    public boolean checkCellphoneNumber(String number) {
        return number.length() == 12 && number.startsWith("+27");
    }

    public String userRegistration(String firstName, String lastName, String username, String password, String number) {
        if (!checkUsername(username)) {
            return "Username must have _ and be <= 5 characters";
        }
        if (!checkPasswordComplexity(password)) {
            return "Password needs 8+ chars, uppercase, number, and special character";
        }
        if (!checkCellphoneNumber(number)) {
            return "Cell number must start with +27 and be 12 digits";
        }

        Login.firstName = firstName;
        Login.lastName = lastName;
        Login.username = username;
        Login.password = password;
        Login.CellphoneNumber = number;
        return "Successful Registration ";
    }

    public boolean userLogin(String username, String password) {
        return Login.username != null && Login.username.equals(username) && Login.password.equals(password);
    }

    public String returnLoginStatus(boolean loginSuccess) {
        if (loginSuccess) {
            return "Welcome " + firstName + " " + lastName + " (" + username + "), great to see you!";
        } else {
            return "Incorrect username or password";
        }
    }
}
