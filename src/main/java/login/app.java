package login;

import java.util.ResourceBundle;


public class app {
	public static String validate(String username, String password) {
		if("admin".equals(username) && "admin123".equals(password)) {
			return "Login successful";
		}
		return "Login failed";
	}
}
