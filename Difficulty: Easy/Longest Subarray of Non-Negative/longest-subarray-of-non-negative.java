class Solution {
    public int longestSubarray(int arr[]) {
        int currLen = 0;
        int maxLen = 0;

        for (int x : arr) {
            if (x >= 0) {
                currLen++;
                if (currLen > maxLen) {
                    maxLen = currLen;
                }
            } else {
                currLen = 0;
            }
        }

        return maxLen;
    }
}