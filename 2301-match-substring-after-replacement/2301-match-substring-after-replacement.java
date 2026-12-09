
class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {

        boolean[][] canReplace = new boolean[62][62];

        for (char[] mapping : mappings) {
            int oldChar = getId(mapping[0]);
            int newChar = getId(mapping[1]);

            canReplace[oldChar][newChar] = true;
        }

        int n = s.length();
        int m = sub.length();

        for (int i = 0; i <= n - m; i++) {

            boolean match = true;

            for (int j = 0; j < m; j++) {

                char a = sub.charAt(j);
                char b = s.charAt(i + j);

                if (a != b &&
                    !canReplace[getId(a)][getId(b)]) {
                    match = false;
                    break;
                }
            }

            if (match) {
                return true;
            }
        }

        return false;
    }

    private int getId(char c) {
        if (c >= 'a' && c <= 'z') {
            return c - 'a';
        }

        if (c >= 'A' && c <= 'Z') {
            return c - 'A' + 26;
        }

        return c - '0' + 52;
    }
}
