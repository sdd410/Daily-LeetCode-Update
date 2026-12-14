class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        Map<Integer, Integer> elementCount = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            elementCount.put(nums[i], elementCount.getOrDefault(nums[i], 0) + 1);
        }

        PriorityQueue<Integer> priorityOrder = new PriorityQueue<>((a,b) -> Integer.compare(elementCount.get(a), elementCount.get(b)));

        for (int s : elementCount.keySet()) {
            priorityOrder.offer(s);
            if (priorityOrder.size() > k) {
                priorityOrder.poll();
            }
        }

        int[] result = new int[k];
        for (int i = 0; i < k; i++) {
            result[i] = priorityOrder.poll();
        }
        return result;

    }
}