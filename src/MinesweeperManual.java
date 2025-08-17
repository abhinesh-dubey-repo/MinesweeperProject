import java.util.*;

/*
 * Example run:
 *   Enter grid size: 4
 *   Enter number of mines (max 35%): 3
 *   Select a square (e.g., A1): B2

 */
class MinesweeperManual {
    private final int size;           // size of the grid (NxN)
    private final int minesCount;     // number of mines
    public final char[][] displayBoard; // what player sees
    public final boolean[][] mineBoard; // where mines are located
    private final boolean[][] revealed;  // track revealed cells

    // Constructor initializes the board and places mines
    public MinesweeperManual(int size, int minesCount) {
        this.size = size;
        this.minesCount = minesCount;
        this.displayBoard = new char[size][size];
        this.mineBoard = new boolean[size][size];
        this.revealed = new boolean[size][size];
        for (int i = 0; i < size; i++)
            Arrays.fill(displayBoard[i], '_'); // all cells hidden initially
        placeMines(); // randomly place mines
    }

    // Randomly place mines on the board
    private void placeMines() {
        Random rand = new Random();
        int placed = 0;
        while (placed < minesCount) {
            int r = rand.nextInt(size);
            int c = rand.nextInt(size);
            if (!mineBoard[r][c]) {
                mineBoard[r][c] = true;
                placed++;
            }
        }
    }

    // Check if the given row/column is inside the grid
    private boolean isInside(int r, int c) {
        return r >= 0 && r < size && c >= 0 && c < size;
    }

    // Count number of mines adjacent to (r,c)
    private int countAdjacentMines(int r, int c) {
        int count = 0;
        // Manually check all 8 neighbors
        if (isInside(r-1,c-1) && mineBoard[r-1][c-1]) count++;
        if (isInside(r-1,c)   && mineBoard[r-1][c])   count++;
        if (isInside(r-1,c+1) && mineBoard[r-1][c+1]) count++;
        if (isInside(r,c-1)   && mineBoard[r][c-1])   count++;
        if (isInside(r,c+1)   && mineBoard[r][c+1])   count++;
        if (isInside(r+1,c-1) && mineBoard[r+1][c-1]) count++;
        if (isInside(r+1,c)   && mineBoard[r+1][c])   count++;
        if (isInside(r+1,c+1) && mineBoard[r+1][c+1]) count++;
        return count;
    }

    // Reveal a cell and recursively reveal neighbors if count=0
    public void revealCell(int r, int c) {
        if (!isInside(r,c) || revealed[r][c]) return; // out of bounds or already revealed
        revealed[r][c] = true; // mark cell as revealed
        int count = countAdjacentMines(r,c);
        displayBoard[r][c] = (count == 0) ? '0' : (char)(count+'0');

        // If no adjacent mines, reveal all neighbors recursively
        if (count == 0) {
            revealCell(r-1,c-1);
            revealCell(r-1,c);
            revealCell(r-1,c+1);
            revealCell(r,c-1);
            revealCell(r,c+1);
            revealCell(r+1,c-1);
            revealCell(r+1,c);
            revealCell(r+1,c+1);
        }
    }

    // Handle user selecting a cell
    public boolean selectCell(int r, int c) {
        if (mineBoard[r][c]) {        // hit a mine
            displayBoard[r][c] = '*'; // show mine
            return false;              // game over
        }
        revealCell(r,c);               // reveal safe cells
        return true;
    }

    // Check if all non-mine cells are revealed
    public boolean isWin() {
        int revealedCount = 0;
        for (int i=0;i<size;i++)
            for (int j=0;j<size;j++)
                if (revealed[i][j]) revealedCount++;
        return revealedCount == size*size - minesCount;
    }

    // Print the current board for the player
    public void printBoard() {
        System.out.print("  ");
        for (int j=0;j<size;j++) System.out.print((j+1)+" ");
        System.out.println();
        for (int i=0;i<size;i++) {
            System.out.print((char)('A'+i)+" "); // row labels
            for (int j=0;j<size;j++)
                System.out.print(displayBoard[i][j]+" ");
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to Minesweeper!");
        System.out.print("Enter grid size: ");
        int size = sc.nextInt();
        System.out.print("Enter number of mines (max 35%): ");
        int mines = sc.nextInt();

        MinesweeperManual game = new MinesweeperManual(size, mines);
        boolean alive = true;

        while(alive) {
            game.printBoard();                   // show current board
            System.out.print("Select a square (e.g., A1): ");
            String move = sc.next();
            int r = move.charAt(0)-'A';
            int c = Integer.parseInt(move.substring(1))-1;

            if (!game.isInside(r,c)) {           // validate input
                System.out.println("Invalid input, try again.");
                continue;
            }

            alive = game.selectCell(r,c);        // process the move

            if (!alive) {                         // user hit a mine
                game.printBoard();
                System.out.println("Oh no, you detonated a mine! Game over.");
                break;
            } else if (game.isWin()) {           // all safe cells revealed
                game.printBoard();
                System.out.println("Congratulations, you have won the game!");
                break;
            }
        }
        sc.close();
    }
}
