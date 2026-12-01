package com.finn.juenger;

import java.io.File;
import java.io.FileNotFoundException;
import java.sql.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Scanner;

import static java.lang.IO.print;
import static java.lang.IO.println;

public class DustyShed {

    static File input = new File("src/main/resources/idList.txt");

    static void main() throws FileNotFoundException {
        int[] ids = get3MostCommonIDs(getAmountOfIDs(input));
        println(Arrays.toString(ids));
        int result = 1;
        for (int id : ids) {
            result *= id;
        }
        println(result);
    }

    public static HashMap<Integer, Integer> getAmountOfIDs(File input) throws FileNotFoundException {
        Scanner scanner = new Scanner(input);
        HashMap<Integer, Integer> ids = new HashMap<>();
        while (scanner.hasNext()) {
            int id = scanner.nextInt();
            if (!ids.containsKey(id)) {
                ids.put(id, 1);
            } else {
                ids.put(id, ids.get(id) + 1);
            }
        }
        return ids;
    }

    public static int[] get3MostCommonIDs(HashMap<Integer, Integer> ids){
        int[] result = new int[3];
        for (int i : ids.keySet()) {
            if (result[0] == 0) {
                result[0] = i;
            } else if (result[1] == 0) {
                result[1] = i;
            } else if (result[2] == 0) {
                result[2] = i;
            } else if ((ids.get(i) > ids.get(result[0]) || ids.get(i) > ids.get(result[1])) || ids.get(i) > ids.get(result[2])) {
                int[] a = {ids.get(result[0]), ids.get(result[1]), ids.get(result[2])};
                result[getLowestItemIndex(a)] = i;
            }
        }
        return result;
    }

    public static int[] get3LeastCommonIDs(HashMap<Integer, Integer> ids) {
        int[] result = new int[3];
        for (int i : ids.keySet()) {
            if (result[0] == 0) {
                result[0] = i;
            } else if (result[1] == 0) {
                result[1] = i;
            } else if (result[2] == 0) {
                result[2] = i;
            } else if ((ids.get(i) < ids.get(result[0]) || ids.get(i) < ids.get(result[1])) || ids.get(i) < ids.get(result[2])) {
                int[] a = {ids.get(result[0]), ids.get(result[1]), ids.get(result[2])};
                result[getHighestItemIndex(a)] = i;
            }
        }
        return result;
    }

    public static int getLowestItemIndex(int[] a) {
        int lowest = 0;
        for (int i = 1; i < a.length; i++) {
            if (a[i] < a[lowest])
                lowest = i;
        }
        return lowest;
    }

    public static int getHighestItemIndex(int[] a) {
        int highest = 0;
        for (int i = 1; i < a.length; i++) {
            if (a[i] > a[highest])
                highest = i;
        }
        return highest;
    }
}
