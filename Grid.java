

// To Grid with fill add a MouseListener
// in Grid Constructor, addMouseListener
// implement MouseListener
// implement the mouse events
// add a method to go from (x, y) location to coordinates of Grid containing (x, y)
// when mouse is pressed, flip the color of the grid containing the click

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Point;
import java.awt.event.*;
import java.awt.geom.Rectangle2D;

import javax.swing.JPanel;
import javax.swing.*;
import javax.swing.Timer;


public class Grid extends JPanel implements MouseListener, MouseMotionListener{

	private Square[][] grid;
	private int[][] gridData;
	//  Upper left corner
	//  .  Code assumes upper left is (0, 0)
	//  .  Could use this in an enhancement
	private int x = 0, y = 0;
	public int ROWS;
	public int COLUMNS;
	public final int SQUARE_WIDTH = 30;
	public final int SQUARE_HEIGHT = 30;
	public final int GRID_LINE_WIDTH = SQUARE_WIDTH/10;
	public int GRID_WIDTH;
	public int GRID_HEIGHT;
	public int CANVAS_WIDTH;
	public int CANVAS_HEIGHT;
	private boolean paused = false;
	private int centiseconds = 0;
	private JLabel text = new JLabel(Integer.toString(centiseconds));
	private Timer timer = new Timer(10, new ActionListener() {
		
		@Override
		public void actionPerformed(ActionEvent e) {
			centiseconds++;
			text.setText(Integer.toString((int) (centiseconds/100)) +"."+ Integer.toString(centiseconds%100));
			if (MinesweeperGame.gameOver || MinesweeperGame.gameWon) timer.stop();
		}
	});
	
	
	public Grid(Difficulty d)  {
		ROWS = d.getRows();
		COLUMNS = d.getColumns();
		gridData = d.getGridData();
		
		GRID_WIDTH = COLUMNS * SQUARE_WIDTH;
		GRID_HEIGHT = ROWS * SQUARE_HEIGHT;
		CANVAS_WIDTH = GRID_WIDTH + GRID_LINE_WIDTH+x;
		CANVAS_HEIGHT = GRID_HEIGHT + GRID_LINE_WIDTH+y+30;
		grid = new Square [COLUMNS][ROWS];
		for (int row = 0; row < ROWS; row++ ) {
			for (int column = 0; column < COLUMNS; column++) {
				grid [column] [row] = new Square (SQUARE_WIDTH *column + x, SQUARE_WIDTH, SQUARE_HEIGHT * row + y, SQUARE_HEIGHT, gridData[column][row]);
			}
		}
		this.setSize(CANVAS_WIDTH, CANVAS_HEIGHT);
		addMouseListener(this);
		addMouseMotionListener(this);
		this.setLayout(null);
		text.setBounds(GRID_WIDTH/2, GRID_HEIGHT+GRID_LINE_WIDTH+y+5, 100, 20);
		this.add(text);
	}
	
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		g.setColor(new Color(180, 180, 180));
		g.fillRect((int)(x), (int)(y), (int)(GRID_WIDTH), (int)(GRID_HEIGHT));

		// Draw the squares
		for (int i = 0; i < COLUMNS; i++) {
			for (int j = 0; j < ROWS; j++) {
				grid [i][j].draw(g);
			}
		}
		
