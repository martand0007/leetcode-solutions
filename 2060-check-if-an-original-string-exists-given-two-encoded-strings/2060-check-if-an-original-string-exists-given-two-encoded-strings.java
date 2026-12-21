
import java.util.*;

class Solution {
    String s1, s2;
    Set<String> visited = new HashSet<>();

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;

        return dfs(0, 0, 0);
    }

    boolean dfs(int i, int j, int diff) {

        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        String key = i + "," + j + "," + diff;

        if (visited.contains(key)) return false;

        // Read numbers from s1
        int num = 0;
        for (int k = i; k < Math.min(i + 3, s1.length()); k++) {
            if (!Character.isDigit(s1.charAt(k))) break;

            num = num * 10 + (s1.charAt(k) - '0');

            if (dfs(k + 1, j, diff + num)) return true;
        }

        // Read numbers from s2
        num = 0;
        for (int k = j; k < Math.min(j + 3, s2.length()); k++) {
            if (!Character.isDigit(s2.charAt(k))) break;

            num = num * 10 + (s2.charAt(k) - '0');

            if (dfs(i, k + 1, diff - num)) return true;
        }

        // Match letters
        if (diff == 0 && i < s1.length() && j < s2.length()
                && s1.charAt(i) == s2.charAt(j)
                && dfs(i + 1, j + 1, 0)) {
            return true;
        }

        // s1 has extra wildcard characters
        if (diff > 0 && j < s2.length()
                && !Character.isDigit(s2.charAt(j))
                && dfs(i, j + 1, diff - 1)) {
            return true;
        }

        // s2 has extra wildcard characters
        if (diff < 0 && i < s1.length()
                && !Character.isDigit(s1.charAt(i))
                && dfs(i + 1, j, diff + 1)) {
            return true;
        }

        visited.add(key);
        return false;
    }
}
