package com.finn.juenger;

import org.w3c.dom.ranges.Range;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

import static java.lang.IO.print;
import static java.lang.IO.println;

public class FulminatingFarmland {

    static File input = new File("src/main/resources/waypoints.txt");

    static void main() throws FileNotFoundException {
        Scanner scanner = new Scanner(input);
        String waypoints = scanner.nextLine();
        println(getTotalDistance(getLongestDistance(waypoints)));
    }

    public static int getTotalDistance(String waypoints) {
        int distance = 0;
        int status = 0;
        for (char c : waypoints.toCharArray()) {
            status = switch (c) {
                // 0 -> 6; 1 -> 5, 2 -> 4, 3 -> 3, 4 -> 2, 5 -> 1
                case 'r' -> {
                    distance += 6 - status;
                    yield 0;
                }

                // 0 -> 1; 1-> 6; 2 -> 5; 3 -> 4; 4 -> 3; 5 -> 2
                case 'o' -> {
                    distance += 6 - Math.floorMod(status - 1, 6);
                    yield 1;
                }

                // 0 -> 2; 1-> 1; 2 -> 6; 3 -> 5; 4 -> 4; 5 -> 3
                case 'y' -> {
                    distance += 6 - Math.floorMod(status - 2, 6);
                    yield 2;
                }
                case 'g' -> {
                    distance += 6 - Math.floorMod(status - 3, 6);
                    yield 3;
                }
                case 'b' -> {
                    distance += 6 - Math.floorMod(status - 4, 6);
                    yield 4;
                }
                case 'v' -> {
                    distance += 6 - Math.floorMod(status - 5, 6);
                    yield 5;
                }
                default -> {
                    println("Attention");
                    yield status;
                }
            };
        }
        return distance;
    }

    public static String getLongestDistance(String waypoints) {
        StringBuilder waypointsLong = new StringBuilder();
        int amountR = 0;
        int amountO = 0;
        int amountY = 0;
        int amountG = 0;
        int amountB = 0;
        int amountV = 0;
        for (char c : waypoints.toCharArray()) {
            switch (c) {
                case 'r':
                    amountR++;
                    break;
                case 'o':
                    amountO++;
                    break;
                case 'y':
                    amountY++;
                    break;
                case 'g':
                    amountG++;
                    break;
                case 'b':
                    amountB++;
                    break;
                case 'v':
                    amountV++;
                    break;
            }
        }
        waypointsLong.repeat("r", Math.max(0, amountR));
        waypointsLong.repeat("v", Math.max(0, amountV));
        waypointsLong.repeat("b", Math.max(0, amountB));
        waypointsLong.repeat("g", Math.max(0, amountG));
        waypointsLong.repeat("y", Math.max(0, amountY));
        waypointsLong.repeat("o", Math.max(0, amountO));

        return waypointsLong.toString();
    }
}
