
import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.*;

import javax.swing.ImageIcon;
import javax.swing.*;

public class Square {
	private int x, width;
	private int y, height;
	private int value;
	private final Color START_COLOR = Color.GRAY;
	private Color valueColor, currentColor = Color.GRAY, previousColor;
	private boolean clicked = false;
	private boolean marked = false;
	private boolean hovered = false;
	private boolean doubleClicked = false;

	public Square (int x, int width, int y, int height, int value) {
		this.x = x;
		this.width = width;
		this.y = y;
		this.height = height;
		this.value = value;
		assignValueColor();
	}
	
	public void click() {
		if (!clicked) {
		if (!this.marked) {
			this.unhover();
			if (this.value == 9) {
				
				MinesweeperGame.gameOver = true;
			}
			if (currentColor == START_COLOR) {
				this.currentColor = valueColor;
				clicked = true;
		}}}
	}
	
	public void mark() {
		if (!this.clicked) marked = !marked;
	}
	
	public void hover() {
		hovered = true;
	}
	
	public void unhover() {
		hovered = false;
	}
	
	public void setDoubleClick(boolean dc) {
		doubleClicked = dc;
	}
	public boolean isClicked() {
		return clicked;
	}

	public boolean isMarked() {
		return marked;
	}
	
	public boolean isHovered() {
		return hovered;
	}
	
	public boolean isDoubleClicked() {
		return doubleClicked;
	}
	
	public boolean isMine() {
		return (value == 9);
	}
	
	public int getValue() {
		return this.value;
	}
	
	public void draw (Graphics g) {
		if (!hovered) {
			g.setColor(this.currentColor);
		} else {
			g.setColor(new Color(0,255,0,50));
		}
		g.fillRect(x, y, width, height);
		if (clicked){
			bombNumber(g);
		}
		if (marked) {
			g.drawImage(new ImageIcon("flag.png").getImage(), x, y, width, height, null);
		}
	}
	
	private void assignValueColor() {
		if (value == 9) {
			valueColor = Color.red;
		} else {
			valueColor = Color.white;
		}
	}
	
	public void bombNumber(Graphics g) {
		
		if (value != 9 && value != 0) {
			g.setColor(Color.black);
			float size = (float) height*3/5;
			g.setFont(g.getFont().deriveFont(size));
		    g.drawString(Integer.toString(value), (int) (x+size/2 + 3), (int)(y+size + 5));
		}
	}

}
