
import java.util.Arrays;

class Solution {
    public int minDeletion(String s, int k) {

        int[] freq = new int[26];

        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        Arrays.sort(freq);

        int distinct = 0;
        for (int f : freq) {
            if (f > 0) distinct++;
        }

        int deletions = 0;
        int remove = distinct - k;

        for (int i = 26 - distinct; i < 26 - k; i++) {
            deletions += freq[i];
        }

        return Math.max(0, deletions);
    }
}
