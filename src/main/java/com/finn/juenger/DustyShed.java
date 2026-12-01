package com.finn.juenger;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

import static java.lang.IO.println;

public class DustyShed {
    static void main() throws FileNotFoundException {
        File input = new File("src/main/resources/idList.txt");
        println(Arrays.toString(get3MostCommonIDs(input)));
    }

    public static int[] get3MostCommonIDs(File input) throws FileNotFoundException {
        Scanner scanner = new Scanner(input);
        while (scanner.hasNextLine()) {

        }
    }
}
