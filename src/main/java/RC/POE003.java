/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package RC;
import javax.swing.JOptionPane;

public class POE003{
    public static void main(String[] args) {
        
        // Login and Message classes creation
        Login log = new Login();
        Message mes = new Message();

        // Ask if user wants test data
        int testDataChoice = JOptionPane.showConfirmDialog(null, 
            "Load test data first?", "Test Data", JOptionPane.YES_NO_OPTION);
        if (testDataChoice == JOptionPane.YES_OPTION) {
            mes.populateTestData();
        }

        // Registration
        String name = JOptionPane.showInputDialog("Enter your name: ");
        String surname = JOptionPane.showInputDialog("Enter your surname: ");
        String username = JOptionPane.showInputDialog("Enter username (must have _ and <= 5 chars): ");
        String password = JOptionPane.showInputDialog("Enter password: ");
        String cellNumber = JOptionPane.showInputDialog("Enter cell number (must start with +27): ");

        String registrationStatus = log.userRegistration(name, surname, username, password, cellNumber);
        JOptionPane.showMessageDialog(null, registrationStatus);

        if (registrationStatus.equals("Successful Registration ")) {
            // Login
            String newUsername = JOptionPane.showInputDialog("Enter registered username: ");
            String newPassword = JOptionPane.showInputDialog("Enter your password: ");

            boolean success = log.userLogin(newUsername, newPassword);
            JOptionPane.showMessageDialog(null, log.returnLoginStatus(success));

            if (success) {
                JOptionPane.showMessageDialog(null, "Welcome back " + name + " " + surname);

                // The Menu
                int option;
                do {
                    String menu = "=== CHAT APP MENU ===\n"
                            + "1) Send a message\n"
                            + "2) Load Test Data\n" 
                            + "3) View Full Report\n"
                            + "4) Quit";
                    option = Integer.parseInt(JOptionPane.showInputDialog(menu));

                    switch (option) {
                        case 1 -> mes.sendMessages();
                        case 2 -> mes.populateTestData();
                        case 3 -> mes.displayFullReport();
                        case 4 -> JOptionPane.showMessageDialog(null, "Goodbye!");
                        default -> JOptionPane.showMessageDialog(null, "Invalid option!");
                    }
                } while (option != 4);
            }
        }
    }
}

