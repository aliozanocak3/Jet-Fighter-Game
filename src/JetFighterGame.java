
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.Timer;
public class JetFighterGame  extends JPanel implements KeyListener, ActionListener {
	
	private static final long serialVersionUID = -7317831876955579045L;
	private List<Bullet>bullets;
	private List<Bullet>enemyBullets;
	private List<Enemy>enemies;
	private LinkedList<EnemyHit>hitList;
	private List<Enemy>enemiesLine;
	private final HashSet<Integer> keyPressedSet = new HashSet<>();
	private static int currentLevel;	
	private int levelPer = 0;
	private int score = 0;
	private String userNamePlaying = LoginMenu.getUserNameRN();
	private boolean gameOver = false;
	private boolean youWin = false;
	private int enemyWidth = 80;
	private int enemyHeight = 80;
	private int enemySpeed = 3;
	private int enemyHealth = 2;
	private Image userImage;
	private Image enemyImage;
	private Image enemyLineImage;
	private Image bulletImage;
	private Image enemyBulletImage;
	private int backgroundY; 
	private JFrame frame;
	private Timer timer; 
	private Timer enemySpawnTimer; 
	private Timer enemySpawnTimer1; 
	private Timer levelTimer;
	private Timer percentageTimer;
	private Image expImage;
	private Image gameOverImage;
	private Image youWinImage;
	private ImageIcon playAgainImage;
	private ImageIcon highScoreImage;
	private Image scaledImage1;
	private Image scaledImage2;
	private Image backgroundImage;
	private Player player = new Player();
	private int enemyScore = (int) (5 *((float) (0.9*currentLevel)));
	
	public JetFighterGame() throws Exception {
	    setPreferredSize(new Dimension(1280, 720));
	    setFocusable(true);
	    addKeyListener(this);
	    setLayout(null);
	    
	    try {
	        
	        userImage = ImageIO.read(new File("user.png"));
	        enemyImage = ImageIO.read(new File("enemy.png"));
	        enemyLineImage = ImageIO.read(new File("enemyline.png"));	        
	        bulletImage = ImageIO.read(new File("bullet.png"));
	        backgroundImage = ImageIO.read(new File("background.png"));
	        enemyBulletImage = ImageIO.read(new File("enemybullet.png"));
	        youWinImage = ImageIO.read(new File("youWin.png"));       
	        playAgainImage = new ImageIcon("playIcon.png");
	        scaledImage1 = playAgainImage.getImage().getScaledInstance(150, 75, Image.SCALE_SMOOTH);
	        playAgainImage = new ImageIcon(scaledImage1);
	        highScoreImage = new ImageIcon("highscoreIcon.png");
	        scaledImage2 = highScoreImage.getImage().getScaledInstance(325, 75, Image.SCALE_SMOOTH);
	        highScoreImage = new ImageIcon(scaledImage2);
	        expImage = ImageIO.read(new File("exp.png"));
	        gameOverImage = ImageIO.read(new File("gameOverScreen.png"));
	    }
	    catch(Exception e) {
	        e.printStackTrace();
	    }
	    
	    backgroundY = 0; 
	    Rectangle playerRect = new Rectangle(player.getPlayerX(), player.getPlayerY(), player.getPlayerWidth(), player.getPlayerHeight());
	    player.setRectangle(playerRect);
	    player.setPlayerImage(userImage);
	    bullets = new ArrayList<>();
	    enemies = new ArrayList<>();
	    enemiesLine = new ArrayList<>();
	    hitList = new LinkedList<>();
	    enemyBullets = new ArrayList<>();	   
	    timer = new Timer(20, this);
	    timer.start();

	    spawnEnemies();
	    spawnEnemiesInLine();
	    levelUp();
	    levelPercentage();
	    
	    
	}
	public void startGame() throws Exception {
	    frame = new JFrame("JET FIGHTER GAME");
	    frame.getContentPane().add(this);
	    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	    frame.pack();
	    frame.setLocationRelativeTo(null);
	    frame.setVisible(true);
	    frame.setResizable(false);
	    setFrame(frame);
	}
	public void setFrame(JFrame myFrame) {
	    this.frame = myFrame;
	}

	public JFrame getFrame() {
	    return frame;
	}
	
