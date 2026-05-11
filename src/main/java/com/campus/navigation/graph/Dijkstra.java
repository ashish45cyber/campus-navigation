package com.campus.navigation.graph;

import java.util.*;

/**
 * ═══════════════════════════════════════════════════════════════════
 *  DIJKSTRA'S SHORTEST PATH ALGORITHM
 * ═══════════════════════════════════════════════════════════════════
 *
 *  PURPOSE: Find the path with MINIMUM TOTAL DISTANCE between
 *           two campus locations (optimal for real navigation).
 *
 *  TIME  COMPLEXITY: O((V + E) log V)
 *    └─ V = number of locations, E = number of paths
 *    └─ log V factor comes from PriorityQueue (min-heap) operations
 *
 *  SPACE COMPLEXITY: O(V)
 *    └─ dist[] map, prev[] map, visited set, priority queue
 *
 *  KEY DATA STRUCTURES USED:
 *    • PriorityQueue<NodeDistance> — Min-Heap for greedy node selection
 *    • HashMap<String, Integer>    — Distance table (dist[])
 *    • HashMap<String, String>     — Previous node map for path rebuild
 *    • HashSet<String>             — Visited/settled nodes
 *
 *  HOW IT WORKS:
 *    1. Set dist[source] = 0, all others = ∞
 *    2. Push source into min-heap
 *    3. While heap is not empty:
 *       a. Extract node u with minimum dist[u]
 *       b. If u == destination → done (early exit)
 *       c. For each neighbor v of u:
 *          If dist[u] + weight(u,v) < dist[v]:
 *            Update dist[v] and push v into heap
 *    4. Backtrack via prev[] to reconstruct path
 *
 *  WHY BETTER THAN BFS FOR CAMPUS NAVIGATION?
 *    BFS treats all edges as equal (1 unit). Dijkstra respects actual
 *    distances, so it finds the truly shortest walking path.
 * ═══════════════════════════════════════════════════════════════════
 */
public class Dijkstra {

    /**
     * Internal node used in the PriorityQueue (min-heap).
     * Comparable by distance so the heap always extracts the minimum.
     */
    private static class NodeDistance implements Comparable<NodeDistance> {
        final String node;
        final int    distance;

        NodeDistance(String node, int distance) {
            this.node     = node;
            this.distance = distance;
        }

        @Override
        public int compareTo(NodeDistance other) {
            // Min-heap: smaller distance = higher priority
            return Integer.compare(this.distance, other.distance);
        }
    }

    // ── Algorithm Entry Point ──────────────────────────────────────

    /**
     * Finds the shortest weighted path between two campus locations.
     *
     * @param graph       The campus graph (adjacency list)
     * @param source      Name of starting location
     * @param destination Name of target location
     * @return PathResult containing the path, total distance, and timing
     */
    public static PathResult findShortestPath(Graph graph,
                                               String source,
                                               String destination) {
        long startTime = System.nanoTime();

        // ── STEP 1: Initialization ────────────────────────────────
        Map<String, Integer> dist    = new HashMap<>();  // distance table
        Map<String, String>  prev    = new HashMap<>();  // path tracker
        Set<String>          visited = new HashSet<>();  // settled nodes
        PriorityQueue<NodeDistance> minHeap = new PriorityQueue<>();

        // Set all distances to "infinity"
        for (String loc : graph.getAllLocations()) {
            dist.put(loc, Integer.MAX_VALUE);
        }

        // Distance to source is 0; push it into the heap
        dist.put(source, 0);
        minHeap.offer(new NodeDistance(source, 0));

        // ── STEP 2: Main Loop ─────────────────────────────────────
        while (!minHeap.isEmpty()) {

            // Extract the node with the smallest known distance
            NodeDistance current = minHeap.poll();
            String u = current.node;

            // Skip if already settled (stale duplicate in heap)
            if (visited.contains(u)) continue;
            visited.add(u);

            // Early termination: reached the destination
            if (u.equals(destination)) break;

            // ── STEP 3: Edge Relaxation ───────────────────────────
            for (Graph.EdgeNode neighbor : graph.getNeighbors(u)) {
                if (visited.contains(neighbor.destination)) continue;

                // Candidate distance through u
                int newDist = dist.get(u) + neighbor.weight;

                // Relaxation: update if shorter path found
                if (newDist < dist.getOrDefault(neighbor.destination, Integer.MAX_VALUE)) {
                    dist.put(neighbor.destination, newDist);
                    prev.put(neighbor.destination, u); // track path
                    minHeap.offer(new NodeDistance(neighbor.destination, newDist));
                }
            }
        }

        long endTime = System.nanoTime();

        // ── STEP 4: Build Result ──────────────────────────────────
        PathResult result = new PathResult();
        result.setAlgorithm("Dijkstra");
        result.setComputationTimeNs(endTime - startTime);

        // Check if destination was reachable
        if (!dist.containsKey(destination) ||
            dist.get(destination) == Integer.MAX_VALUE) {
            result.setFound(false);
            result.setMessage("No path found between \"" + source +
                              "\" and \"" + destination + "\"");
            return result;
        }

        // ── STEP 5: Reconstruct Path ──────────────────────────────
        // Backtrack from destination to source via prev[] map
        List<String> path    = new ArrayList<>();
        String       current = destination;
        while (current != null) {
            path.add(0, current); // prepend to reverse the backtrack
            current = prev.get(current);
        }

        result.setFound(true);
        result.setPath(path);
        result.setTotalDistance((int) dist.get(destination));
        result.setTotalHops(path.size() - 1);
        return result;
    }
}
