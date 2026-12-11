import java.util.HashMap;
import java.util.Map;

class Solution {
    public int longestSubarray(int[] arr, int k) {
        Map<Long, Integer> prefixSumMap = new HashMap<>();

        long currentSum = 0;
        int maxLength = 0;

        for (int i = 0; i < arr.length; i++) {
            currentSum += arr[i];

            if (currentSum == k) {
                maxLength = i + 1;
            }

            long requiredSum = currentSum - k;
            if (prefixSumMap.containsKey(requiredSum)) {
                int length = i - prefixSumMap.get(requiredSum);
                maxLength = Math.max(maxLength, length);
            }

            if (!prefixSumMap.containsKey(currentSum)) {
                prefixSumMap.put(currentSum, i);
            }
        }

        return maxLength;
    }
}