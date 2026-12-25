class Solution {
    private static final long MOD = 1_000_000_007L;

    public int countSubarray(int[] arr, int k) {
        long n = arr.length;
        long total = n * (n + 1) / 2;

        long run = 0;
        long validSubarrays = 0;

        for (int val : arr) {
            if (val <= k) {
                run++;
                validSubarrays += run;
            } else {
                run = 0;
            }
        }

        long ans = (total - validSubarrays) % MOD;
        return (int) ans;
    }
}