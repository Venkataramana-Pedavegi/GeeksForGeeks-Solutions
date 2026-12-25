import java.util.HashMap;
import java.util.Map;

class Solution {
    public int KOneSubstr(String s, int k) {
        Map<Integer, Integer> prefixCount = new HashMap<>();
        prefixCount.put(0, 1);

        int ones = 0;
        int ans = 0;

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '1') {
                ones++;
            }
            ans += prefixCount.getOrDefault(ones - k, 0);
            prefixCount.put(ones, prefixCount.getOrDefault(ones, 0) + 1);
        }

        return ans;
    }
}