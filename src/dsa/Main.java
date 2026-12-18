package dsa;

import dsa.cracker.Array;
import dsa.roadmap.ArrayHashing;
import dsa.utils.DataUtil;

public class Main {
    public static void main(String[] args) {
        Array solution = new Array();

        /*
            2, 3, -8, 7, -1, 2, 3
            2 = 2 (max = 2, current = 2)
            2 + 3 = 5 (max = 5, current = 5)
            2 + 3 + -8 = -3 (max = 5, current = -3)
            3 + -8 = -5 (max = 5, current = -5)
            -8 + 7 = -1 (max = 5)
            7 + -1 = 6 (max = 6)
            7 + -1 + 2 = 8 (max = 8)
            7 + -1 + 2 + 3 = 11
         */
        int[] arr = {2, 3, -8, 7, -1, 2, 3};
        System.out.println(solution.maxSubarraySum(arr));
        DataUtil.printArray(arr);
    }
}