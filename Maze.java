package project;
import java.awt.*;

import javax.swing.*;

import project.GridPoint.GridType;
import project.Ocean.CompassDir;

import java.util.*;

/*
 * Creates a maze and updates it
 * @author Keaton Hubbard
 * Date: November 20, 2020
 */

public class Maze extends JPanel {

	public Ocean room;
	private int scale=1;
	private final static int GRID_SIZE = 10;
	public static boolean lightsOn;
	
	private static int catXPos = 0;
	private static int catYPos = 0;
	private static int mouseXPos = 9;
	private static int mouseYPos = 9;
	
	private static ArrayList<GridPoint> catOptions = new ArrayList<GridPoint>();
	private static ArrayList<CompassDir> mouseOptions = new ArrayList<CompassDir>();
	private static CompassDir mouseDirection;
	private static int cheeseFound;

	public Maze(Ocean room){
		this.room = room;
		resetGame();
	}
	
	// Reset game state for new games
	private void resetGame() {
		catXPos = 0;
		catYPos = 0;
		mouseXPos = 9;
		mouseYPos = 9;
		cheeseFound = 0;
		lightsOn = false;
		mouseDirection = CompassDir.West;
		catOptions.clear();
		mouseOptions.clear();
	}

	// Paints the maze in Java FX
	public void paint(Graphics g){
		super.paint(g);
		int n = 500/(scale+GRID_SIZE);
		
		if (lightsOn) {
			for(int column = 0; column < GRID_SIZE; column++){
				for( int row = 0; row < GRID_SIZE; row++){
					if(room.getGridPoint(row,column).getGridType() == GridType.Open){
						g.setColor(Color.white);
						g.fillRect(column*n, row*n, n, n);
					} else if(room.getGridPoint(row,column).getGridType() == GridType.Wall){
						g.setColor(Color.lightGray);
						g.fillRect(column*n, row*n, n, n);
					} else if(room.getGridPoint(row,column).getGridType() == GridType.Cat){
						g.setColor(Color.orange);
						g.fillRect(column*n, row*n, n, n);
					} else if(room.getGridPoint(row,column).getGridType() == GridType.Mouse){
						g.setColor(Color.red);
						g.fillRect(column*n, row*n, n, n);
					} else if(room.getGridPoint(row,column).getGridType() == GridType.Cheese){
						g.setColor(Color.yellow);
						g.fillRect(column*n, row*n, n, n);
					} else if(room.getGridPoint(row,column).getGridType() == GridType.Lightswitch){
						g.setColor(Color.blue);
						g.fillRect(column*n, row*n, n, n);
					}
				}
			}
		} else {
			ArrayList<Coordinate> lit = new ArrayList<Coordinate>();
			for (int column = -1; column < 2; column++) {
				for (int row = -1; row < 2; row++) {
					int placeX = catXPos+row;
					int placeY = catYPos+column;
					if (placeX < GRID_SIZE && placeY < GRID_SIZE) {
						lit.add(new Coordinate(placeX, placeY));
					}
				}
			}
			for(int column = 0; column < GRID_SIZE; column++){
				for( int row = 0; row < GRID_SIZE; row++){
					if (lit.contains(new Coordinate(row, column))) {
						if(room.getGridPoint(row,column).getGridType() == GridType.Open){
							g.setColor(Color.white);
							g.fillRect(column*n, row*n, n, n);
						} else if(room.getGridPoint(row,column).getGridType() == GridType.Wall){
							g.setColor(Color.lightGray);
							g.fillRect(column*n, row*n, n, n);
						} else if(room.getGridPoint(row,column).getGridType() == GridType.Cat){
							g.setColor(Color.orange);
							g.fillRect(column*n, row*n, n, n);
						} else if(room.getGridPoint(row,column).getGridType() == GridType.Mouse){
							g.setColor(Color.red);
							g.fillRect(column*n, row*n, n, n);
						} else if(room.getGridPoint(row,column).getGridType() == GridType.Cheese){
							g.setColor(Color.yellow);
							g.fillRect(column*n, row*n, n, n);
						} else if(room.getGridPoint(row,column).getGridType() == GridType.Lightswitch){
							g.setColor(Color.blue);
							g.fillRect(column*n, row*n, n, n);
						}
					} else {
						g.setColor(Color.black);
						g.fillRect(column*n, row*n, n, n);
					}
				}
			}
		}
	}
	
	public void turnLightsOn() {
		lightsOn = true;
	}
	
	public void turnLightsOff() {
		lightsOn = false;
	}
	
	public static Coordinate getCatPos() {
		return new Coordinate(catXPos, catYPos);
	}
	
