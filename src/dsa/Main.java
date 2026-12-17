package dsa;

import dsa.cracker.Array;
import dsa.roadmap.ArrayHashing;

public class Main {
    public static void main(String[] args) {
        Array solution = new Array();

        int[] arr = {0, 1, 2, 0, 1, 2};
        solution.sort012(arr);
        printArrays(arr);
    }

    private static void printArrays(int[] result) {
        for (int j : result) {
            System.out.print(j + " ");
        }
        System.out.println();
    }
}