package project;

import java.awt.Button;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BoxLayout;
import javax.swing.JFrame;

/*
 * Creates a loser's scenario at end of game
 * @author Keaton Hubbard
 * Date: December 2, 2020
 */

public class YouLose {
	JFrame frame = new JFrame("Loser");
	Button play;
	public YouLose(){

		BoxLayout boxLayout = new BoxLayout(frame.getContentPane(), BoxLayout.Y_AXIS); 
		
		Button play = new Button("You lost...to a mouse. Rematch?");
		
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
				new CatAndMouse();
			}
		});

	}
	
}