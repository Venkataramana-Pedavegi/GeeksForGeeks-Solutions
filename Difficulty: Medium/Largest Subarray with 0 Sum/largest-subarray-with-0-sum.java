import java.util.HashMap;
import java.util.Map;

class Solution {
    int maxLength(int arr[]) {
        Map<Long, Integer> firstIndex = new HashMap<>();
        long sum = 0;
        int maxLen = 0;

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];

            if (sum == 0) {
                maxLen = Math.max(maxLen, i + 1);
            }

            if (firstIndex.containsKey(sum)) {
                maxLen = Math.max(maxLen, i - firstIndex.get(sum));
            } else {
                firstIndex.put(sum, i);
            }
        }

        return maxLen;
    }
}