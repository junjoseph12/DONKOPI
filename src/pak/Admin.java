package pak;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;

public class Admin extends JFrame {

	public static final String Admin_PASSWORD = "123";

	public boolean Admin() {

		JPasswordField passwordField = new JPasswordField();
        Object[] message = { "Enter password: (Exit if not an admin) ", passwordField };
        int option = JOptionPane.showConfirmDialog(null, message, "Admin Login", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if(option == JOptionPane.OK_OPTION) {
            String inputPassword = new String(passwordField.getPassword());

            if(inputPassword.equals(Admin_PASSWORD)) {
            	  return true;
          }else {
        	  JOptionPane.showMessageDialog(null, "Invalid Password");
          }

	  }
        return false;

   }
}
