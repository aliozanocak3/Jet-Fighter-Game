
	import java.awt.BorderLayout;
	import java.awt.Dimension;

	import javax.swing.Icon;
	import javax.swing.ImageIcon;
	import javax.swing.JFrame;
	import javax.swing.JLabel;
	import javax.swing.JMenu;
	import javax.swing.JMenuBar;
	import javax.swing.JMenuItem;
	import javax.swing.JOptionPane;
	import javax.swing.JPanel;
	public class MainMenu {
		private static JMenu fileMenu;
		private static JMenuItem registerItem;
		private static JMenuItem loginItem; 
		private static JMenuItem gameItem;
		private static JMenuItem highscoreItem;
		private static JMenuItem exitItem;
		private static JMenu helpMenu;
		private static JMenuItem aboutItem;
		private static JMenuBar menuBar;
		private static JPanel myPanel1;
		private static Icon background;
		private static JLabel label;
		private static JFrame myFrame;
		private static int level;
		public static void myMenu() {
		      
	    fileMenu = new JMenu("File");
	    registerItem = new JMenuItem("Register");
	    loginItem = new JMenuItem("Login");
	    gameItem = new JMenuItem("Play Game");
	    highscoreItem = new JMenuItem("Scoretable");
	    exitItem = new JMenuItem("Exit");
	        fileMenu.add(registerItem);
	        fileMenu.add(loginItem);
	        fileMenu.add(gameItem);
	        fileMenu.add(highscoreItem);
	        fileMenu.add(exitItem);

	        
	        helpMenu = new JMenu("Help");
	        aboutItem = new JMenuItem("About"); 
	        helpMenu.add(aboutItem);

	        menuBar = new JMenuBar();
	        menuBar.add(fileMenu);
	        menuBar.add(helpMenu);
		}
		public static void checkMenu() {
			// File -> Quit
	        exitItem.addActionListener(new java.awt.event.ActionListener() {
	        	
	        	public void actionPerformed(java.awt.event.ActionEvent evt) {
	               System.exit(0);
	            }
	        });
	        
	        // File -> Register
	        registerItem.addActionListener(new java.awt.event.ActionListener() {
	        	
	        	public void actionPerformed(java.awt.event.ActionEvent evt) {
	        		RegisterMenu.RegisterScreen();
	        	}
	        });
	        loginItem.addActionListener(new java.awt.event.ActionListener() {
	        	
	        	public void actionPerformed(java.awt.event.ActionEvent evt) {
	        			LoginMenu.LoginScreen();
	        	
	   
	        		
	        	}
	        });
	        
	        // File -> Play Game
	        gameItem.addActionListener(new java.awt.event.ActionListener() {
	        	
	        	public void actionPerformed(java.awt.event.ActionEvent evt) {
	        		if(LoginMenu.isLoggedIn()) {
	        			
	        			myFrame.dispose();
	        			String levelStr = JOptionPane.showInputDialog("Enter Level(1-2-3)");
	        			level = Integer.valueOf(levelStr);
	        			JetFighterGame.setCurrentLevel(level);
	        			try {
	        			    JetFighterGame playGame = new JetFighterGame();
	        			    playGame.startGame();
	        			} catch (Exception e) {
	        			    e.printStackTrace();
	        			}
	        		}
	        		else {
	        	        JOptionPane.showMessageDialog(null, "You have to sign in before playing game", "InfoBox: ", JOptionPane.INFORMATION_MESSAGE);
	        	        LoginMenu.LoginScreen();
	        		}

	        		
	        	}
	        });
	        	
	        
	        // File -> High Scores
	        highscoreItem.addActionListener(new java.awt.event.ActionListener() {
	        	
	        	public void actionPerformed(java.awt.event.ActionEvent evt) {
	    				myFrame.dispose();
	        			highScoreScreen screenHS;
	        			screenHS = new highScoreScreen();
	        			screenHS.showScreen();
	        	}
	        });	
	        
	        
				
	        // Help -> About
	        aboutItem.addActionListener(new java.awt.event.ActionListener() {
	        	
	        	public void actionPerformed(java.awt.event.ActionEvent evt) {
	        		String about = "About Student\n"
	        				+ "Ali Ozan OCAK\n"
	        				+ "20210702037\n";
	            	JOptionPane.showMessageDialog(null, about, "Info", JOptionPane.INFORMATION_MESSAGE);
	            }
	        });
	}
	        	
	public static void main(String[] args) 
	{				
		myMenu();
		
		myPanel1 = new JPanel(new BorderLayout());
		myPanel1.setPreferredSize(new Dimension(1280, 720));
		myPanel1.add(menuBar, BorderLayout.NORTH);
		
		
		background = new ImageIcon("welcomeImage.png");
		label = new JLabel(background);
		myPanel1.add(label, BorderLayout.CENTER);		
		
		
		myFrame = new JFrame("Jet Fighter Game");
		myFrame.add(myPanel1);
		myFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		myFrame.setSize(1280, 720);
		myFrame.setLocationRelativeTo(null);
		myFrame.setVisible(true);
		myFrame.setResizable(false);    
		checkMenu();
	}
	public static JMenu getFileMenu() {
		return fileMenu;
	}

	public static void setFileMenu(JMenu fileMenu) {
		MainMenu.fileMenu = fileMenu;
	}

	public static JMenuItem getRegisterItem() {
		return registerItem;
	}

	public static void setRegisterItem(JMenuItem registerItem) {
		MainMenu.registerItem = registerItem;
	}
	public static JMenuItem getLoginItem() {
		return loginItem;
	}

	public static void setLoginItem(JMenuItem loginItem) {
		MainMenu.loginItem = loginItem;
	}

	public static JMenuItem getGameItem() {
		return gameItem;
	}

	public static void setGameItem(JMenuItem gameItem) {
		MainMenu.gameItem = gameItem;
	}

	public static JMenuItem getHighScoreItem() {
		return highscoreItem;
	}

	public static void setItemHighScore(JMenuItem highscoreItem) {
		MainMenu.highscoreItem = highscoreItem;
	}

	public static JMenuItem getExitItem() {
		return exitItem;
	}

	public static void setItemQuit(JMenuItem exitItem) {
		MainMenu.exitItem = exitItem;
	}

	

	public static JMenuItem getAboutItem() {
		return aboutItem;
	}



	public static JMenuBar getMenuBar() {
		return menuBar;
	}

	public static void setMenuBar(JMenuBar menuBar) {
		MainMenu.menuBar = menuBar;
	}


	public static JFrame getMyFrame() {
		return myFrame;
	}

	public static void setMyFrame(JFrame myFrame) {
		MainMenu.myFrame = myFrame;
	}	
	
}
	

	      
	    
	



