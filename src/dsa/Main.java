package dsa;

import dsa.roadmap.ArrayHashing;

public class Main {
    public static void main(String[] args) {
        ArrayHashing lc = new ArrayHashing();

        int[] nums = {1, 2, 1, 2, 1, 2, 3, 1, 3, 2};
        int k = 2;
        printArrays(lc.topKFrequent(nums, k));
    }

    private static void printArrays(int[] result) {
        for (int j : result) {
            System.out.print(j + " ");
        }
        System.out.println();
    }
}