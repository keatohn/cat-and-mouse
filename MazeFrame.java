package project;
import java.awt.BorderLayout;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import javax.swing.*;

import project.Ocean.CompassDir;

/*
 * Creates a maze frame in Java FX
 * @author Keaton Hubbard
 * Date: November 20, 2020
 */

public class MazeFrame {

	JFrame frame = new JFrame("Maze");
	JPanel p = new JPanel(new BorderLayout());
	JPanel p2 = new JPanel(new BorderLayout());
	
	public MazeFrame(Ocean room){		

		final Maze maze = new Maze(room);

		p.add(maze, BorderLayout.CENTER);
		p.setFocusable(true);
		frame.add(p, BorderLayout.CENTER);				


		frame.addKeyListener(new KeyAdapter()
		{
			@SuppressWarnings("static-access")
			public void keyPressed(KeyEvent e){				
				int keyCode = e.getKeyCode();
				if(e.getKeyChar() == 'a' || keyCode == KeyEvent.VK_LEFT) {
					maze.catMove(CompassDir.West);
					maze.atEnd();
					maze.mouseMove();
					maze.atEnd();
				}
				if(e.getKeyChar() == 'd' || keyCode == KeyEvent.VK_RIGHT) {
					maze.catMove(CompassDir.East);
					maze.atEnd();
					maze.mouseMove();
					maze.atEnd();
				}
				if(e.getKeyChar() == 'w' || keyCode == KeyEvent.VK_UP) {
					maze.catMove(CompassDir.North);
					maze.atEnd();
					maze.mouseMove();
					maze.atEnd();
				}
				if(e.getKeyChar() == 's' || keyCode == KeyEvent.VK_DOWN) {
					maze.catMove(CompassDir.South);
					maze.atEnd();
					maze.mouseMove();
					maze.atEnd();
				}
				
			}
		});
		
		p.addKeyListener(new KeyAdapter()
		{
			@SuppressWarnings("static-access")
			public void keyPressed(KeyEvent e){				
				int keyCode = e.getKeyCode();
				if(e.getKeyChar() == 'a' || keyCode == KeyEvent.VK_LEFT) {
					maze.catMove(CompassDir.West);
					maze.atEnd();
					maze.mouseMove();
					maze.atEnd();
				}
				if(e.getKeyChar() == 'd' || keyCode == KeyEvent.VK_RIGHT) {
					maze.catMove(CompassDir.East);
					maze.atEnd();
					maze.mouseMove();
					maze.atEnd();
				}
				if(e.getKeyChar() == 'w' || keyCode == KeyEvent.VK_UP) {
					maze.catMove(CompassDir.North);
					maze.atEnd();
					maze.mouseMove();
					maze.atEnd();
				}
				if(e.getKeyChar() == 's' || keyCode == KeyEvent.VK_DOWN) {
					maze.catMove(CompassDir.South);
					maze.atEnd();
					maze.mouseMove();
					maze.atEnd();
				}
				
			}
		});	

		frame.setSize(500, 500);
		frame.setLocationRelativeTo(null);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setResizable(true);
		frame.setFocusable(true);
		frame.requestFocusInWindow();
		frame.setVisible(true);
	}

}