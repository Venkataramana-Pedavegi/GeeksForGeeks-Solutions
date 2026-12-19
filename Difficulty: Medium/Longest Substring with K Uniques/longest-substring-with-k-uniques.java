class Solution {
    public int longestKSubstr(String s, int k) {
        int[] freq = new int[26];
        int left = 0;
        int distinct = 0;
        int maxLen = -1;

        for (int right = 0; right < s.length(); right++) {
            int rIdx = s.charAt(right) - 'a';
            if (freq[rIdx] == 0) {
                distinct++;
            }
            freq[rIdx]++;

            while (distinct > k) {
                int lIdx = s.charAt(left) - 'a';
                freq[lIdx]--;
                if (freq[lIdx] == 0) {
                    distinct--;
                }
                left++;
            }

            if (distinct == k) {
                maxLen = Math.max(maxLen, right - left + 1);
            }
        }

        return maxLen;
    }
}