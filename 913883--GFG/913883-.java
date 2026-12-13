
class Solution {

    public int longestCycle(ArrayList<ArrayList<Integer>> adj) {

        int v = adj.size();
        int res = -1;

        for (int i = 0; i < v; i++) {

            boolean[] vis = new boolean[v];

            int p = i, c = 0;
            boolean de = false;

            while (!vis[p]) {

                vis[p] = true;
                c++;

                if (!adj.get(p).isEmpty()) {
                    p = adj.get(p).get(0);
                } 
                else {
                    de = true;
                    break;
                }
            }

            if (!de && p == i) {
                res = Math.max(res, c);
            }
        }

        return res;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna