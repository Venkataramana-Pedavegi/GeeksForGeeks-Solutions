import java.util.HashMap;
import java.util.Map;

class Solution {
    public int totalElements(int[] arr) {
        Map<Integer, Integer> freq = new HashMap<>();
        int left = 0;
        int maxLen = 0;

        for (int right = 0; right < arr.length; right++) {
            freq.put(arr[right], freq.getOrDefault(arr[right], 0) + 1);

            while (freq.size() > 2) {
                int leftVal = arr[left];
                int count = freq.get(leftVal) - 1;
                if (count == 0) {
                    freq.remove(leftVal);
                } else {
                    freq.put(leftVal, count);
                }
                left++;
            }

            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }
}