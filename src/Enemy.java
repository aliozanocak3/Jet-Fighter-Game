
	

import java.awt.Image;
import java.awt.Rectangle;

public class Enemy {
	private Image enemyImage;
	private int health;
	private Rectangle rectangle;
	private boolean collided = false; 
	private boolean isDamaged; 
	private boolean bulletE = false; 
	

	public boolean isDamaged() {
		return isDamaged;
	}

	public void setDamaged(boolean isDamaged) {
		this.isDamaged = isDamaged;
	}

	public Enemy(int health) {
		this.health = health;
	}
	
	public Enemy(Image enemyImage, Rectangle rectangle) {
		this.enemyImage = enemyImage;
		this.rectangle = rectangle;
	}
	
	public Enemy(Image enemyImage, int health, Rectangle rectangle) {
		this.enemyImage = enemyImage;
		this.health = health;
		this.rectangle = rectangle;
	}
	
	public void takeDamage() {
		health--;
	}
	
	public boolean isDestroyed() {
		return health <= 0;
	}
	

	public boolean isCollided () {
		return collided ;
	}

	public void setCollided (boolean collided ) {
		this.collided  = collided ;
	}

	public Rectangle getRectangle() {
		return rectangle;
	}

	public void setRectangle(Rectangle rectangle) {
		this.rectangle = rectangle;
	}
	public int getHealth() {
		return health;
	}

	public void setHealth(int health) {
		this.health = health;
	}


	public void setEnemyImage(Image enemyImage) {
		this.enemyImage = enemyImage;
	}


	public Image getEnemyImage() {
		return enemyImage;
	}

	public boolean isBulletE() {
		return bulletE;
	}

	public void setBulletE(boolean bulletE) {
		this.bulletE = bulletE;
	}

	
}