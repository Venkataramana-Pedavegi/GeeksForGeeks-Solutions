class Solution {
    public static int subArraySum(int[] arr, int k) {
        java.util.Map<Long, Integer> prefixSumCount = new java.util.HashMap<>();
        prefixSumCount.put(0L, 1);

        long currentSum = 0;
        int count = 0;

        for (int num : arr) {
            currentSum += num;

            long target = currentSum - k;
            if (prefixSumCount.containsKey(target)) {
                count += prefixSumCount.get(target);
            }

            prefixSumCount.put(currentSum, prefixSumCount.getOrDefault(currentSum, 0) + 1);
        }

        return count;
    }
}