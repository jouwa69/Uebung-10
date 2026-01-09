package h1;

public class Cell {
    private int indexRow;
    private int indexCol;
    private boolean alive;
    private int numLivingNeighbors;
    private boolean isAliveNextGen;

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

    public void setIsAliveNextGen(boolean isAliveNextGen) {
        this.isAliveNextGen = isAliveNextGen;
    }

    public Cell(int indexRow, int indexCol, boolean alive) {
        this.indexRow = indexRow;
        this.indexCol = indexCol;
        this.alive = alive;
    }

    public Cell(int indexRow, int indexCol) {
        this.indexRow = indexRow;
        this.indexCol = indexCol;
    }

    public void countLivingNeighbors(Cell[][] gridArray) {
        int liveCount = 0;

        for (int i = indexRow - 1; i <= indexRow + 1; i++) {
            for (int j = indexCol - 1; j <= indexCol + 1; j++) {

                if (i < 0 || j < 0 || i >= gridArray.length || j >= gridArray[0].length) {
                    continue;
                }

                if (i == indexRow && j == indexCol) {
                    continue;
                }

                if (gridArray[i][j].isAlive()) {
                    liveCount++;
                }
            }
        }

        setNumLivingNeighbors(liveCount);
        decideNextStatus();
    }


    private void decideNextStatus() {

        if (alive) {
            if (numLivingNeighbors < 2 || numLivingNeighbors > 3) {
                setIsAliveNextGen(false);
            } else {
                setIsAliveNextGen(true);
            }
        } else if (numLivingNeighbors == 3) setIsAliveNextGen(true);
        else setIsAliveNextGen(false);
    }
}
