package h1;

public class Grid {
    private Cell[][] gridArray;

    public Cell[][] getGridArray() {
        return gridArray;
    }

    public void setGridArray() {
        this.gridArray = gridArray;
    }

    public Grid(Cell[] cells, int gridRows, int gridCols) {
        gridArray = new Cell[gridRows][gridCols];
        for (int i = 0; i < gridRows; i++) {
            for (int j = 0; j < gridCols; j++) {
                Cell c = new Cell(i, j);
                gridArray[i][j] = c;
            }
        }
        for (Cell alivecell : cells) {
            int row = alivecell.getIndexRow();
            int col = alivecell.getIndexCol();
            gridArray[row][col].setAlive(true);
        }
    }

    public void computeNextGen() {
        for (int i = 0; i < gridArray.length; i++) {
            for (int j = 0; j < gridArray[0].length; j++) {
            gridArray[i][j].countLivingNeighbors(gridArray);
            }
        }
        for (int i = 0; i < gridArray.length; i++) {
            for (int j = 0; j < gridArray[0].length; j++) {
                gridArray[i][j].setAlive(gridArray[i][j].isAliveNextGen());
            }
        }
    }

    public void computeGeneration(int n) {
        if (n == 0) {
            return;
        } else for (int i = 0; i < n; i++) {
            computeNextGen();
        }
    }
}
