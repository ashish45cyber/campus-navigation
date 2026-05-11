package com.campus.navigation.graph;

import java.util.*;

/**
 * ═══════════════════════════════════════════════════════════════════
 *  BREADTH-FIRST SEARCH (BFS) — Shortest Path Algorithm
 * ═══════════════════════════════════════════════════════════════════
 *
 *  PURPOSE: Find the path with the FEWEST STOPS (hops) between
 *           two campus locations. BFS does NOT consider distances.
 *
 *  TIME  COMPLEXITY: O(V + E)
 *    └─ V = number of locations, E = number of paths
 *    └─ Every node and edge visited at most once
 *
 *  SPACE COMPLEXITY: O(V)
 *    └─ Queue, visited set, and parent map all proportional to V
 *
 *  KEY DATA STRUCTURES USED:
 *    • Queue<String> (LinkedList) — FIFO queue for level-by-level traversal
 *    • HashSet<String>            — Visited set to prevent revisiting
 *    • HashMap<String, String>    — Parent map for path reconstruction
 *
 *  HOW IT WORKS:
 *    1. Enqueue source, mark as visited
 *    2. While queue is not empty:
 *       a. Dequeue node u
 *       b. If u == destination → done
 *       c. For each unvisited neighbor v:
 *          - Mark v visited, set parent[v] = u, enqueue v
 *    3. Backtrack via parent[] to reconstruct path
 *
 *  BFS vs DIJKSTRA — KEY DIFFERENCE:
 *    BFS explores layer by layer (equal edge weight assumption).
 *    → Guarantees fewest stops, but NOT shortest distance.
 *    → May return a path like:  A → B → D  (2 hops, 500m)
 *    → Dijkstra might return:   A → C → D  (2 hops, 300m)
 *    → Or even:                 A → B → C → D (3 hops, 250m)
 *
 *  This is why comparing both algorithms is useful!
 * ═══════════════════════════════════════════════════════════════════
 */
public class BFS {

    /**
     * Finds the path with fewest intermediate stops (hops).
     *
     * @param graph       The campus graph
     * @param source      Name of starting location
     * @param destination Name of target location
     * @return PathResult with path (minimum hops) and actual distance
     */
    public static PathResult findShortestPath(Graph graph,
                                               String source,
                                               String destination) {
        long startTime = System.nanoTime();

        // ── STEP 1: Initialization ────────────────────────────────
        Queue<String>        queue   = new LinkedList<>(); // FIFO queue
        Set<String>          visited = new HashSet<>();    // prevent cycles
        Map<String, String>  parent  = new HashMap<>();   // path tracker

        queue.add(source);
        visited.add(source);
        parent.put(source, null); // source has no parent

        boolean found = false;

        // ── STEP 2: BFS Traversal ─────────────────────────────────
        // Process nodes level by level — each level = 1 more hop from source
        while (!queue.isEmpty()) {
            String current = queue.poll(); // dequeue front of FIFO

            // Check if we reached the destination
            if (current.equals(destination)) {
                found = true;
                break;
            }

            // ── STEP 3: Explore Unvisited Neighbors ───────────────
            for (Graph.EdgeNode neighbor : graph.getNeighbors(current)) {
                if (!visited.contains(neighbor.destination)) {
                    visited.add(neighbor.destination);
                    parent.put(neighbor.destination, current); // track path
                    queue.add(neighbor.destination);           // enqueue for later
                }
            }
        }

        long endTime = System.nanoTime();

        PathResult result = new PathResult();
        result.setAlgorithm("BFS");
        result.setComputationTimeNs(endTime - startTime);

        if (!found) {
            result.setFound(false);
            result.setMessage("No path found between \"" + source +
                              "\" and \"" + destination + "\"");
            return result;
        }

        // ── STEP 4: Reconstruct Path ──────────────────────────────
        // Backtrack from destination to source using parent map
        List<String> path = new ArrayList<>();
        String curr = destination;
        while (curr != null) {
            path.add(0, curr); // prepend to reverse backtrack order
            curr = parent.get(curr);
        }

        // ── STEP 5: Calculate Actual Distance of BFS Path ─────────
        // BFS didn't optimize for distance — compute it post-hoc
        // so we can compare with Dijkstra's optimal distance.
        int totalDistance = calculateActualDistance(graph, path);

        result.setFound(true);
        result.setPath(path);
        result.setTotalDistance(totalDistance);
        result.setTotalHops(path.size() - 1);
        return result;
    }

    /**
     * Calculates the total walking distance (in meters) for a given path.
     * Used to show how BFS path compares to Dijkstra's in cost.
     *
     * @param graph Campus graph (to look up edge weights)
     * @param path  Ordered list of locations representing the path
     * @return Total distance in meters
     */
    private static int calculateActualDistance(Graph graph, List<String> path) {
        int total = 0;
        for (int i = 0; i < path.size() - 1; i++) {
            String from = path.get(i);
            String to   = path.get(i + 1);

            // Find the edge weight between consecutive nodes
            for (Graph.EdgeNode edge : graph.getNeighbors(from)) {
                if (edge.destination.equals(to)) {
                    total += edge.weight;
                    break;
                }
            }
        }
        return total;
    }
}
