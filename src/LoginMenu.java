import java.awt.Color;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
public class LoginMenu  {
	private static JFrame loginFrame;
	private static JLabel usernameLabel;
	private static JLabel passwordLabel;
	private static JTextField username;
	private static JPasswordField password;
	private static JButton signInButton;
	private static JLabel message;
	private static boolean isLoggedIn;
	private static String userNameRN;
	
	
	public static void LoginScreen() {
		
		loginFrame = new JFrame("Login");
		loginFrame.getContentPane().setBackground(Color.GRAY);
		loginFrame.setSize(800, 600);
		loginFrame.setLayout(null);
		loginFrame.setLocationRelativeTo(null);
		loginFrame.setVisible(true);
		loginFrame.setResizable(false);
		
		usernameLabel = new JLabel("Username: ");
        usernameLabel.setForeground(Color.WHITE);

		usernameLabel.setBounds(200, 150, 100, 40);
		
		passwordLabel = new JLabel("Password: ");
		passwordLabel.setForeground(Color.WHITE);
		passwordLabel.setBounds(200, 200, 100, 40);
		
		username = new JTextField();
		username.setBounds(300, 150, 200, 40); 		

		password = new JPasswordField();
		password.setBounds(300, 200, 200, 40);
		usernameLabel = new JLabel("USERNAME: ");
        usernameLabel.setForeground(Color.WHITE);

		usernameLabel.setBounds(200, 150, 100, 40);
		
		passwordLabel = new JLabel("PASSWORD: ");
		passwordLabel.setForeground(Color.WHITE);
		passwordLabel.setBounds(200, 200, 100, 40);
		
		username = new JTextField();
		username.setBounds(300, 150, 200, 40); 		

		password = new JPasswordField();
		password.setBounds(300, 200, 200, 40);
		
		signInButton = new JButton("SIGN IN");
		signInButton.setBounds(410, 270, 90, 40);
		
		message = new JLabel();
		message.setBounds(300, 330, 200, 40);
		loginFrame.add(message);
		
		loginFrame.add(usernameLabel);
		loginFrame.add(username);
		loginFrame.add(password);
		loginFrame.add(passwordLabel);
		loginFrame.add(signInButton);
		
		
		signInButton.addActionListener(new java.awt.event.ActionListener( ) {
			
			public void actionPerformed(java.awt.event.ActionEvent Event) {
				try {
					signIn();
				}
				catch (IOException e) {
					e.printStackTrace();
				}
			}
		});
	}	
		
		public static void signIn() throws IOException {
			
			String filename = "data.txt";
			if(  (username.getText().equals(""))) {
				message.setText("Enter a username.");
			}
			else if(String.valueOf(password.getPassword()).equals("")) {
				message.setText("Enter password.");
			}
			else {
				BufferedReader reader = new BufferedReader(new FileReader(filename));
				String line;
				String userN = null;
				String userP = null;
	            while ((line = reader.readLine()) != null) {
	            	String[] components = line.split(" ");
	            	for (String component : components) {
	                    String[] keyValue = component.split(":");
	                    String key = keyValue[0];
	                    String value = keyValue[1];
	                    if (key.equals("username")) {
	                    	userN = value;
	                    }
	                    else if(key.equals("password")) {
	                    	userP = value;
	                    }
	                }
					if(String.valueOf(password.getPassword()).equals(userP) && username.getText().equals(userN)) {
						message.setText("You logged in successfully.");
						isLoggedIn = true;
						userNameRN = userN;
						loginFrame.dispose();
						username.setText(null);
	    				password.setText(null);
	    				break;
					}
					else if(  !(username.getText().equals(userN))) {
						message.setText("No user found.");
					}
					
					else if( !(String.valueOf(password.getPassword()).equals(userP)) && username.getText().equals(userN)) {
						message.setText("You entered wrong password.");
					}
					else if(( !(String.valueOf(password.getPassword()).equals(userP)) || !(username.getText().equals(userN)))) {
						message.setText("Wrong Username or Password.");
					}
				}
	            reader.close();
			}
		}
		public static boolean isLoggedIn() {
			return isLoggedIn;
		}


		public static void setLoggedIn(boolean isLoggedIn) {
			LoginMenu.isLoggedIn = isLoggedIn;
		}
		
		public static String getUserNameRN() {
			return userNameRN;
		
	

		
	
		
	}

}
