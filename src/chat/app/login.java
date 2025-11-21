package chat.app;

import javax.swing.JOptionPane;

public class login {
    private final Registration registration;

    public login(Registration registration) {
        this.registration = registration;
    }

    public void log() {
        JOptionPane.showMessageDialog(null, "Thank you for registering, Please log in");

        while (true) {
            String loginUsername = JOptionPane.showInputDialog("Enter Username");
            if (loginUsername == null) System.exit(0);

            String loginPassword = JOptionPane.showInputDialog("Enter Password");
            if (loginPassword == null) System.exit(0);

            if (checkUserDetails(loginUsername, loginPassword)) {
                JOptionPane.showMessageDialog(null, "Login successful! Welcome " + registration.name + " " + registration.surname);
                break;
            } else {
                JOptionPane.showMessageDialog(null, "Incorrect username or password. Please try again.");
            }
        }
    }

    public boolean checkUserDetails(String username, String password) {
        return username.equals(registration.userName) && password.equals(registration.password);
    }
}
