package project;

import java.awt.event.ActionListener;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

/*
 * Creates a menu in Java FX
 * @author Keaton Hubbard
 * Date: November 19, 2020
 */

public class Menu {

	JFrame frame = new JFrame("Maze");

	public Menu(Ocean room){

		BoxLayout boxLayout = new BoxLayout(frame.getContentPane(), BoxLayout.Y_AXIS); 

		Button play = new Button("Start");
		play.setFont(new Font("Verdana", Font.BOLD, 32));
		frame.add(play); 
		frame.setLayout(boxLayout);
		frame.setSize(500,500);
		frame.setLocationRelativeTo(null);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setResizable(false);
		frame.setVisible(true);

		play.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{	
				frame.dispose();
				new MazeFrame(room);
			}
		});
			
		}

	public static void main (String[] args) {
		new CatAndMouse();
	}	

}