	private void spawnEnemies() {
	    enemySpawnTimer = new Timer(1800, new ActionListener() {
	        public void actionPerformed(ActionEvent e) {
	            if (!gameOver) {
	                boolean intercepted = false;
	                int randomX = (int) (Math.random() * (getWidth() - enemyWidth));
	                Rectangle enemyRect = new Rectangle(randomX, -enemyHeight, enemyWidth, enemyHeight);
	                
	                for (Enemy tempEnemy : enemiesLine) {
	                    if (tempEnemy.getRectangle().intersects(enemyRect)) {
	                        intercepted = true;
	                        break;
	                    }
	                }	                
	                if (!intercepted) {
	                  	enemies.add(new Enemy(enemyImage, (enemyHealth*(currentLevel)) , enemyRect));

	                }
	            }
	        }
	    });
	    enemySpawnTimer.start();
	}
	private void spawnEnemiesInLine() {
	    enemySpawnTimer1 = new Timer(7000, new ActionListener() {
	        public void actionPerformed(ActionEvent e) {
	            if (!gameOver) {
	                int numberOfEnemiesInRow = 5;  
	                int spacingBetweenEnemies = (getWidth() - enemyWidth - 5) / (numberOfEnemiesInRow - 1);

	                for (int i = 0; i < numberOfEnemiesInRow; i++) {
	                    int xPosition = (getWidth() - enemyWidth) - (i * spacingBetweenEnemies);
	                    Rectangle enemyRect = new Rectangle(xPosition, -enemyHeight, enemyWidth - 10, enemyHeight - 10);
	                    enemiesLine.add(new Enemy(enemyLineImage, enemyHealth, enemyRect));
	                }
	            }
	        }
	    });

	    enemySpawnTimer1.start();
	}
	
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		  
		g.drawImage(backgroundImage, 0, backgroundY, null);
			
		g.drawImage(backgroundImage, 0, backgroundY-720, null);
		
		g.drawImage(player.getPlayerImage(), player.getPlayerX(), player.getPlayerY(), player.getPlayerWidth(), player.getPlayerHeight(), null);
		
		for(Bullet bullet : bullets) {
			g.drawImage(bullet.getBulletImage(), bullet.getRectangle().x, bullet.getRectangle().y, bullet.getRectangle().width, bullet.getRectangle().height, null);
		}
		
		
		for(Bullet bullet1 : enemyBullets) {
			g.drawImage(bullet1.getBulletImage(), bullet1.getRectangle().x, bullet1.getRectangle().y, bullet1.getRectangle().width, bullet1.getRectangle().height, null);
		}
		
		Iterator<EnemyHit> hitIterator = hitList.iterator();
		List<EnemyHit> animationsToRemove = new ArrayList<>();

		while (hitIterator.hasNext()) {
			EnemyHit hit = hitIterator.next();
		    g.drawImage(hit.getEnemyImage(), hit.getHitX(), hit.getHitY()-15, hit.getHitWidth()+30, hit.getHitHeight()+30, null);
		    animationsToRemove.add(hit);
		}

		
		hitList.removeAll(animationsToRemove);

		
		for(Enemy enemy : enemies) {
			g.drawImage(enemy.getEnemyImage(), enemy.getRectangle().x, enemy.getRectangle().y, enemy.getRectangle().width, enemy.getRectangle().height, null);			
		}
		for(Enemy enemy1 : enemiesLine) {
			g.drawImage(enemy1.getEnemyImage(), enemy1.getRectangle().x, enemy1.getRectangle().y, enemy1.getRectangle().width, enemy1.getRectangle().height, null);
		}
		
		
		g.setColor(Color.GREEN);
		g.setFont(new Font("Cooper Black", Font.PLAIN, 28));
		g.drawString("Username: "+userNamePlaying, 800, 50);
		
		g.setColor(Color.GREEN);
		g.setFont(new Font("Cooper Black", Font.PLAIN, 28));
		g.drawString("Level: "+currentLevel, 250, 50);
		
		g.setColor(Color.GREEN);
		g.setFont(new Font("Cooper Black", Font.PLAIN, 28));
		g.drawString("%"+levelPer, 400, 50);
		
		g.setColor(Color.CYAN);
		g.setFont(new Font("Cooper Black", Font.PLAIN, 28));
		g.drawString(""+getScore(), 615, 50);
		
		
		int healthBarWidth = 200; 
	    int healthBarHeight = 30; 
	    int healthBarX = 30; 
	    int healthBarY = 12; 
	    float health = player.getPlayerHealth(); 
	    float healthPercentage = health / 3.0f; 
	    int filledWidth = (int) (healthBarWidth * healthPercentage);
	    g.setColor(Color.gray);
	    g.fillRect(healthBarX, healthBarY, healthBarWidth, healthBarHeight);
	    Color healthColor = new Color(1.0f - healthPercentage, healthPercentage, 0.0f);
	    g.setColor(healthColor);
	    g.fillRect(healthBarX, healthBarY, filledWidth, healthBarHeight);
	    g.setColor(Color.BLACK);
	    g.drawRect(healthBarX, healthBarY, healthBarWidth, healthBarHeight);
		

