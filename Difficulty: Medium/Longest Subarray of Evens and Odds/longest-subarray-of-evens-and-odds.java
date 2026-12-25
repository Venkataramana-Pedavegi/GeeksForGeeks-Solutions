class Solution {
    public static int maxEvenOdd(int[] arr) {
        if (arr == null || arr.length == 0) {
            return 0;
        }

        int currLen = 1;
        int maxLen = 1;

        for (int i = 1; i < arr.length; i++) {
            boolean prevEven = (arr[i - 1] & 1) == 0;
            boolean currEven = (arr[i] & 1) == 0;

            if (prevEven != currEven) {
                currLen++;
                maxLen = Math.max(maxLen, currLen);
            } else {
                currLen = 1;
            }
        }

        return maxLen;
    }
}