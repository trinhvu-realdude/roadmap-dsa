package dsa.roadmap;

import java.util.HashMap;
import java.util.Map;

public class ArrayHashing {
    public boolean containsDuplicate(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if (map.get(nums[i]) == null) {
                map.put(nums[i], i);
            } else {
                return true;
            }
        }
        return false;
    }

    public boolean isAnagram(String s, String t) {
        return false;
    }

    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int num = target - nums[i];
            if (map.get(num) != null) {
                return new int[]{i, map.get(num)};
            } else {
                map.put(nums[i], i);
            }
        }
        return null;
    }
}
