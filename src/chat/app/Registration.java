package chat.app;

import javax.swing.JOptionPane;

public class Registration {

    String name;
    String surname;
    String userName;
    String password;
    String cellPhoneNumber;

    public void userInput() {
        JOptionPane.showMessageDialog(null, "Welcome to the chat, Please Register");

        name = JOptionPane.showInputDialog("Please enter your name");
        if (name == null) System.exit(0);

        surname = JOptionPane.showInputDialog("Please enter your surname");
        if (surname == null) System.exit(0);

        do {
            userName = JOptionPane.showInputDialog("Please enter your username (must contain '_' and <= 5 chars)");
            if (userName == null) System.exit(0);
        } while (!checkUsername(userName));

        do {
            password = JOptionPane.showInputDialog("Please enter your password (min 8 chars, 1 uppercase, 1 digit, 1 special)");
            if (password == null) System.exit(0);
        } while (!checkPassword(password));

        do {
            cellPhoneNumber = JOptionPane.showInputDialog("Please enter your cell phone number (international format +27XXXXXXXXX)");
            if (cellPhoneNumber == null) System.exit(0);
        } while (!checkPhoneNumber(cellPhoneNumber));

        login logged = new login(this);
        logged.log();
    }

    public boolean checkUsername(String username) {
        if (username.contains("_") && username.length() <= 5) {
            JOptionPane.showMessageDialog(null, "Username is successfully captured");
            return true;
        } else {
            JOptionPane.showMessageDialog(null, "Incorrect format of username (must contain '_' and be <= 5 chars)");
            return false;
        }
    }

    public boolean checkPassword(String password) {
        boolean hasMinlength = password.length() >= 8;
        boolean hasUppercase = password.matches(".*[A-Z].*");
        boolean hasDigit = password.matches(".*\\d.*");
        boolean hasSpecialCharacters = password.matches(".*[!@#$%^&*()_\\-].*");

        if (hasMinlength && hasUppercase && hasDigit && hasSpecialCharacters) {
            JOptionPane.showMessageDialog(null, "Password is successfully captured");
            return true;
        } else {
            StringBuilder sb = new StringBuilder("Your password didn't meet the following conditions:\n");
            if (!hasMinlength) sb.append("- At least 8 characters\n");
            if (!hasUppercase) sb.append("- At least one uppercase letter\n");
            if (!hasDigit) sb.append("- At least one digit\n");
            if (!hasSpecialCharacters) sb.append("- At least one special character (!@#$%^&*()_-)\n");
            JOptionPane.showMessageDialog(null, sb.toString());
            return false;
        }
    }

    public boolean checkPhoneNumber(String phoneNumber) {
        phoneNumber = phoneNumber.trim();
        boolean hasValidDigits = phoneNumber.matches("^\\+27\\d{9}$");
        if (hasValidDigits) {
            JOptionPane.showMessageDialog(null, "Phone number successfully captured");
            return true;
        } else {
            JOptionPane.showMessageDialog(null, "Cell phone number incorrectly formatted or does not contain international code (+27...)");
            return false;
        }
    }
}
