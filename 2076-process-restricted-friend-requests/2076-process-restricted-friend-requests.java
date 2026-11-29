class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        int[] parent = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] ans = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int u = requests[i][0];
            int v = requests[i][1];

            int pu = find(parent, u);
            int pv = find(parent, v);

            boolean possible = true;

            for (int[] r : restrictions) {
                int a = find(parent, r[0]);
                int b = find(parent, r[1]);

                if ((pu == a && pv == b) || (pu == b && pv == a)) {
                    possible = false;
                    break;
                }
            }

            if (possible) {
                parent[pv] = pu;
                ans[i] = true;
            }
        }

        return ans;
    }

    int find(int[] parent, int x) {
        if (parent[x] == x)
            return x;

        return parent[x] = find(parent, parent[x]);
    }
}