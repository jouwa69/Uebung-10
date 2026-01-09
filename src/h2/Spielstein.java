package h2;

public class Spielstein {
    private int currentRow;
    private int currentCol;
    private Spielbrett brett;

    public int getCurrentRow() {
        return currentRow;
    }

    public int getCurrentCol() {
        return currentCol;
    }

    public Spielbrett getBrett() {
        return brett;
    }

    public void setCurrentRow(int currentRow) {
        this.currentRow = currentRow;
    }

    public void setCurrentCol(int currentCol) {
        this.currentCol = currentCol;
    }

    public void setBrett(Spielbrett brett) {
        this.brett = brett;
    }

    public Spielstein(Spielbrett brett, int indexRow, int indexCol) {
        this.currentRow = indexRow;
        this.currentCol = indexCol;
        this.brett = brett;
    }

    private boolean movesOut() {
        Feld[][] f = brett.getBrett();
        char dir = f[currentRow][currentCol].getDirection();
        switch (dir) {
            case 'U':
                return currentRow == 0;
            case 'D':
                return currentRow == f.length - 1;
            case 'L':
                return currentCol == 0;
            case 'R':
                return currentCol == f[0].length - 1;
            default:
                return false;
        }
    }

    public void go(int n) {
        for (int i = 0; i < n; i++) {
            Feld[][] f = brett.getBrett();
            Feld currentFeld = f[currentRow][currentCol];
            if (currentFeld.isBoese()) {
                continue;
            }
            char dir = currentFeld.getDirection();
            int newRow = currentRow;
            int newCol = currentCol;

            switch (dir) {
                case 'U':
                    newRow = currentRow - 1;
                    break;
                case 'D':
                    newRow = currentRow + 1;
                    break;
                case 'L':
                    newCol = currentCol - 1;
                    break;
                case 'R':
                    newCol = currentCol + 1;
                    break;
            }
            if (newRow >= 0 && newRow < f.length && newCol >= 0 && newCol < f[0].length) {
            }
            currentRow = newRow;
            currentCol = newCol;
        }
    }
}


