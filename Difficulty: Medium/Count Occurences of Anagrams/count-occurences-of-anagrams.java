import java.util.Arrays;

class Solution {
    int search(String pat, String txt) {
        int m = pat.length();
        int n = txt.length();
        if (m > n) {
            return 0;
        }

        int[] patFreq = new int[26];
        int[] winFreq = new int[26];

        for (int i = 0; i < m; i++) {
            patFreq[pat.charAt(i) - 'a']++;
            winFreq[txt.charAt(i) - 'a']++;
        }

        int count = Arrays.equals(patFreq, winFreq) ? 1 : 0;

        for (int i = m; i < n; i++) {
            winFreq[txt.charAt(i) - 'a']++;
            winFreq[txt.charAt(i - m) - 'a']--;

            if (Arrays.equals(patFreq, winFreq)) {
                count++;
            }
        }

        return count;
    }
}