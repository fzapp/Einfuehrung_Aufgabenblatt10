package h1;

public class Grid {
	private Cell[][] gridArray;

	Grid(Cell[] cells, int gridRows, int gridCols){
		gridArray = new Cell[gridRows][gridCols];
		for(int i=0; i<gridRows; i++) {
			for(int j=0; j<gridCols; j++) {
				gridArray[i][j] = new Cell(i, j, false);
			}
		}
		for(Cell c : cells) {
			if(c.getIndexRow() <= gridRows && c.getIndexCol() <= gridCols) {
				gridArray[c.getIndexRow()][c.getIndexCol()].setAlive(true);
			}
		}
		for(Cell[] rows : gridArray) {
			for(Cell c : rows) {
				c.countLivingNeighbors(gridArray);
			}
		}
	}
	
	public Cell[][] getGridArray() {
		return gridArray;
	}
	public void setGridArray(Cell[][] gridArray) {
		this.gridArray = gridArray;
	}
	
	public void computeNextGen() {
		for(Cell[] rows : gridArray) {
			for(Cell c : rows) {
				c.setAlive(c.isAliveNextGen());
			}
		}
		for(Cell[] rows : gridArray) {
			for(Cell c : rows) {
				c.countLivingNeighbors(gridArray);
			}
		}
	}
	
	public void computeGeneration(int n) {
		for(int i = 0; i<n; i++) {
			this.computeNextGen();
		}
	}

}
