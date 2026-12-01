import com.finn.juenger.DustyShed;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class DustyShedTest {

    File testIDs = new File("src/main/resources/testIDs.txt");

    @Test
    void getAmountOfIDsTest() throws FileNotFoundException {
        HashMap<Integer, Integer> ids = new HashMap<>();
        ids.put(100, 1);
        ids.put(101, 2);
        ids.put(102, 1);
        ids.put(103, 3);
        ids.put(104, 5);
        ids.put(108, 1);
        assertEquals(DustyShed.getAmountOfIDs(testIDs), ids);
    }

    @Test
    void getHighestItemIndexTest() {
        int[] a = new int[3];
        a[0] = 3;
        a[1] = 27;
        assertEquals(1, DustyShed.getHighestItemIndex(a));
    }

    @Test
    void get3LeastCommonIDsTest() {
        HashMap<Integer, Integer> ids = new HashMap<>();
        ids.put(100, 1);
        ids.put(101, 2);
        ids.put(102, 1);
        ids.put(103, 3);
        ids.put(104, 5);
        ids.put(108, 1);

        int expectedResult = 100 * 102 * 108;
        int actualResult = 1;
        for (int i : DustyShed.get3LeastCommonIDs(ids)) {
            actualResult *= i;
        }

        assertEquals(expectedResult, actualResult);
    }

    @Test
    void get3MostCommonIDsTest() {
        HashMap<Integer, Integer> ids = new HashMap<>();
        ids.put(100, 1);
        ids.put(101, 2);
        ids.put(102, 1);
        ids.put(103, 3);
        ids.put(104, 5);
        ids.put(108, 1);

        int expectedResult = 101 * 103 * 104;

        int actualResult = 1;
        for (int i : DustyShed.get3MostCommonIDs(ids)) {
            actualResult *= i;
        }

        assertEquals(expectedResult, actualResult);
    }
}
