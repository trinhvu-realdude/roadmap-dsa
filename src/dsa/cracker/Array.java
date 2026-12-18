package dsa.cracker;

import dsa.utils.DataUtil;

import java.util.*;

public class Array {
    public void reverseArray(int arr[]) {
        int head = 0;
        int tail = arr.length - 1;
        int temp;

        while (head < tail) { // n/2
            temp = arr[head];
            arr[head] = arr[tail];
            arr[tail] = temp;
            head++; // O(1)
            tail--; // O(1)
        }

        // Time: O(n)
        // Space: O(1)
    }

    public List<Integer> getMinMax(int[] arr) {
        int min = arr[0];
        int max = arr[0];
        for (int num : arr) { // O(n)
            if (num < min) min = num;
            else if (num > max) max = num;
        }
        return List.of(min, max);

        // Time: O(n)
        // Space: O(1)
    }

    public int kthSmallest(int[] arr, int k) {
        // priority queue (default: min is first of queue, reverse order: max is first of queue)
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        for (int num : arr) { // O(n)
            maxHeap.offer(num); // add element and sort by priority queue O(log k)
            if (maxHeap.size() > k) {
                maxHeap.poll(); // remove the first element of priority queue O(log k)
            }
        }
        return maxHeap.peek(); // get the first element O(1)

        // Time: O(n log k)
        // Space: O(k)
    }

    /**
     * @param arr Dutch National Flag algorithm
     *            1. Initialize low = 0, mid = 0, and high = arr.length - 1.
     *            2. While mid <= high:
     *            - If arr[mid] == 0, swap it with arr[low], then increment low and mid.
     *            - If arr[mid] == 1, increment mid.
     *            - If arr[mid] == 2, swap it with arr[high], then decrement high.
     *            3. Stop when mid > high. The array is sorted.
     */
    public void sort012(int[] arr) {
        int low = 0;
        int mid = 0;
        int high = arr.length - 1;
        while (mid <= high) {
            if (arr[mid] == 0) {
                DataUtil.swap(arr, low, mid);
                low++;
                mid++;
            } else if (arr[mid] == 1) {
                mid++;
            } else {
                DataUtil.swap(arr, high, mid);
                high--;
            }
        }
    }

    public void segregateElements(int[] arr) {
        int low = 0;
        int high = arr.length - 1;
        while (low <= high) {
            if (arr[low] < 0) {
                DataUtil.swap(arr, high, low);
                high--;
            } else low++;
        }
    }

    public List<Integer> findUnion(int[] a, int[] b) {
        Set<Integer> set = new HashSet<>();
        for (int num : a) {
            set.add(num);
        }

        for (int num : b) {
            set.add(num);
        }
        return set.stream().toList();
    }

    public void rotate(int[] arr) {
        int last = arr[arr.length - 1];
        for (int i = arr.length - 1; i >= 1; i--) {
            arr[i] = arr[i - 1];
        }
        arr[0] = last;
    }

    public int maxSubarraySum(int[] arr) {
        int maxSum = 0;
        int currentSum = maxSum;
        int i = 0;
        int reset = 0;
        while (i <= arr.length - 1) {
            currentSum += arr[i];
            if (currentSum > maxSum) {
                maxSum = currentSum;
                i++;
            } else {
                currentSum = currentSum - arr[reset];
                reset++;
            }
        }
        return maxSum;
    }
}
