package project;

/*
 * Creates a grid point
 * @author Keaton Hubbard
 * Date: October 8, 2020
 */

public class GridPoint {
	
	// Enumerated Type of different types of possible grid points
	public enum GridType {
		Cat ('C',"c"), Mouse ('M',"m"), Cheese ('C',"ch"), Lightswitch('L',"l"), Wall ('W',"X"), Open ('.',"- ");
		
		public final String displayChar;
		public final char fileChar;
		
		private GridType(char fileChar, String displayChar) {	
			this.fileChar = fileChar;
			this.displayChar = displayChar;
		}
		
		public static GridType typeForChar(char c) {
			GridType gtype = GridType.Open;
			for (GridType g: GridType.values()) {
				if (g.fileChar == c)
					return g;
			}
			return gtype;
		}
		
	}
	
	private Coordinate coordinate;
	private GridType type;
	private double cost;
	private boolean visited;
	
	// Constructs a grid point with default cost 1
	public GridPoint(Coordinate coordinate, GridType type) {	
		this.coordinate = coordinate;
		this.type = type;
		this.cost = 1.0;
		visited = false;
	}
	
	// Constructs a grid point with a given cost
	public GridPoint(Coordinate coordinate, GridType type, double cost) {
		this.coordinate = coordinate;
		this.type = type;
		this.cost = cost;
		visited = false;
	}
	
	// Checks if a grid point has been visited before
	public boolean hasBeenVisited() {
		return (visited);
	}
	
	// Visits a grid point
	public void visit() {	
		visited = true;	
	}
	
	public boolean visitable() {
		return (!(getGridType() == GridType.Wall));
	}
	
	public Coordinate getCoordinate() {
		return coordinate;
	}
	
	public GridType getGridType() {
		return type;
	}

	// Converts a grid point to a string
	public String toString() {	
		return type.displayChar;
	}

}