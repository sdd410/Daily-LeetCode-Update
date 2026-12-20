package heap;

import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

/**
 * 347. Top K Frequent Elements
 */
public class TopKFrequentElements {
    public int[] topKFrequent(int[] nums, int k) {
        if (nums == null || nums.length == 0 || k <= 0) {
            return new int[0];
        }

        Map<Integer, Integer> elementCount = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            elementCount.put(nums[i], elementCount.getOrDefault(nums[i], 0) + 1);
        }

        PriorityQueue<Integer> priorityOrder = new PriorityQueue<>(
                (a, b) -> Integer.compare(elementCount.get(a), elementCount.get(b))
        );

        for (int s : elementCount.keySet()) {
            priorityOrder.offer(s);
            if (priorityOrder.size() > k) {
                priorityOrder.poll();
            }
        }

        int resultSize = Math.min(k, priorityOrder.size());
        int[] result = new int[resultSize];
        for (int i = 0; i < resultSize; i++) {
            result[i] = priorityOrder.poll();
        }
        return result;
    }
}
