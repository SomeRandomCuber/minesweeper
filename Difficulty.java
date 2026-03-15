
import java.util.Arrays;


public class Difficulty {

	public static int bombCount;
	private int width, height;
	private int[][] gridData;
	
	public Difficulty(int width, int height, int bombCount) {
		this.width = width;
		this.height = height;
		gridData = new int[width][height];
		Difficulty.bombCount = bombCount;
		randomizeBombPosition();
		fillInNumbers();
	}
	
	public int[][] getGridData() {
		return gridData;
	}
	
	public int getColumns() {
		return width;
	}
	
	public int getRows() {
		return height;
	}
	
	@Override
	public String toString() {
		String result = "{";
		for (int i = 0; i < width; i++) {
			result += Arrays.toString(gridData[i]) + ",\n";
		}
		result += "}";
		return result;
	}

	private void randomizeBombPosition() {
		int bombsInArray = 0;
		while(bombsInArray < bombCount) {
			int x, y;
			do {
			x = (int) (Math.random()*width);
			y = (int) (Math.random()*height);
			} while(x <= 3 && y <= 3);
			
			if (gridData[x][y] != 9) {
				gridData[x][y] = 9;
				bombsInArray++;
			}
		}
	}
	
	/** first 2 for loops are for checking each item(gridData[x][y])(then it becomes a mess)<br><br>
	 *  has a bunch of nested ifs and fors, they check if the current x/y values are on the "border" of the array<br>
	 *  if they are on the border, searching the surrounding 3x3 square of values<br> would have the index go out of bounds<br><br>
	 *  if the search lands on a 9, increment bombCount<br>
	 *  at the end, gridData[x][y] gets bombCount
	 * 
	 */
	private void fillInNumbers() {
		
		for (int x = 0; x < width; x++) {
			for (int y = 0; y < height; y++) {
				int bombCount = 0;
				if (x == 0) { // x condition on left
					for (int xPer = 0; xPer < 2; xPer++) { 
						
						if (y == 0) { // y condition on up
							for (int yPer = 0; yPer < 2; yPer++) {
								
								if (gridData[x+xPer][y+yPer] == 9) {
									bombCount++;
								}
								
							} // up
						} else if (y == height - 1) { // y condition on down
							for (int yPer = -1; yPer < 1; yPer++) {
								
								if (gridData[x+xPer][y+yPer] == 9) {
									bombCount++;
								}
								
							} // down
						} else { // else y condition
							for (int yPer = -1; yPer < 2; yPer++) {
								
								if (gridData[x+xPer][y+yPer] == 9) {
									bombCount++;
								}
								
							}
						} // else
					} // left
				} else if (x == width - 1) { // x condition on right

					for (int xPer = -1; xPer < 1; xPer++) {
						
						if (y == 0) { // y condition on up
							for (int yPer = 0; yPer < 2; yPer++) {
								
								if (gridData[x+xPer][y+yPer] == 9) {
									bombCount++;
								}
								
							} // up
						} else if (y == height - 1) { // y condition on down
							for (int yPer = -1; yPer < 1; yPer++) {
								
								if (gridData[x+xPer][y+yPer] == 9) {
									bombCount++;
								}
								
							} // down
						} else { // else y condition
							for (int yPer = -1; yPer < 2; yPer++) {
								
								if (gridData[x+xPer][y+yPer] == 9) {
									bombCount++;
								}
								
							}
						} // else
					} // right
				} else { // else x condition


					for (int xPer = -1; xPer < 2; xPer++) {
						
						if (y == 0) { // y condition on up
							for (int yPer = 0; yPer < 2; yPer++) {
								
								if (gridData[x+xPer][y+yPer] == 9) {
									bombCount++;
								}
								
							} // up
						} else if (y == height - 1) { // y condition on down
							for (int yPer = -1; yPer < 1; yPer++) {
								
								if (gridData[x+xPer][y+yPer] == 9) {
									bombCount++;
								}
								
							} // down
						} else { // else y condition
							for (int yPer = -1; yPer < 2; yPer++) {
								
								if (gridData[x+xPer][y+yPer] == 9) {
									bombCount++;
								}
								
							}
						} // else
					} 
				} // else
				if (gridData[x][y] != 9)
				gridData[x][y] = bombCount;
			}
		}
	}
	
}
