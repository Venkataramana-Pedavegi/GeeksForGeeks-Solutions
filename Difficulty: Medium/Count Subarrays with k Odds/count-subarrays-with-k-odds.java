class Solution {
    public int countSubarrays(int[] arr, int k) {
        if (k < 0) {
            return 0;
        }
        return atMost(arr, k) - atMost(arr, k - 1);
    }

    private int atMost(int[] arr, int k) {
        if (k < 0) {
            return 0;
        }

        int left = 0;
        int odds = 0;
        int count = 0;

        for (int right = 0; right < arr.length; right++) {
            if ((arr[right] & 1) == 1) {
                odds++;
            }

            while (odds > k) {
                if ((arr[left] & 1) == 1) {
                    odds--;
                }
                left++;
            }

            count += (right - left + 1);
        }

        return count;
    }
}