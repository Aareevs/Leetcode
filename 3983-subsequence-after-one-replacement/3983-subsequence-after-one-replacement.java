class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        if (n > m) {
            return false;
        }

        int[] prefix = new int[m];
        int[] suffix = new int[m];

        int i = 0;

        for (int j = 0; j < m; j++) {
            if (i < n && s.charAt(i) == t.charAt(j)) {
                i++;
            }
            prefix[j] = i;
        }

        i = 0;

        for (int j = m - 1; j >= 0; j--) {
            if (i < n && s.charAt(n - 1 - i) == t.charAt(j)) {
                i++;
            }
            suffix[j] = i;
        }

        if (prefix[m - 1] == n) {
            return true;
        }

        for (int j = 0; j < m; j++) {
            int left = (j == 0) ? 0 : prefix[j - 1];
            int right = (j == m - 1) ? 0 : suffix[j + 1];

            if (left + right >= n - 1) {
                return true;
            }
        }

        return false;
    }
}