	public static Coordinate getMousePos() {
		return new Coordinate(mouseXPos, mouseYPos);
	}

	public GridPoint get(int x, int y){
		return room.getGridPoint(x, y);
	}
	
	public void set(int x, int y, GridType gridType){
		room.changeGridPoint(x, y, gridType);
		repaint();
	}
	
	// Moves the cat
	public void catMove(CompassDir dir) {
		
		turnLightsOff();
		
		choice(room.getGridPoint(catXPos, catYPos), "cat");
		
		int newCatXPos = catXPos;
		int newCatYPos = catYPos;
		if (dir == CompassDir.North) {
			newCatXPos--;
		} else if (dir == CompassDir.East) {
			newCatYPos++;
		} else if (dir == CompassDir.South) {
			newCatXPos++;
		} else {
			newCatYPos--;
		}
		if (!(newCatXPos >= 0 && newCatXPos <= 9 && newCatYPos >= 0 && newCatYPos <= 9) ||
				!(catOptions.contains(room.getGridPoint(newCatXPos, newCatYPos)))) {
			return;
		}
		
		if (room.getGridPoint(newCatXPos, newCatYPos).getGridType() == (GridType.Lightswitch)) {
			turnLightsOn();
			set(newCatXPos, newCatYPos, GridType.Open);
			return;
		}
		
		room.changeGridPoint(catXPos, catYPos, GridType.Open);
		
		catXPos = newCatXPos;
		catYPos = newCatYPos;
		
		set(catXPos, catYPos, GridType.Cat);
		
	}
	
	// Moves the mouse
	public void mouseMove() {
		
		choice(room.getGridPoint(mouseXPos, mouseYPos), "mouse");
		mouseLogic();
		
		int newMouseXPos = mouseXPos;
		int newMouseYPos = mouseYPos;
		if (mouseDirection == CompassDir.North) {
			newMouseXPos--;
		} else if (mouseDirection == CompassDir.East) {
			newMouseYPos++;
		} else if (mouseDirection == CompassDir.South) {
			newMouseXPos++;
		} else {
			newMouseYPos--;
		}
		if (!(newMouseXPos >= 0 && newMouseXPos <= 9 && newMouseYPos >= 0 && newMouseYPos <= 9) ||
				!(mouseOptions.contains(mouseDirection))) {
			return;
		}
		
		if (room.getGridPoint(newMouseXPos, newMouseYPos).getGridType() == (GridType.Cheese)) {
			cheeseFound++;
		} else if (room.getGridPoint(newMouseXPos, newMouseYPos).getGridType() == (GridType.Cat)) {
			return;
		}
		
		room.changeGridPoint(mouseXPos, mouseYPos, GridType.Open);
		
		mouseXPos = newMouseXPos;
		mouseYPos = newMouseYPos;
		
		set(mouseXPos, mouseYPos, GridType.Mouse);
		
	}
	
	// Gathers valid options for the animal in the maze
	private void choice(GridPoint currentPosition, String animal) {
		
		catOptions.clear();
		mouseOptions.clear();
		for (CompassDir dir: CompassDir.values()) {
			GridPoint gp = room.visitableNeighborTo(currentPosition, dir);
					if (animal.equals("cat") && gp != null && gp.getGridType() != GridType.Cheese) {
					catOptions.add(gp);
		} else if (animal.equals("mouse") && gp != null && gp.getGridType() != GridType.Lightswitch) {
					mouseOptions.add(dir);
		}
		}
			
	}
	
	// Mouse decides which direction to go
	private void mouseLogic() {
		
		CompassDir backwards = oppositeDirection();
		if (mouseOptions.contains(backwards) && mouseOptions.size() > 1) {
			mouseOptions.remove(backwards);
		}
		Random r = new Random();
		mouseDirection = mouseOptions.get(r.nextInt(mouseOptions.size()));

	}
	
	// Returns opposite direction from where thing is headed
	private static CompassDir oppositeDirection() {
		
		CompassDir opposite;
		if (mouseDirection == CompassDir.North) {
			opposite = CompassDir.South;
		} else if (mouseDirection == CompassDir.East) {
			opposite = CompassDir.West;
		} else if (mouseDirection == CompassDir.South) {
			opposite = CompassDir.North;
		} else {
			opposite = CompassDir.East;
		}
		
		return opposite;
		
	}
	
	// Checks if game is over
	public void atEnd() {
		
		if (catXPos == mouseXPos && catYPos == mouseYPos) {
			new YouWin();
		} else if (cheeseFound == 1) {
			new YouLose();
		}
		
	}
	
}