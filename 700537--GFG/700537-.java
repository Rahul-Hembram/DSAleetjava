import java.util.*;

class Solution {

    public int isEulerCircuit(ArrayList<ArrayList<Integer>> adj) {

        int V = adj.size();

        int[] degree = new int[V];
        boolean[] visited = new boolean[V];

        int node = -1;
        int odddegree = 0;

        // Calculate degree of each vertex
        for (int i = 0; i < V; i++) {
            degree[i] = adj.get(i).size();

            if (degree[i] > 0) {
                node = i;
            }

            if (degree[i] % 2 != 0) {
                odddegree++;
            }
        }

        // No edges: Euler circuit exists
        if (node == -1) {
            return 2;
        }

        // Check connectivity
        DFS(node, adj, visited);

        for (int i = 0; i < V; i++) {
            if (degree[i] > 0 && !visited[i]) {
                return 0;
            }
        }

        // Check Euler circuit or Euler path
        if (odddegree == 0) {
            return 2;
        }
        else if (odddegree == 2) {
            return 1;
        }

        return 0;
    }

    public void DFS(int node,
                    ArrayList<ArrayList<Integer>> adj,
                    boolean[] visited) {

        visited[node] = true;

        for (int next : adj.get(node)) {
            if (!visited[next]) {
                DFS(next, adj, visited);
            }
        }
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna