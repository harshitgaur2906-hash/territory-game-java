public class Board {

    private char[][] grid;
    private int size;

    public Board(int size) {
        this.size = size;
        grid = new char[size][size];

        for (int i = 0; i < size; i++)
            for (int j = 0; j < size; j++)
                grid[i][j] = '.';
    }

    public void display() {
        for (char[] row : grid) {
            for (char c : row)
                System.out.print(c + " ");
            System.out.println();
        }
    }

    public boolean makeMove(int r, int c, char symbol) {
        if (r < 0 || c < 0 || r >= size || c >= size || grid[r][c] != '.')
            return false;

        grid[r][c] = symbol;
        return true;
    }

    public boolean isFull() {
        for (char[] row : grid)
            for (char c : row)
                if (c == '.') return false;
        return true;
    }

    public char[][] getGrid() {
        return grid;
    }

    public int getSize() {
        return size;
    }

    public int count(char symbol) {
        int count = 0;
        for (char[] row : grid)
            for (char c : row)
                if (c == symbol) count++;
        return count;
    }
}