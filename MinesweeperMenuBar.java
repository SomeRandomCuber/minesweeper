
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;

import javax.swing.*;

public class MinesweeperMenuBar {
	private static JMenuBar menuBar = new JMenuBar();
	private static JMenu selectDifficulty, options;
	private static JMenuItem easy, medium, hard;
	private static JMenuItem close, help, enableHelp, pause;
	
	public static JMenuBar setUpMenuBar() {
		selectDifficulty = new JMenu("Start a new game");
		selectDifficulty.setMnemonic(KeyEvent.VK_S);
		menuBar.add(selectDifficulty);
		
		easy = new JMenuItem("easy(10x8)", KeyEvent.VK_E);
		easy.setName("easy");
		easy.addActionListener(new MinesweeperGame());
		easy.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_1, ActionEvent.CTRL_MASK));
		selectDifficulty.add(easy);
		
		medium = new JMenuItem("medium(18x14)", KeyEvent.VK_M);
		medium.setName("medium");
		medium.addActionListener(new MinesweeperGame());
		medium.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_2, ActionEvent.CTRL_MASK));
		selectDifficulty.add(medium);
		
		hard = new JMenuItem("hard(24x20)", KeyEvent.VK_H);
		hard.setName("hard");
		hard.addActionListener(new MinesweeperGame());
		hard.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_3, ActionEvent.CTRL_MASK));
		selectDifficulty.add(hard);
		
		options = new JMenu("options");
		options.setMnemonic(KeyEvent.VK_O);
		menuBar.add(options);
		
		close = new JMenuItem("close", KeyEvent.VK_C);
		close.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_W, ActionEvent.CTRL_MASK));
		close.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				System.exit(1);
				
			}
			
		});
		options.add(close);
		
		help = new JMenuItem("help", KeyEvent.VK_P);
		help.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_H, ActionEvent.CTRL_MASK));
		help.setName("help");
		help.setEnabled(false);
		help.addActionListener(new MinesweeperGame());
		options.add(help);
		
		enableHelp = new JMenuItem("toggle Help", KeyEvent.VK_T);
		enableHelp.setName("enablename");
		enableHelp.addActionListener(new ActionListener() {
			
			public void actionPerformed(ActionEvent e) {
				if (!help.isEnabled()) help.setEnabled(true); else help.setEnabled(false);
			}
		});
		options.add(enableHelp);
		
		pause = new JMenuItem("pause", KeyEvent.VK_P);
		pause.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_SPACE, 0));
		pause.setName("pause");
		pause.addActionListener(new MinesweeperGame());
		options.add(pause);
		
		return menuBar;
	}
	
	public static JMenuItem getHelp() {
		return help;
	}
	
}
