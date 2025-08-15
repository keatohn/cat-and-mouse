package project;

import project.GridPoint.GridType;

/*
 * Creates an ocean
 * @author Keaton Hubbard
 * Date: October 8, 2020
 */

public class Ocean {
	
	private GridPoint[][] grid;
	private GridPoint startingPosition;
	private static final int DEFAULT_GRID_SIZE = 10;
	
	public enum CompassDir{
		
		North(-1,0,"North"), East(0,1,"East"), South(1,0,"South"), West(0,-1,"West");
		
		final int offsetX;
		final int offsetY;
		String name;
		CompassDir(int x, int y, String str){
			offsetX = x;
			offsetY = y;
			name = str;
		}
		
	}
	
	public Ocean (String filename) {
		
		grid = new GridPoint[DEFAULT_GRID_SIZE][DEFAULT_GRID_SIZE];
		
		// Initializes each grid point to open
		for (int row = 0; row < DEFAULT_GRID_SIZE; row++) {
			for (int column = 0; column < DEFAULT_GRID_SIZE; column++) {
				grid[row][column] = new GridPoint(new Coordinate(row, column), GridType.Open);
			}
		}
		
		int random = (int) (Math.random()* 2);
		if (random == 1) {
			createRoom1();
		} else {
			createRoom2();
		}
		
	}
	
	private void createRoom1() {
		
		grid[0][0] = new GridPoint(new Coordinate(0,0), GridType.Cat);
		
		grid[9][9] = new GridPoint(new Coordinate(9,9), GridType.Mouse);
		
		grid[1][0] = new GridPoint(new Coordinate(1,0), GridType.Wall);
		grid[1][1] = new GridPoint(new Coordinate(1,1), GridType.Wall);
		grid[1][3] = new GridPoint(new Coordinate(1,3), GridType.Wall);
		grid[1][4] = new GridPoint(new Coordinate(1,4), GridType.Wall);
		grid[1][5] = new GridPoint(new Coordinate(1,5), GridType.Wall);
		grid[1][7] = new GridPoint(new Coordinate(1,7), GridType.Wall);
		grid[1][9] = new GridPoint(new Coordinate(1,9), GridType.Wall);
		grid[2][5] = new GridPoint(new Coordinate(2,5), GridType.Wall);
		grid[2][7] = new GridPoint(new Coordinate(2,7), GridType.Wall);
		grid[2][8] = new GridPoint(new Coordinate(2,8), GridType.Wall);
		grid[2][9] = new GridPoint(new Coordinate(2,9), GridType.Wall);
		grid[3][1] = new GridPoint(new Coordinate(3,1), GridType.Wall);
		grid[3][2] = new GridPoint(new Coordinate(3,2), GridType.Wall);
		grid[3][3] = new GridPoint(new Coordinate(3,3), GridType.Wall);
		grid[3][5] = new GridPoint(new Coordinate(3,5), GridType.Wall);
		grid[4][1] = new GridPoint(new Coordinate(4,1), GridType.Wall);
		grid[4][7] = new GridPoint(new Coordinate(4,7), GridType.Wall);
		grid[4][8] = new GridPoint(new Coordinate(4,8), GridType.Wall);
		grid[5][1] = new GridPoint(new Coordinate(5,1), GridType.Wall);
		grid[5][2] = new GridPoint(new Coordinate(5,2), GridType.Wall);
		grid[5][4] = new GridPoint(new Coordinate(5,4), GridType.Wall);
		grid[5][8] = new GridPoint(new Coordinate(5,8), GridType.Wall);
		grid[6][4] = new GridPoint(new Coordinate(6,4), GridType.Wall);
		grid[6][5] = new GridPoint(new Coordinate(6,5), GridType.Wall);
		grid[6][6] = new GridPoint(new Coordinate(6,6), GridType.Wall);
		grid[6][8] = new GridPoint(new Coordinate(6,8), GridType.Wall);
		grid[7][1] = new GridPoint(new Coordinate(7,1), GridType.Wall);
		grid[7][2] = new GridPoint(new Coordinate(7,2), GridType.Wall);
		grid[7][3] = new GridPoint(new Coordinate(7,3), GridType.Wall);
		grid[7][6] = new GridPoint(new Coordinate(7,6), GridType.Wall);
		grid[8][1] = new GridPoint(new Coordinate(8,1), GridType.Wall);
		grid[8][5] = new GridPoint(new Coordinate(8,5), GridType.Wall);
		grid[8][6] = new GridPoint(new Coordinate(8,6), GridType.Wall);
		grid[8][8] = new GridPoint(new Coordinate(8,8), GridType.Wall);
		grid[8][9] = new GridPoint(new Coordinate(8,9), GridType.Wall);
		grid[9][3] = new GridPoint(new Coordinate(9,3), GridType.Wall);
		
		grid[4][0] = new GridPoint(new Coordinate(4,0), GridType.Cheese);
		
		grid[1][8] = new GridPoint(new Coordinate(1,8), GridType.Lightswitch);
		grid[7][5] = new GridPoint(new Coordinate(7,5), GridType.Lightswitch);
		
	}
	
private void createRoom2() {
		
		grid[0][0] = new GridPoint(new Coordinate(0,0), GridType.Cat);
		
		grid[9][9] = new GridPoint(new Coordinate(9,9), GridType.Mouse);
		
		grid[0][1] = new GridPoint(new Coordinate(0,1), GridType.Wall);
		grid[0][2] = new GridPoint(new Coordinate(0,2), GridType.Wall);
		grid[0][3] = new GridPoint(new Coordinate(0,3), GridType.Wall);
		grid[0][4] = new GridPoint(new Coordinate(0,4), GridType.Wall);
		grid[0][5] = new GridPoint(new Coordinate(0,5), GridType.Wall);
		grid[1][5] = new GridPoint(new Coordinate(1,5), GridType.Wall);
		grid[2][5] = new GridPoint(new Coordinate(2,5), GridType.Wall);
		grid[3][5] = new GridPoint(new Coordinate(3,5), GridType.Wall);
		grid[4][5] = new GridPoint(new Coordinate(4,5), GridType.Wall);
		grid[5][5] = new GridPoint(new Coordinate(5,5), GridType.Wall);
		grid[6][5] = new GridPoint(new Coordinate(6,5), GridType.Wall);
		grid[7][5] = new GridPoint(new Coordinate(7,5), GridType.Wall);
		grid[1][7] = new GridPoint(new Coordinate(1,7), GridType.Wall);
		grid[7][3] = new GridPoint(new Coordinate(7,3), GridType.Wall);
		grid[7][4] = new GridPoint(new Coordinate(7,4), GridType.Wall);
		grid[7][1] = new GridPoint(new Coordinate(7,1), GridType.Wall);
		grid[6][1] = new GridPoint(new Coordinate(6,1), GridType.Wall);
		grid[4][1] = new GridPoint(new Coordinate(4,1), GridType.Wall);
		grid[5][1] = new GridPoint(new Coordinate(5,1), GridType.Wall);
		grid[3][1] = new GridPoint(new Coordinate(3,1), GridType.Wall);
		grid[8][0] = new GridPoint(new Coordinate(8,0), GridType.Wall);
		grid[5][2] = new GridPoint(new Coordinate(5,2), GridType.Wall);
		grid[9][4] = new GridPoint(new Coordinate(9,4), GridType.Wall);
		grid[9][5] = new GridPoint(new Coordinate(9,5), GridType.Wall);
		grid[9][6] = new GridPoint(new Coordinate(9,6), GridType.Wall);
		grid[9][7] = new GridPoint(new Coordinate(9,7), GridType.Wall);
		grid[7][7] = new GridPoint(new Coordinate(7,7), GridType.Wall);
		grid[9][7] = new GridPoint(new Coordinate(9,7), GridType.Wall);
		grid[6][7] = new GridPoint(new Coordinate(6,7), GridType.Wall);
		grid[5][7] = new GridPoint(new Coordinate(5,7), GridType.Wall);
		grid[4][7] = new GridPoint(new Coordinate(4,7), GridType.Wall);
		grid[3][7] = new GridPoint(new Coordinate(3,7), GridType.Wall);
		grid[6][9] = new GridPoint(new Coordinate(6,9), GridType.Wall);
		grid[5][9] = new GridPoint(new Coordinate(5,9), GridType.Wall);
		
		grid[9][2] = new GridPoint(new Coordinate(9,2), GridType.Cheese);
		
		grid[3][2] = new GridPoint(new Coordinate(3,2), GridType.Lightswitch);
		grid[8][1] = new GridPoint(new Coordinate(8,1), GridType.Lightswitch);
		
	}
	
