class Solution {
    public int substrCount(String s, int k) {
        int n = s.length();
        if (k <= 0 || k > n) {
            return 0;
        }

        int[] freq = new int[26];
        int distinct = 0;
        int count = 0;
        int left = 0;

        for (int right = 0; right < n; right++) {
            int rIdx = s.charAt(right) - 'a';
            if (freq[rIdx] == 0) {
                distinct++;
            }
            freq[rIdx]++;

            if (right - left + 1 > k) {
                int lIdx = s.charAt(left) - 'a';
                freq[lIdx]--;
                if (freq[lIdx] == 0) {
                    distinct--;
                }
                left++;
            }

            if (right - left + 1 == k && distinct == k - 1) {
                count++;
            }
        }

        return count;
    }
}