
import java.util.*;

class Pair {
    int node;
    long dist;

    Pair(int node, long dist) {
        this.node = node;
        this.dist = dist;
    }
}

class Solution {

    public ArrayList<Integer> shortestPath(
        ArrayList<ArrayList<ArrayList<Integer>>> adj,
        int src, int dest) {

        int V = adj.size();

        // Step 1: Shortest distances from destination
        long[] dist = new long[V + 1];

        Arrays.fill(dist, Long.MAX_VALUE);

        PriorityQueue<Pair> pq =
            new PriorityQueue<>(
                (a, b) -> Long.compare(a.dist, b.dist)
            );

        dist[dest] = 0;
        pq.offer(new Pair(dest, 0));

        while (!pq.isEmpty()) {

            Pair curr = pq.poll();

            int u = curr.node;
            long d = curr.dist;

            if (d != dist[u]) {
                continue;
            }

            for (ArrayList<Integer> edge : adj.get(u - 1)) {

                int v = edge.get(0);
                int w = edge.get(1);

                long newDist = d + w;

                if (newDist < dist[v]) {

                    dist[v] = newDist;

                    pq.offer(new Pair(v, newDist));
                }
            }
        }

        // Step 2: Check if destination is reachable
        ArrayList<Integer> ans = new ArrayList<>();

        if (dist[src] == Long.MAX_VALUE) {
            ans.add(-1);
            return ans;
        }

        // Step 3: Construct lexicographically smallest path
        int curr = src;

        ans.add(curr);

        while (curr != dest) {

            int next = -1;

            // Find smallest valid neighbor
            for (ArrayList<Integer> edge : adj.get(curr - 1)) {

                int v = edge.get(0);
                int w = edge.get(1);

                if (dist[v] != Long.MAX_VALUE &&
                    dist[curr] == (long) w + dist[v]) {

                    if (next == -1 || v < next) {
                        next = v;
                    }
                }
            }

            if (next == -1) {
                ans.clear();
                ans.add(-1);
                return ans;
            }

            curr = next;
            ans.add(curr);
        }

        return ans;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna