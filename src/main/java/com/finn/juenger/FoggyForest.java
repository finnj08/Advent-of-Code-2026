package com.finn.juenger;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Scanner;

import static java.lang.IO.*;

public class FoggyForest {

    static File map = new File("src/main/resources/forestMap.txt");

    void main() throws FileNotFoundException {
        println(getSquares(mapToBooleanArray(map)));
        //println(Arrays.deepToString(mapToBooleanArray(new File("src/main/resources/testMap1.txt"))));
    }

    public static boolean[][] mapToBooleanArray(File map) throws FileNotFoundException {
        boolean[][] trees = new boolean[getLines(map)][getLines(map)];
        Scanner scanner = new Scanner(map);
        int i = 0;
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            for (int j = 0; j < line.length(); j++) {
                trees[i][j] = line.charAt(j) == '#';
            }
            i++;
        }
        return trees;
    }

    public static int getSquares(boolean[][] trees) {
        ArrayList<HashSet<int[]>> squares = new ArrayList<>();
        for (int i = 0; i < trees.length; i++) {
            for (int j = 0; j < trees[i].length; j++) {
                if (trees[i][j]) {
                    for (int y = j + 1; y < trees[i].length; y++) {
                        try {
                            if ((trees[i][y] && trees[i + y - j][y]) && trees[i + y - j][j]) {
                                HashSet<int[]> square = createSquare(i, j, y);
                                squares.add(square);
                            }
                        } catch (ArrayIndexOutOfBoundsException e) {}
                    }
                }
            }
        }
        return squares.size();
    }

    public static HashSet<int[]> createSquare(int i, int j, int y) {
        HashSet<int[]> square = new HashSet<>();
        int[] topLeft = {i, j};
        int[] topRight = {i, y};
        int[] bottomLeft = {i + y - j, j};
        int[] bottomRight = {i + y - j, y};
        square.add(topLeft);
        square.add(topRight);
        square.add(bottomLeft);
        square.add(bottomRight);
        return square;
    }

    private static int getLines(File f) throws FileNotFoundException{
        Scanner scanner = new Scanner(f);
        int i = 0;
        while(scanner.hasNextLine()) {
            i++;
            scanner.nextLine();
        }
        return i;
    }
}
