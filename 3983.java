
import java.util.Arrays;

class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int m = s.length();
        int n = t.length();

        if (m > n) return false;

        int[] left = new int[m];
        int[] right = new int[m];

        Arrays.fill(left, -1);
        Arrays.fill(right, -1);

        int j = 0;

        // Prefix matching
        for (int i = 0; i < m; i++) {
            while (j < n && s.charAt(i) != t.charAt(j)) {
                j++;
            }

            if (j < n) {
                left[i] = j;
                j++;
            } else {
                break;
            }
        }

        // Suffix matching
        j = n - 1;

        for (int i = m - 1; i >= 0; i--) {
            while (j >= 0 && s.charAt(i) != t.charAt(j)) {
                j--;
            }

            if (j >= 0) {
                right[i] = j;
                j--;
            } else {
                break;
            }
        }

        // Already a subsequence
        if (left[m - 1] != -1) {
            return true;
        }

        // Try replacing each character once
        for (int i = 0; i < m; i++) {
            int l = (i == 0) ? -1 : left[i - 1];
            int r = (i == m - 1) ? n : right[i + 1];

            if ((i == 0 || l != -1) &&
                (i == m - 1 || r != -1) &&
                l + 1 < r) {
                return true;
            }
        }

        return false;
    }
}