		if(youWin) {
			g.drawImage(youWinImage, 0, 0, null);
			g.setColor(Color.WHITE);
			g.setFont(new Font("Cooper Black", Font.PLAIN, 28));
			g.drawString(""+userNamePlaying, 470, 50);
			g.setColor(Color.WHITE);
			g.setFont(new Font("Cooper Black", Font.PLAIN, 28));
			g.drawString(""+getScore(), 790, 50);
		}	
		else if(gameOver) {
			g.drawImage(gameOverImage, 0, 0, null);
			g.setColor(Color.WHITE);
			g.setFont(new Font("Cooper Black", Font.PLAIN, 28));
			g.drawString(""+userNamePlaying, 470, 50);
			g.setColor(Color.WHITE);
			g.setFont(new Font("Cooper Black", Font.PLAIN, 28));
			g.drawString(""+getScore(), 790, 50);
		}
		
	}
	@Override
	public void actionPerformed(ActionEvent e) {
		
		if(!gameOver) {
			backgroundY += 1;
			if (backgroundY >= 720) {
				backgroundY = 0;	
			}
		}					
		updateCharacterPosition();
		updateBulletPosition();
		updateEnemyPosition();
		checkCollision();
		checkCollision1();
		enemyBulletCreateLevel();
		updateEnemyBulletPosition();
		checkEnemyBulletCollision();
		try {
			checkGameOver();
		}
		catch (Exception e1) {
			e1.printStackTrace();
		}
					
		repaint();
	}
	private void updateCharacterPosition() {
	    int resultX = player.getPlayerX();
	    int resultY = player.getPlayerY();

	    if (isKeyPressed(KeyEvent.VK_UP)) {
	        resultY = Math.max(0, resultY - player.getPlayerSpeed());
	    }
	    else if (isKeyPressed(KeyEvent.VK_DOWN)) {
	    	resultY = Math.min(getHeight() - player.getPlayerHeight(), resultY + player.getPlayerSpeed());
	    }
	    else if (isKeyPressed(KeyEvent.VK_LEFT)) {
	        resultX = Math.max(0, resultX - player.getPlayerSpeed());
	    }
	    else if (isKeyPressed(KeyEvent.VK_RIGHT)) {
	        resultX = Math.min(getWidth() - player.getPlayerWidth(), resultX + player.getPlayerSpeed());
	    }

	    Rectangle playerRect = new Rectangle(resultX, resultY, player.getPlayerWidth(), player.getPlayerHeight());
	    player.setRectangle(playerRect);
	    player.setPlayerX(resultX);
	    player.setPlayerY(resultY);
	}

	private void updateEnemyBulletPosition() {
		Iterator<Bullet>bulletIterator2 = enemyBullets.iterator();
		while(bulletIterator2.hasNext()) {
			Bullet bullet2 = bulletIterator2.next();
			bullet2.getRectangle().y += 6;
			
			if(bullet2.getRectangle().y + bullet2.getRectangle().height > 730) {
				bulletIterator2.remove();
			}
		}
	}
		private void updateBulletPosition() {
			Iterator<Bullet>bulletIterator = bullets.iterator();
			while(bulletIterator.hasNext()) {
				Bullet bullet = bulletIterator.next();
				bullet.getRectangle().y -= 7;
				
				if(bullet.getRectangle().y + bullet.getRectangle().height < 0) {
					bulletIterator.remove();
				}
			}		
		}	
		private void updateEnemyPosition() {		
			Iterator<Enemy> enemyIterator1 = enemies.iterator();
			while(enemyIterator1.hasNext()) {
				Enemy enemyTemp = enemyIterator1.next();
				enemyTemp.getRectangle().y += enemySpeed;

				if (enemyTemp.getRectangle().y > getHeight()) {
					enemyIterator1.remove();
				}
			}
			Iterator<Enemy> enemyIterator2 = enemiesLine.iterator();
			while(enemyIterator2.hasNext()) {
				Enemy enemyTemp1 = enemyIterator2.next();
				enemyTemp1.getRectangle().y += enemySpeed;

				if (enemyTemp1.getRectangle().y > getHeight()) {
					enemyIterator2.remove();
				}
			}
	    
	
}
		private void checkCollision() {
			
			Iterator<Bullet> bulletIterator1 = bullets.iterator();
			while(bulletIterator1.hasNext()) {
				Bullet bullet = bulletIterator1.next();		
				Iterator<Enemy> enemyIterator3 = enemies.iterator();
				while(enemyIterator3.hasNext()) {
					Enemy enemy1 = enemyIterator3.next();
					if (bullet.getRectangle().intersects(enemy1.getRectangle())){
						hitList.add(new EnemyHit(expImage, bullet.getRectangle().width, bullet.getRectangle().height, bullet.getRectangle().x, bullet.getRectangle().y));
						enemy1.setDamaged(true);
						enemy1.takeDamage();
						bulletIterator1.remove();
						setScore(getScore() + enemyScore);
						if (enemy1.isDestroyed()) {
							enemyIterator3.remove();
							setScore(getScore() + enemyScore*2);
						}
					}
				}
			}

			for (Enemy enemy11 : enemies) {
				if (enemy11.getRectangle().intersects(player.getRectangle())) {
					if(!enemy11.isCollided()) {
						player.setPlayerHealth(player.getPlayerHealth() - 1);
			            player.setCollided(true);
					
						if(player.getPlayerHealth() <= 0) {
					    	gameOver = true;
					    	break;
					    }
						enemy11.setCollided(true);
					}

			    }
			}
		}
		
		private void checkCollision1() {
			Iterator<Bullet> bulletIterator = bullets.iterator();
			while(bulletIterator.hasNext()) {
				Bullet bullet = bulletIterator.next();
				
				Iterator<Enemy> enemyIterator = enemiesLine.iterator();
				while(enemyIterator.hasNext()) {
					Enemy enemy = enemyIterator.next();
					
					if (bullet.getRectangle().intersects(enemy.getRectangle())){
						hitList.add(new EnemyHit(expImage, bullet.getRectangle().width, bullet.getRectangle().height, bullet.getRectangle().x, bullet.getRectangle().y));
						enemy.setDamaged(true);
						enemy.takeDamage();
						bulletIterator.remove();
						setScore(getScore() + enemyScore);
						if (enemy.isDestroyed()) {
							enemyIterator.remove();
							setScore(getScore() + enemyScore*3);
						}
					}
				}
			}

			for (Enemy enemy1 : enemiesLine) {
			    if (enemy1.getRectangle().intersects(player.getRectangle())) {
			        if (!enemy1.isCollided()) {
			            player.setPlayerHealth(player.getPlayerHealth() - 1);
			            player.setCollided(true);
			           
			            if (player.getPlayerHealth() <= 0) {
			                gameOver = true;
			                break;
			            }
			            
			            enemy1.setCollided(true);
			        }
			    }
			}

		}
		private void checkEnemyBulletCollision() {		
			
			Iterator<Bullet> bulletIterator = enemyBullets.iterator();
			while(bulletIterator.hasNext()) {
				Bullet bullet = bulletIterator.next();
				if(bullet.getRectangle().intersects(player.getRectangle())) {
					
					player.setPlayerHealth(player.getPlayerHealth() - 1);
					player.setCollided(true);
					bulletIterator.remove();
					if (player.getPlayerHealth() <= 0) {
		                gameOver = true;
		                break;
		            }
				}
			}
}
		private void checkGameOver() throws Exception {
			
			if (gameOver) {
				JButton playGameOneMore = new JButton();
				playGameOneMore.setIcon(playAgainImage);
				playGameOneMore.setBounds(565, 320, 150, 75);
				add(playGameOneMore);
				playGameOneMore.addActionListener(new java.awt.event.ActionListener() {	
					public void actionPerformed(java.awt.event.ActionEvent Event) {
						try {
							
							getFrame().dispose();
							String levelStr = JOptionPane.showInputDialog("Enter Level(1-2-3)");
							JetFighterGame.setCurrentLevel(Integer.valueOf(levelStr));
							JetFighterGame playGame = new JetFighterGame();
	        			    playGame.startGame();
						}
						catch (Exception e) {
							e.printStackTrace();
						}
					}
				});
				JButton goHighScore = new JButton();
				goHighScore.setBounds(475, 425, 325, 75);
				goHighScore.setIcon(highScoreImage);
				add(goHighScore);
				goHighScore.addActionListener(new java.awt.event.ActionListener() {	
					public void actionPerformed(java.awt.event.ActionEvent Event) {
						try {
							
							getFrame().dispose();
							highScoreScreen screenHS;
		        			screenHS = new highScoreScreen();
		        			screenHS.showScreen();
						}
						catch (Exception e) {
							e.printStackTrace();
						}
					}
				});
				
				if (youWin) {
		            
		        }
					
				
				else if(gameOver) {
					
				}
				player.setPlayerImage(null);
				enemies.clear();
				enemiesLine.clear();
				
				bullets.clear();
				enemyBullets.clear();
				
				hitList.clear();
				
				String filename = "data.txt";
				String tempFile = "temp.txt"; 

				BufferedReader reader = new BufferedReader(new FileReader(filename));
				BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile));

				String line;
				String userN = null;
				String scoreFile = null;
				while ((line = reader.readLine()) != null) {
				    String[] components = line.split(" ");
				    for (String component : components) {
				        String[] keyValue = component.split(":");
				        String key = keyValue[0];
				        String value = keyValue[1];
				        if (key.equals("username")) {
				            userN = value;
				        } else if (key.equals("score")) {
				            scoreFile = value;
				        }
				    }
				    if (userN.equals(userNamePlaying) && Integer.valueOf(scoreFile) < score) {
				        line = line.replace("score:" + scoreFile, "score:" + String.valueOf(score)); 
				    }
				    writer.write(line + System.lineSeparator()); 
				}
				reader.close();
				writer.close();
				
				File originalFile = new File(filename);
				File temp = new File(tempFile);
				Files.copy(temp.toPath(), originalFile.toPath(), StandardCopyOption.REPLACE_EXISTING); 
				temp.delete();
				timer.stop();			
			}
			
		}
		private void enemyBulletCreateLevel() {
			if(currentLevel >= 1) {
				for(Enemy enemy : enemies) {
					if(enemy.isBulletE() == false) {
						Rectangle bulletRect2 = new Rectangle (enemy.getRectangle().x + enemy.getRectangle().width / 2 -5, enemy.getRectangle().y+20, 10, 30);
						enemyBullets.add(new Bullet(enemyBulletImage, bulletRect2));
						enemy.setBulletE(true);
					}
				}
			}
			if(currentLevel >= 1) {
				if(enemiesLine.size() != 0) {
					Random random = new Random();
					int randomNumber = random.nextInt(enemiesLine.size()-1);
					int i = randomNumber; 
					
					for(int j = 0; enemiesLine.size()>j; j+=2) {
						enemiesLine.get(randomNumber+1).setBulletE(true);
						if(enemiesLine.get(i).isBulletE() == false) {
							Rectangle bulletRect2 = new Rectangle (enemiesLine.get(i).getRectangle().x + enemiesLine.get(i).getRectangle().width / 2 -5, enemiesLine.get(i).getRectangle().y+20, 10, 30);
							enemyBullets.add(new Bullet(enemyBulletImage, bulletRect2));
							enemiesLine.get(i).setBulletE(true);
						}
						
					}
				}
			}
		}
		
		
		private boolean isKeyPressed(int keyCode) {
			return keyPressedSet.contains(keyCode);
		}	
		
		@Override
		public void keyPressed(KeyEvent e) {
			int keyCode = e.getKeyCode();
			keyPressedSet.add(keyCode);
			
			if (keyCode == KeyEvent.VK_SPACE) {
				Rectangle bulletRect = new Rectangle (player.getPlayerX() + player.getPlayerWidth() / 2 -5, player.getPlayerY(), 10, 30);
				bullets.add(new Bullet(bulletImage, bulletRect));
				
			}
			
		}

		@Override
		public void keyReleased(KeyEvent e) {
			int keyCode = e.getKeyCode();
			keyPressedSet.remove(keyCode);
		}	

		@Override
		public void keyTyped(KeyEvent e) {
			
		}
		public int getScore() {
			return score;
		}

		public void setScore(int score) {
			this.score = score;
		}
		
		public boolean isGameOver() {
			return gameOver;
		}

		public void setGameOver(boolean gameOver) {
			this.gameOver = gameOver;
		}
		private void levelPercentage() {
			percentageTimer = new Timer(1200, e->{
				levelPer+=1;
				if(currentLevel == 3 && levelPer == 100) {
					youWin = true;
					gameOver = true;
				}
			});
			percentageTimer.start();
		}
		private void levelUp() {
			levelTimer = new Timer(120000, e->{
				if(currentLevel < 3) {
					currentLevel++;
					enemyScore = (int) (5 *((float) (0.9*currentLevel)));
					levelPer = 0;
				}		
			});
			levelTimer.start();		
		}
		public static int getCurrentLevel() {
			return currentLevel;
		}

		public static void setCurrentLevel(int currentLevel) {
			JetFighterGame.currentLevel = currentLevel;
		}
		 
	
		
}

