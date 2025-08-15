package project;

/*
 * Creates a set of coordinate points
 * @author Keaton Hubbard
 * Date: October 8, 2020
 */

public class Coordinate {
	
	public final int row;
	public final int column;
	
	// Constructs a coordinate of row and column
	public Coordinate (int row, int column) {
		this.row = row;
		this.column = column;
	}

	// Checks if two coordinate points are equal to each other
	public boolean equals (Object obj) {
		
		if ( ! (obj instanceof Coordinate)) {
			return false;
		}
		if (obj == this) {
			return true;
		}
		
		Coordinate c = (Coordinate) obj;
		return (this.row == c.row && this.column == c.column);
	}
	
	public int getRow() {
		return this.row;
	}
	
	public int getColumn() {
		return this.column;
	}
	
	// Converts coordinates to a string
	public String toString() {
		String coordinateString = this.row + "," + this.column;
		return coordinateString;
	}
	
}