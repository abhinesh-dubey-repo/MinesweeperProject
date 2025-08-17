import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MinesweeperManualTest {

    @Test
    public void testSafeCellReveal() {
        MinesweeperManual game = new MinesweeperManual(4, 0); // 4x4 board, no mines
        game.revealCell(0, 0);

        // Top-left cell should be revealed as '0'
        assertEquals('0', game.displayBoard[0][0], "Cell (0,0) should show 0");
    }

    @Test
    public void testSelectMineEndsGame() {
        MinesweeperManual game = new MinesweeperManual(3, 0);
        game.mineBoard[1][1] = true; // force a mine at (1,1)

        boolean alive = game.selectCell(1, 1);
        assertFalse(alive, "Selecting a mine should return false");
        assertEquals('*', game.displayBoard[1][1], "Mine should be displayed as '*'");
    }

    @Test
    public void testWinCondition() {
        MinesweeperManual game = new MinesweeperManual(2, 1);
        game.mineBoard[0][0] = true; // place mine at (0,0)

        // reveal all safe cells
        game.selectCell(0, 1);
        game.selectCell(1, 0);
        game.selectCell(1, 1);

        assertTrue(game.isWin(), "Player should win after revealing all safe cells");
    }

    @Test
    public void testSelectCellOutOfBounds() {
        MinesweeperManual game = new MinesweeperManual(3, 0);

        // Out-of-bounds should not throw exception
        assertDoesNotThrow(() -> game.selectCell(-1, 0));
        assertDoesNotThrow(() -> game.selectCell(0, 3));
    }
}
