class Solution {
    public int countSubarray(int[] arr, int l, int r) {
        return (int) (atMost(arr, r) - atMost(arr, l - 1));
    }

    private long atMost(int[] arr, long maxSum) {
        if (maxSum < 0) {
            return 0;
        }

        long sum = 0;
        long ans = 0;
        int left = 0;

        for (int right = 0; right < arr.length; right++) {
            sum += arr[right];

            while (sum > maxSum) {
                sum -= arr[left];
                left++;
            }

            ans += (right - left + 1);
        }

        return ans;
    }
}