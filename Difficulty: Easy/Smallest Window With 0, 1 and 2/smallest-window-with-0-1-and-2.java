class Solution {
    public int smallestSubstring(String s) {
        int last0 = -1, last1 = -1, last2 = -1;
        int ans = Integer.MAX_VALUE;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '0') {
                last0 = i;
            } else if (c == '1') {
                last1 = i;
            } else {
                last2 = i;
            }

            if (last0 != -1 && last1 != -1 && last2 != -1) {
                int minLast = Math.min(last0, Math.min(last1, last2));
                ans = Math.min(ans, i - minLast + 1);
            }
        }

        return ans == Integer.MAX_VALUE ? -1 : ans;
    }
}