		// Outline the squares
		// UGH - need to know too much!
		g.setColor(Color.BLACK);
		for (int row = 0; row <= ROWS; row++) {
			g.fillRect(x, y + (SQUARE_HEIGHT * row), GRID_WIDTH + GRID_LINE_WIDTH, GRID_LINE_WIDTH);
		}
		for (int col = 0; col <= COLUMNS; col++) {
			g.fillRect(x + SQUARE_WIDTH * col, y, GRID_LINE_WIDTH, GRID_HEIGHT+GRID_LINE_WIDTH);
		}
		
		
		
		
		printEndMessage(g);
	}

	public void setUpTimer() {
		
		text.setLocation(GRID_WIDTH/2, GRID_HEIGHT+GRID_LINE_WIDTH+5);
//		text.setLocation(50,100);
		
	}
	
	public void pauseTimer() {
		if ((!MinesweeperGame.gameOver) && (!MinesweeperGame.gameWon)) {
			timer.stop();
			this.getGraphics().setColor(Color.white);
			this.getGraphics().fillRect(0+x, 0+y, CANVAS_WIDTH, CANVAS_HEIGHT - 30);
			this.getGraphics().drawString("paused", CANVAS_WIDTH/2-25, CANVAS_HEIGHT/2);
			paused = true;
		}
	}
	
	public void startTimer() {
		if ((!MinesweeperGame.gameOver) && (!MinesweeperGame.gameWon)) {
			timer.start();
			repaint();
			paused = false;
		}
	}
	
	public void help() {
		if(!paused) {
			boolean revealed = false;
			for (int i = 0; i < COLUMNS; i++) {
				for (int j = 0; j < ROWS; j++) {
					Square thisSquare = grid[i][j];
					if (!revealed) {
						if (thisSquare.getValue() == 0 && !thisSquare.isClicked()) {
							revealed = !revealed;
							clicksOnBlank(i,j);
							return;
						}
					}
				}
			}
		}
	}
	
	public void checkGameWon() {
		int revealed = 0;
		int totalSquares = ROWS*COLUMNS;

		// check every square in the grid
		// count the number of revealed/clicked squares
		// checks if the number on unrevealed squares is the same as the bombCount
		for (int y = 0; y < ROWS; y++) {
			for (int x = 0; x < COLUMNS; x++) {
				Square square = grid[x][y];

				if (square.isClicked())
					revealed++;
			}
		}
		if (totalSquares - revealed == Difficulty.bombCount) {
			MinesweeperGame.gameWon = true;
		}
	}
	
	
	public void printEndMessage(Graphics g) {
		if ((MinesweeperGame.gameOver) || (MinesweeperGame.gameWon)) {
			g.setColor(Color.darkGray);
			g.fillRect(this.CANVAS_WIDTH/2-100, this.CANVAS_HEIGHT/2-50, 200, 100);
			g.setColor(Color.YELLOW);
			

			String msg = "You Died!";
			if (MinesweeperGame.gameWon)
				msg = "You Win!";
			g.drawString(msg, this.CANVAS_WIDTH/2-60, this.CANVAS_HEIGHT/2);
			int displayedTime = centiseconds + 1;
			g.drawString(Integer.toString((int)(displayedTime/100))+"."+Integer.toString(displayedTime%100), CANVAS_WIDTH/2-40, CANVAS_HEIGHT/2+35);
		}
	}
	
	// Grid upper left at Point p
	// Selection at (x, y)
	public Point clickToIndex(Point p, float x, float y, float width, float height) {
		Rectangle2D.Float r = new Rectangle2D.Float(x, y, width, height);
		if (!r.contains(p))
			return null;
		int clickX = (int) ((p.x - x) * grid.length / width);
		int clickY = (int) ((p.y - x) * grid[0].length / height);

		return new Point(clickY, clickX);
	}
	
	// Assumes Grid upper left at (., upperY) and lower left at (., lowerY)
	// Click at (., y) in the  
	public int selectInterval (int x, int leftX, int intervalWidth, int numberOfIntervals) {
		int interval = 0;
		
	
		// translate x from panel coordinates into grid coordinates
		x = x - leftX;
	
//		if (0 <= x && x <= intervalWidth * (numberOfIntervals))
			interval = x / intervalWidth;
		
		return interval;
	}
	
	public int xToColumn (int x, int leftX, int columnWidth, int numberOfColumns)
	{
		return (selectInterval (x, leftX, columnWidth, numberOfColumns));
	}
	
	public int yToRow (int y, int upperY, int rowHeight, int numberOfRows)
	{
		return selectInterval (y, upperY, rowHeight, numberOfRows);
	}

	@Override
	public void mouseClicked(MouseEvent arg0) {
		// TODO Auto-generated method stub
		// System.out.println ("mouseClicked");
	}


	@Override
	public void mouseEntered(MouseEvent arg0) {
		// TODO Auto-generated method stub
		// System.out.println ("mouseEntered");
	}


	@Override
	public void mouseExited(MouseEvent arg0) {
		// TODO Auto-generated method stub
		// System.out.println ("mouseExited");
	}
	boolean timerStarted = false;
	@Override
	public void mousePressed(MouseEvent e) {
		if ((!MinesweeperGame.gameOver) && (!MinesweeperGame.gameWon) && !paused) {
			int x = e.getX();
			int y = e.getY();
			int row = yToRow(y, 0, SQUARE_HEIGHT, ROWS);
			int column = xToColumn(x, 0, SQUARE_WIDTH, COLUMNS);
			
			if (row < ROWS) {
				if (e.getButton() == MouseEvent.BUTTON1) {
					clicksOnBlank(column, row);
				} else if (e.getButton() == MouseEvent.BUTTON3) {
						grid[column][row].mark();
				}
				checkGameWon();
				repaint();
			}
		}
	}

	private void clicksOnBlank(int column, int row) {
		Square s = grid[column][row];
		if (!s.isClicked()) {
			s.click();
			if (s.getValue()==0) {
			for (int i = -1; i < 2; i++) {
				for (int j = -1; j < 2; j++) {
					int newColumn = column + i;
					int newRow = row+j;
					if (newRow == row && newColumn == column) continue;
					if (newColumn == COLUMNS || newColumn == -1) continue;
					if (newRow == ROWS || newRow == -1) continue;
						
					if (!grid[newColumn][newRow].isClicked()) {
						clicksOnBlank(newColumn,newRow);
		}}}}}
		else {
			if ((s.getValue() != 0) && checkFlagCount(column, row)) revealNonFlagged(column,row);
		}
		
			
		
		if (!timerStarted) {
			timer.start();
			timerStarted = true;
		}
	}
	
	
	
	public boolean checkFlagCount(int column, int row) {
		int flagCount=0;
		for (int i = -1; i < 2; i++) {
			for (int j = -1; j < 2; j++) {
				int newColumn = column + i;
				int newRow = row+j;
				if (newRow == row && newColumn == column) continue;
				if (newColumn == COLUMNS || newColumn == -1) continue;
				if (newRow == ROWS || newRow == -1) continue;
				if (grid[newColumn][newRow].isMarked()) flagCount++;	
		}}
		return grid[column][row].getValue() == flagCount;
	}
	
	public void revealNonFlagged(int column, int row) {
		for (int i = -1; i < 2; i++) {
			for (int j = -1; j < 2; j++) {
				int newColumn = column + i;
				int newRow = row+j;
				if (newRow == row && newColumn == column) continue;
				if (newColumn == COLUMNS || newColumn == -1) continue;
				if (newRow == ROWS || newRow == -1) continue;
				
				if (!grid[newColumn][newRow].isClicked()) {
					if (grid[newColumn][newRow].getValue() == 0) {clicksOnBlank(newColumn,newRow);
					} else {
						grid[newColumn][newRow].click();
					}
				}
		}}
	}
	/*
	 * clicksOnBlank checks if it's unrevealed first
	 * if it was not clicked, click the original square, do the if value= 0 and remove the if value!=0
	 * if it was clicked, checkFlagCount, false -> do nothing
	 * true -> revealNonFlagged()
	 * (and keep timer part)
	 * 
	 * revealNonFlagged()= go through surrounding squares
	 * if was clicked -> nothing
	 * if wasn't clicked ->
	 * if value = 0 -> clicksOnBlank
	 * else -> .click()
	 * 
	 * */
	
	@Override
	public void mouseReleased(MouseEvent arg0) {
		// TODO Auto-generated method stub
		// System.out.println ("mouseReleased");
	}

	@Override
	public void mouseDragged(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	Square currentSquare = null;
	Square newSquare;
	@Override
	public void mouseMoved(MouseEvent e) {
		if ((!MinesweeperGame.gameOver) && (!MinesweeperGame.gameWon) && !paused) {
			int x = e.getX();
			int y = e.getY();
			int row = yToRow(y, 0, SQUARE_HEIGHT, ROWS);
			if (row >= ROWS) row = ROWS - 1;
			int column = xToColumn(x, 0, SQUARE_WIDTH, COLUMNS);
			if (column >= COLUMNS) column = COLUMNS - 1;
			newSquare = grid[column][row];
			newSquare.hover();
			checkForUnhovers(newSquare);
			repaint();
		}
		
	}
	
	private void checkForUnhovers(Square s) {
		// if undefined(?), currentSquare <- s
		// if defined, check if currentSquare == s
		// if not, currentSquare.unhover(), currentSquare <- s
		if (currentSquare == null) {
			currentSquare = s;
		} else if (currentSquare != s) {
			currentSquare.unhover();
			currentSquare = s;
		}
		
	}

}
