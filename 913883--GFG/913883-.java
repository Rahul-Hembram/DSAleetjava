
class Solution {

    public int longestCycle(ArrayList<ArrayList<Integer>> adj) {

        int n = adj.size();
        int[] time = new int[n];

        int timer = 1;
        int ans = -1;

        for (int i = 0; i < n; i++) {

            if (time[i] != 0) continue;

            int curr = i;
            int startTime = timer;

            while (curr != -1 && time[curr] == 0) {

                time[curr] = timer++;

                if (adj.get(curr).isEmpty()) {
                    curr = -1;
                } else {
                    curr = adj.get(curr).get(0);
                }
            }

            // Check whether we entered a cycle
            if (curr != -1 && time[curr] >= startTime) {

                int len = timer - time[curr];
                ans = Math.max(ans, len);
            }
        }

        return ans;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna