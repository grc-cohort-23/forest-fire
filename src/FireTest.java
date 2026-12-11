import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class FireTest {
    @Test
    public void testTimeToBurnExample() {
        char[][] forest = {
            {'t','.','.','t','t','t','t','.','t'},
            {'.','.','t','t','.','.','.','.','t'},
            {'.','.','t','t','t','t','t','t','t'},
            {'t','t','t','t','.','.','.','.','.'}
        };

        int matchR = 2;
        int matchC = 6;

        int expected = 8;
        int actual = Fire.timeToBurn(forest, matchR, matchC);

        assertEquals(expected, actual);
    }

    @Test
    public void testSingleTree() {
        char[][] forest = {
            {'t'}
        };

        assertEquals(0, Fire.timeToBurn(forest, 0, 0));
    }

    @Test
    public void testTreeWithNoNeighbors() {
        char[][] forest = {
            {'.','.','.'},
            {'.','t','.'},
            {'.','.','t'}
        };

        assertEquals(0, Fire.timeToBurn(forest, 1, 1));
    }

    @Test
    public void testMatchOnEmptyGround() {
        char[][] forest = {
            {'t','t'},
            {'.','t'}
        };

        assertEquals(0, Fire.timeToBurn(forest, 1, 0));
    }

    @Test
    public void testStraightLineFromEnd() {
        char[][] forest = {
            {'t','t','t','t','t'}
        };

        assertEquals(4, Fire.timeToBurn(forest, 0, 0));
    }

    @Test
    public void testStraightLineFromMiddle() {
        char[][] forest = {
            {'t','t','t','t','t'}
        };

        assertEquals(2, Fire.timeToBurn(forest, 0, 2));
    }

    @Test
    public void testFullForestFromCorner() {
        char[][] forest = {
            {'t','t','t','t'},
            {'t','t','t','t'},
            {'t','t','t','t'}
        };

        // Farthest tree is the opposite corner: 2 rows + 3 cols away
        assertEquals(5, Fire.timeToBurn(forest, 0, 0));
    }

    @Test
    public void testFullForestFromCenter() {
        char[][] forest = {
            {'t','t','t'},
            {'t','t','t'},
            {'t','t','t'}
        };

        assertEquals(2, Fire.timeToBurn(forest, 1, 1));
    }

    @Test
    public void testFireDoesNotSpreadDiagonally() {
        char[][] forest = {
            {'t','.','t'},
            {'.','t','.'},
            {'t','.','t'}
        };

        assertEquals(0, Fire.timeToBurn(forest, 1, 1));
    }

    @Test
    public void testDisconnectedGroupIgnored() {
        char[][] forest = {
            {'t','t','.','t','t','t','t','t'}
        };

        // The long group on the right never burns
        assertEquals(1, Fire.timeToBurn(forest, 0, 0));
    }

    @Test
    public void testWindingPath() {
        char[][] forest = {
            {'t','t','t'},
            {'.','.','t'},
            {'t','t','t'},
            {'t','.','.'},
            {'t','t','t'}
        };

        assertEquals(10, Fire.timeToBurn(forest, 0, 0));
    }

    @Test
    public void testShortestPathIsUsed() {
        char[][] forest = {
            {'t','t','t','t','t'},
            {'t','.','.','.','t'},
            {'t','t','t','t','t'}
        };

        // Fire goes both ways around the loop, so the last tree (2, 3) burns at time 6.
        // Going only one direction around the loop would give a larger answer.
        assertEquals(6, Fire.timeToBurn(forest, 0, 1));
    }

    @Test
    public void testExampleFromDifferentStart() {
        char[][] forest = {
            {'t','.','.','t','t','t','t','.','t'},
            {'.','.','t','t','.','.','.','.','t'},
            {'.','.','t','t','t','t','t','t','t'},
            {'t','t','t','t','.','.','.','.','.'}
        };

        // Starting at the bottom-left, the last tree to burn is (0, 8)
        assertEquals(11, Fire.timeToBurn(forest, 3, 0));
    }
}
