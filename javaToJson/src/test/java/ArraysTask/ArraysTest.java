package ArraysTask;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ArraysTest {

    @Test
    public void testSquareArray() {
        int[] actual = {1, 4, 9, 16, 25};
        int[] expected = Arrays.squareArray();
        assertArrayEquals(actual, expected);
    }

}