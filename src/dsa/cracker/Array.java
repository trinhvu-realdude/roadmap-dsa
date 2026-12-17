package dsa.cracker;

import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;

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

    public void sort012(int[] arr) {
        
    }
}
