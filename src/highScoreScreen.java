
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import javax.imageio.ImageIO;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.Timer;

public class highScoreScreen extends JPanel implements ActionListener {
	
	private static final long serialVersionUID = -5630417660450652349L;
	private static JFrame frame;
	private JPanel panel;
	private List<Enemy>highScoreEnemies;
	private List<Enemy>highScoreEnemiesLine;
	private int enemyWidth = 80;
	private int enemyHeight = 80;
	private Image backgroundImage;
	private Image highScoreImage;
	private Image highScoreEnemyImage;	
	private Image highScoreEnemyLineImage;
	private int backgroundY;
	private Timer timer;
	private static int level;
	private static boolean isLoggedIn = LoginMenu.isLoggedIn();

	public highScoreScreen() {
		setPreferredSize(new Dimension(1280, 720)); 
		try{ 
			highScoreEnemyImage = ImageIO.read(new File("enemy.png"));
			highScoreEnemyLineImage = ImageIO.read(new File("enemyline.png"));
			backgroundImage = ImageIO.read(new File("background.png"));
			highScoreImage = ImageIO.read(new File("highscoreBG.png"));
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		
		
		
		highScoreEnemies = new ArrayList<>();
		highScoreEnemiesLine = new ArrayList<>();
		
		
		timer = new Timer(20,this);
		timer.start();
		
		spawnEnemies(); 
		
	}
	
	
	public void showScreen() {
		frame = new JFrame("High Score");
		panel = new highScoreScreen();
		frame.getContentPane().add(panel);
		
		try {
			descendOrderData();
		}
		catch (IOException e) {
			e.printStackTrace();
		}
		
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
		frame.setLocationRelativeTo(null);
		frame.setVisible(true);
		frame.setResizable(false);
		
		MainMenu.myMenu();  
	    frame.setJMenuBar(MainMenu.getMenuBar());
	    checkMenuBarActions();
	    setFrame(frame); 
	}
	
	public static void checkMenuBarActions() {
		// File -> Quit
		MainMenu.getExitItem().addActionListener(new java.awt.event.ActionListener() {
        	
        	public void actionPerformed(java.awt.event.ActionEvent evt) {
               System.exit(0);
            }
        });
		// File -> Register
		MainMenu.getRegisterItem().addActionListener(new java.awt.event.ActionListener() {
        	
        	public void actionPerformed(java.awt.event.ActionEvent evt) {
        		RegisterMenu.RegisterScreen();
        	}
        });
		// File -> Login
		MainMenu.getLoginItem().addActionListener(new java.awt.event.ActionListener() {
        	
        	public void actionPerformed(java.awt.event.ActionEvent evt) {
        		LoginMenu.LoginScreen();
        	}
        });
        // File -> Play Game
		MainMenu.getGameItem().addActionListener(new java.awt.event.ActionListener() {
        	
        	public void actionPerformed(java.awt.event.ActionEvent evt) {
        		if(LoginMenu.isLoggedIn()) {
        			
        			MainMenu.getMyFrame().dispose();
    				getFrame().dispose();
    				
    				
    				
    				String levelStr = JOptionPane.showInputDialog("Enter Level(1-2-3)"); // level selection
        			level = Integer.valueOf(levelStr);
        			JetFighterGame.setCurrentLevel(level);
        			try {
        			    JetFighterGame playGame = new JetFighterGame();
        			    playGame.startGame();
        			}
        			catch (Exception e) {
        			    e.printStackTrace();
        			}
        		}
        		else{
        	        JOptionPane.showMessageDialog(null, "You have to sign in before playing game", "InfoBox: ", JOptionPane.INFORMATION_MESSAGE);
        	        RegisterMenu.RegisterScreen();       		
        		}
        	}
        	});
      		
        // Help -> About
        MainMenu.getAboutItem().addActionListener(new java.awt.event.ActionListener() {
        	
        	public void actionPerformed(java.awt.event.ActionEvent evt) {
        		String about = "About Developer\n"
        				+ "Ali Ozan Ocak\n"
        				+ "20210702037\n"
        				;
            	JOptionPane.showMessageDialog(null, about, "Info", JOptionPane.INFORMATION_MESSAGE);
            }
        });
	}
	
	private void descendOrderData() throws IOException {
		String filename = "data.txt";
		String tempFile = "temp.txt"; 
		List<String> lines = new ArrayList<>();
		try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
		    String line;
		    while ((line = reader.readLine()) != null) {
		        lines.add(line);
		    }
		}

		Collections.sort(lines, new Comparator<String>() {
		    public int compare(String line1, String line2) {
		        String[] components1 = line1.split(" ");
		        String[] components2 = line2.split(" ");
		        int score1 = 0;
		        int score2 = 0;
		        for (String component : components1) {
		            String[] keyValue = component.split(":");
		            if (keyValue[0].equals("score")) {
		                score1 = Integer.parseInt(keyValue[1]);
		                break;
		            }
		        }
		        for (String component : components2) {
		            String[] keyValue = component.split(":");
		            if (keyValue[0].equals("score")) {
		                score2 = Integer.parseInt(keyValue[1]);
		                break;
		            }
		        }
		        return Integer.compare(score2, score1); 
		    }
		});
		try (BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))) {
		    for (String line : lines) {
		        writer.write(line + System.lineSeparator());
		    }
		}		
		File originalFile = new File(filename);
		File temp = new File(tempFile);
		Files.copy(temp.toPath(), originalFile.toPath(), StandardCopyOption.REPLACE_EXISTING); 
		temp.delete();
	}
	
	private void spawnEnemies() {
        Rectangle enemyRect = new Rectangle(enemyWidth/2, 87, enemyWidth, enemyHeight);
        highScoreEnemies.add(new Enemy(highScoreEnemyImage, enemyRect));
        
        Rectangle enemyRect1 = new Rectangle(enemyWidth/2, 242, enemyWidth, enemyHeight);
        highScoreEnemiesLine.add(new Enemy(highScoreEnemyLineImage, enemyRect1));
       
        Rectangle enemyRect2 = new Rectangle(1200-enemyWidth/2, 87, enemyWidth, enemyHeight);
        highScoreEnemies.add(new Enemy(highScoreEnemyImage, enemyRect2));
        
        Rectangle enemyRect3 = new Rectangle((1200-enemyWidth/2), 242, enemyWidth, enemyHeight);
        highScoreEnemiesLine.add(new Enemy(highScoreEnemyLineImage, enemyRect3));
        
      
	}
	
	
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		
		g.drawImage(backgroundImage, 0, backgroundY, null);
		
		g.drawImage(backgroundImage, 0, backgroundY-720, null);
		
		g.drawImage(highScoreImage, 140, -20, null);
		
		for(Enemy enemy : highScoreEnemies) {
			g.drawImage(enemy.getEnemyImage(), enemy.getRectangle().x, enemy.getRectangle().y, enemy.getRectangle().width, enemy.getRectangle().height, null);
		}
		for(Enemy enemy1 : highScoreEnemiesLine) {
			g.drawImage(enemy1.getEnemyImage(), enemy1.getRectangle().x, enemy1.getRectangle().y, enemy1.getRectangle().width, enemy1.getRectangle().height, null);
		}
		
		
		try {
		String filename = "data.txt";
		BufferedReader reader = new BufferedReader(new FileReader(filename));

		int lineNum = 0;
		String line;
		String userN = null;
		String scoreFile = null;
		int i = 0;
		int yAx;
			while ((line = reader.readLine()) != null) {
				lineNum++;
				i+=100;
			    String[] components = line.split(" ");
			    for (String component : components) {
			        String[] keyValue = component.split(":");
			        String key = keyValue[0];
			        String value = keyValue[1];
			        if (key.equals("username")) {
			        	userN = value;
			        }
			        else if (key.equals("score")) {
			        	scoreFile = value;
			        }
			    }
			    yAx = 170+i;
			    if(yAx>720) {
			    	break;
			    }
			    if(lineNum == 1) {
			    	g.setColor(Color.YELLOW);
					g.setFont(new Font("Ravie", Font.PLAIN, 48));
					g.drawString(userN, 250, 260);
					
					g.setColor(Color.YELLOW);
					g.setFont(new Font("Snap ITC", Font.PLAIN, 48));
					g.drawString(scoreFile, 750, 260);
			    }
			    
			    else {
				    g.setColor(Color.WHITE);
					g.setFont(new Font("Ravie", Font.PLAIN, 32));
					g.drawString(userN, 250, yAx);
					
					g.setColor(Color.CYAN);
					g.setFont(new Font("Snap ITC", Font.PLAIN, 32));
					g.drawString(scoreFile, 750, yAx);
			    }
			   
			}
			
			reader.close();		
		} catch (IOException e) {
			e.printStackTrace();
		}
		

	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		
		backgroundY += 1;
		if (backgroundY >= 720) {
			backgroundY = 0;	
		}
		repaint();		
	}
	
	

	public static JFrame getFrame() {
		return frame;
	}

	public void setFrame(JFrame frame) {
		highScoreScreen.frame = frame;
	}
	
	public static int getLevel() {
		return level;
	}

	public static void setLevel(int level) {
		highScoreScreen.level = level;
	}

	public static boolean isLoggedIn() {
		return isLoggedIn;
	}

	public static void setLoggedIn(boolean isLoggedIn) {
		highScoreScreen.isLoggedIn = isLoggedIn;
	}
	
}