import com.finn.juenger.FoggyForest;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.FileNotFoundException;

import static java.lang.IO.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FoggyForestTest{
    @Test
    void getSquaresTest() throws FileNotFoundException {
        assertEquals(5, FoggyForest.getSquares(FoggyForest.mapToBooleanArray(new File("src/main/resources/testMap1.txt"))));
    }
}