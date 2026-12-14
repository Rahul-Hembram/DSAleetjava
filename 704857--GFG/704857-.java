
import java.util.*;

class Solution {

    private void dfs(int node, ArrayList<ArrayList<Integer>> adj,
                     Stack<Integer> st, int[] vis) {

        vis[node] = 1;

        for (int it : adj.get(node)) {
            if (vis[it] == 0) {
                dfs(it, adj, st, vis);
            }
        }

        st.push(node);
    }

    private void dfsTranspose(int node,
                              ArrayList<ArrayList<Integer>> transpose,
                              int[] vis, int par, int[] parent, int[] no) {

        vis[node] = 1;
        parent[node] = par;
        no[par]++;

        for (int it : transpose.get(node)) {
            if (vis[it] == 0) {
                dfsTranspose(it, transpose, vis, par, parent, no);
            }
        }
    }

    public int reachableRooms(int n, int[][] gates) {

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] edge : gates) {
            adj.get(edge[0] - 1).add(edge[1] - 1);
        }

        int[] vis = new int[n];
        Stack<Integer> st = new Stack<>();

        // Step 1: DFS finishing order
        for (int i = 0; i < n; i++) {
            if (vis[i] == 0) {
                dfs(i, adj, st, vis);
            }
        }

        // Step 2: Transpose graph
        ArrayList<ArrayList<Integer>> transpose = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            transpose.add(new ArrayList<>());
        }

        for (int[] edge : gates) {
            transpose.get(edge[1] - 1).add(edge[0] - 1);
        }

        Arrays.fill(vis, 0);

        int[] parent = new int[n];
        int[] no = new int[n];

        int par = 0;

        // Step 3: Find SCCs
        while (!st.isEmpty()) {
            int node = st.pop();

            if (vis[node] == 0) {
                dfsTranspose(node, transpose, vis, par, parent, no);
                par++;
            }
        }

        // Step 4: Find SCCs with outgoing edges
        HashSet<Integer>[] adjSCC = new HashSet[par];

        for (int i = 0; i < par; i++) {
            adjSCC[i] = new HashSet<>();
        }

        for (int[] edge : gates) {
            int u = edge[0] - 1;
            int v = edge[1] - 1;

            int p1 = parent[u];
            int p2 = parent[v];

            if (p1 != p2) {
                adjSCC[p1].add(p2);
            }
        }

        // Step 5: Count SCCs with zero outgoing edges
        int count = 0;
        int ans = 0;

        for (int i = 0; i < par; i++) {
            if (adjSCC[i].isEmpty()) {
                count++;
                ans = no[i];
            }
        }

        return count == 1 ? ans : 0;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna