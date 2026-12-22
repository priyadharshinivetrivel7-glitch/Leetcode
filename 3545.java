
import java.util.Arrays;

class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }

        int[] arr = new int[26];
        int count = 0;

        for (int f : freq) {
            if (f > 0) {
                arr[count++] = f;
            }
        }

        Arrays.sort(arr, 0, count);

        int deletions = 0;

        for (int i = 0; i < count - k; i++) {
            deletions += arr[i];
        }

        return deletions;
    }
}
