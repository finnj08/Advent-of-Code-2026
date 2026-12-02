import com.finn.juenger.DustyShed;
import com.finn.juenger.FulminatingFarmland;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;


public class FulminatingFarmlandTest {
    @Test
    void getTotalDistanceTest1() throws FileNotFoundException {
        assertEquals(16, FulminatingFarmland.getTotalDistance("obbvb"));
    }

    @Test
    void getTotalDistanceTest2() throws FileNotFoundException {
        assertEquals(11, FulminatingFarmland.getTotalDistance("roygbv"));
    }

    @Test
    void getTotalDistanceTest3() throws FileNotFoundException {
        assertEquals(30, FulminatingFarmland.getTotalDistance("vbgyor"));
    }

    @Test
    void getTotalDistanceTest4() throws FileNotFoundException {
        assertEquals(35, FulminatingFarmland.getTotalDistance("vvvvvv"));
    }

    @Test
    void getLongestDistanceTest1() {
        assertEquals("rrbbyy", FulminatingFarmland.getLongestDistance("rybryb"));
    }
}
