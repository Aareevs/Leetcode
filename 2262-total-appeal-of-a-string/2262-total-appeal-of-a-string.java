class Solution {
    public long appealSum(String s) {
        int[] last = new int[26];
        long ans = 0, sum = 0;

        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'a';
            sum += i + 1 - last[c];
            last[c] = i + 1;
            ans += sum;
        }

        return ans;
    }
}