	public GridPoint getGridPoint(int xPos, int yPos) {
		return this.grid[xPos][yPos];
	}
	
	public void changeGridPoint(int xPos, int yPos, GridType gridType) {
		this.grid[xPos][yPos] = new GridPoint(new Coordinate(xPos,yPos), gridType);
	}
	
	public GridPoint visitableNeighborTo(GridPoint gp, CompassDir dir) {
		
		int neighborX = gp.getCoordinate().row + dir.offsetX;
		int neighborY = gp.getCoordinate().column + dir.offsetY;
		
		GridPoint n = null;
		
		if (neighborX >= 0 && neighborX < grid.length
				&& neighborY >= 0 && neighborY < grid[0].length
				&& grid[neighborX][neighborY].visitable())
			n = grid[neighborX][neighborY];
	
		return n;
		
	}
	
	public GridPoint getStartingPosition() {
		GridPoint gp = new GridPoint(new Coordinate(0,0), GridType.Cat);
		return gp;
	}
	
	public boolean atEnd(GridPoint currentPosition) {
		
		boolean options = false;
		for (CompassDir dir: CompassDir.values()) {
			if (!(visitableNeighborTo(currentPosition, dir) == null))
				options = true;
		}
		
		if (currentPosition.getGridType().equals(GridType.Cheese) || !options){
			return true;
		}
		
		return false;
		
	}
	
	// Converts ocean to a string
	public String toString() {
		
		StringBuilder s = new StringBuilder();
		for (int row = 0; row < DEFAULT_GRID_SIZE; row++) {
			for (int column = 0; column < DEFAULT_GRID_SIZE; column++) {
				s.append(grid[row][column]);
			}
			s.append("\n");
		}
		
		String oceanString = s.toString();
		
		return oceanString;
		
	}

}