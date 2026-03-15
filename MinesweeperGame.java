

import java.awt.GridLayout;//e
import java.awt.Insets;
import java.awt.Window;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;

import javax.swing.*;
import javax.swing.JFrame;
import javax.swing.JPanel;


public class MinesweeperGame implements ActionListener{
	
	public static boolean gameOver = false;
	public static boolean gameWon = false;
	
	private JFrame window = new JFrame("minesweeper");
	
	static MinesweeperGame mg = new MinesweeperGame();
	public static void main(String[] args) {

		mg.setUpJMB();
		mg.setUpJFrame(new Grid(new Difficulty(18,14,40)));
	
	}
	
	public void setUpJMB() {
		window.setJMenuBar(MinesweeperMenuBar.setUpMenuBar());
	}
	
	public void help() {
		Grid g = (Grid) window.getContentPane().getComponent(0);
		g.help();
	}
	
	public void pause() {
		Grid g = (Grid) window.getContentPane().getComponent(0);
		g.pauseTimer();
	}
	
	public void unpause() {
		Grid g = (Grid) window.getContentPane().getComponent(0);
		g.startTimer();
	}
	
	public void setUpJFrame(Grid grid) {
		window.getContentPane().removeAll();
		MinesweeperGame.gameOver = false;
		MinesweeperGame.gameWon = false;
		
		window.getContentPane().add(grid);
			
		
		if (System.getProperty("os.name").indexOf("Windows") != -1) {
			if (System.getProperty("java.version").indexOf("1.8") != -1) {
				window.setSize(grid.CANVAS_WIDTH+18, grid.CANVAS_HEIGHT+47 + 23);
			} else {
				window.setSize(grid.CANVAS_WIDTH+18, grid.CANVAS_HEIGHT+47 + 23);
			}
		} else {
			window.setSize(grid.CANVAS_WIDTH, grid.CANVAS_HEIGHT + 47);
		}
//		System.out.println(System.getProperty("java.version"));
		window.setIconImage(new ImageIcon("flag.png").getImage());
		window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		window.setVisible(true);
		window.setResizable(false);
	}
	
	public boolean paused = false;
	@Override
	public void actionPerformed(ActionEvent e) {
		
		JMenuItem jmi = (JMenuItem) e.getSource();
		switch (jmi.getName()) {
			case "easy": mg.setUpJFrame(new Grid(new Difficulty(10,8,10)));
			break;
			case "medium": mg.setUpJFrame(new Grid(new Difficulty(18,14,40)));
			break;
			case "hard": mg.setUpJFrame(new Grid(new Difficulty(24,24,99)));
			break;
			case "help": mg.help();
			break;
			case "pause": if (!mg.paused) {
				mg.pause();
				jmi.setText("resume");
				jmi.setMnemonic(KeyEvent.VK_R);
				mg.paused = true;
			} else {
				mg.unpause();
				jmi.setText("pause");
				jmi.setMnemonic(KeyEvent.VK_P);
				mg.paused = false;
			}
		}
		
	}

}
