package h1;

public class Cell {
	private int indexRow;
	private int indexCol;
	private boolean alive;
	private int numLivingNeighbors;
	private boolean isAliveNextGen;
	
	Cell(int indexRow, int indexCol, boolean alive){
		this.setIndexRow(indexRow);
		this.setIndexCol(indexCol);
		this.setAlive(alive);
	}
	
	Cell(int indexRow, int indexCol){
		this.setIndexRow(indexRow);
		this.setIndexCol(indexCol);
	}
	
	public int getIndexRow() {
		return indexRow;
	}
	public void setIndexRow(int indexRow) {
		this.indexRow = indexRow;
	}
	public int getIndexCol() {
		return indexCol;
	}
	public void setIndexCol(int indexCol) {
		this.indexCol = indexCol;
	}
	public boolean isAlive() {
		return alive;
	}
	public void setAlive(boolean alive) {
		this.alive = alive;
	}
	public int getNumLivingNeighbors() {
		return numLivingNeighbors;
	}
	public void setNumLivingNeighbors(int numLivingNeighbors) {
		this.numLivingNeighbors = numLivingNeighbors;
	}
	public boolean isAliveNextGen() {
		return isAliveNextGen;
	}
	public void setAliveNextGen(boolean isAliveNextGen) {
		this.isAliveNextGen = isAliveNextGen;
	}
	
	
	public void countLivingNeighbors(Cell[][] gridArray) {
		int count = 0;
		for(Cell[] row : gridArray) {
			for(Cell c : row) {
				if(c.isAlive() && (c.getIndexRow() == this.indexRow+1 || c.getIndexRow() == this.indexRow-1 || c.getIndexCol() == this.indexCol+1 || c.getIndexCol() == this.indexCol-1)) {
					count++;
				}
			}
		}
		this.setNumLivingNeighbors(count);
		this.decideNextStatus();
	}

	private void decideNextStatus() {
		if(this.numLivingNeighbors < 2) {
			this.setAliveNextGen(false);
		}
		else if(this.numLivingNeighbors > 3) {
			this.setAliveNextGen(false);
		}
		else if(this.alive == false && numLivingNeighbors != 3) {
			this.setAliveNextGen(false);
		}
		else {
			this.setAliveNextGen(true);
		}
		// TODO Auto-generated method stub
		
	}

}
