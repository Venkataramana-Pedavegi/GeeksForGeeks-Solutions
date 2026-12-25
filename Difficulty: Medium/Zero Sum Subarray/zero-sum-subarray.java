import java.util.HashSet;
import java.util.Set;

class Solution {
    static boolean subArrayExists(int arr[]) {
        Set<Long> seen = new HashSet<>();
        long prefixSum = 0;

        for (int x : arr) {
            prefixSum += x;
            if (prefixSum == 0 || seen.contains(prefixSum)) {
                return true;
            }
            seen.add(prefixSum);
        }

        return false;
    }
}