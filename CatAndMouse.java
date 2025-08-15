package project;
import javax.swing.JPanel;

/*
 * Starts the Cat and Mouse game
 * @author Keaton Hubbard
 * Date: November 11, 2020
 */

public class CatAndMouse extends JPanel {
	
	private Ocean room;
	private Menu menu;

	public CatAndMouse() {
		room = new Ocean("");
		menu = new Menu(room);
	}
	
	public static void main(String[] args) {
		new CatAndMouse();
	}
	
}