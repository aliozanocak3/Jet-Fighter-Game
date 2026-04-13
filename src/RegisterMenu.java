import java.awt.Color;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class RegisterMenu {
	private static JFrame registerFrame;
	private static JLabel usernameLabel;
	private static JLabel passwordLabel;
	private static JTextField username;
	private static JPasswordField password;
	private static JButton signUpButton;
	private static JLabel message;
	
	
	
	public static void RegisterScreen() {
		registerFrame = new JFrame("Register");
		registerFrame.getContentPane().setBackground(Color.GRAY);
 		registerFrame.setSize(800, 600);
		registerFrame.setLayout(null);
		registerFrame.setLocationRelativeTo(null);
		registerFrame.setVisible(true);
		registerFrame.setResizable(false);
		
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
		signUpButton = new JButton("SIGN UP");
		signUpButton.setBounds(300, 270, 90, 40);
		
			
		message = new JLabel();
		message.setBounds(300, 330, 200, 40);
		registerFrame.add(message);
		
		registerFrame.add(usernameLabel);
		registerFrame.add(username);
		registerFrame.add(password);
		registerFrame.add(passwordLabel);
		registerFrame.add(signUpButton);
		
		
		
		signUpButton.addActionListener(new java.awt.event.ActionListener() {
			
			public void actionPerformed(java.awt.event.ActionEvent Event) {
				try {
					signUp();
				}
				catch (IOException e) {
					e.printStackTrace();
				}
			}
		});
	}
		
		
	
	
public static void signUp() throws IOException {
		
		String filename = "data.txt";
		
        PrintWriter database = new PrintWriter(new FileWriter(filename, true));
		        
        
		if((username.getText().equals(""))) {
			message.setText("Enter a username.");
		}
       
		else if(String.valueOf(password.getPassword()).equals("")) {
			message.setText("Enter password.");
		}
		
		else {
	        BufferedReader reader = new BufferedReader(new FileReader(filename));
	        boolean isUsed = false;
	        boolean isEmpty = true;
			String line;
			String userN = null;
            while ((line = reader.readLine()) != null) {
            	isEmpty = false;
               
                String[] components = line.split(" ");
            	for (String component : components) {
                    String[] keyValue = component.split(":");
                    if (keyValue.length == 2) {
                    	String key = keyValue[0];
                    	String value = keyValue[1];
                    	if (key.equals("username")) {
                    		userN = value;
                    	}
                    }
                }
            	
            
				if(username.getText().equals(userN)){
					message.setText("Username is used.");
					username.setText(null);
    				password.setText(null);
    				isUsed = true;			
    				break;
				}
            }
            if(isEmpty){ 
				database.printf("username:%s password:%s score:0\n",username.getText(),String.valueOf(password.getPassword()));
				message.setText("You registered successfully.");
				username.setText(null);
				password.setText(null);
			}
            else if(!(isUsed)) { 
            	database.printf("username:%s password:%s score:0\n",username.getText(),String.valueOf(password.getPassword()));
				message.setText("You registered successfully.");
				username.setText(null);
				password.setText(null);
            }
            
            reader.close();
		}
		database.close();
	}
	

}
