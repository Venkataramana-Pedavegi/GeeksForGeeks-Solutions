import java.util.HashMap;
import java.util.Map;

class Solution {
    public int countAtMostK(int arr[], int k) {
        if (arr == null || arr.length == 0 || k <= 0) {
            return 0;
        }

        Map<Integer, Integer> freq = new HashMap<>();
        int left = 0;
        int distinct = 0;
        int count = 0;

        for (int right = 0; right < arr.length; right++) {
            int val = arr[right];
            int prev = freq.getOrDefault(val, 0);
            if (prev == 0) {
                distinct++;
            }
            freq.put(val, prev + 1);

            while (distinct > k) {
                int leftVal = arr[left];
                int leftFreq = freq.get(leftVal) - 1;
                if (leftFreq == 0) {
                    freq.remove(leftVal);
                    distinct--;
                } else {
                    freq.put(leftVal, leftFreq);
                }
                left++;
            }

            count += (right - left + 1);
        }

        return count;
    }
}