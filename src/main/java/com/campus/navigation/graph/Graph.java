package com.campus.navigation.graph;

import java.util.*;

/**
 * ═══════════════════════════════════════════════════════════════════
 *  GRAPH DATA STRUCTURE — Adjacency List
 * ═══════════════════════════════════════════════════════════════════
 *
 *  Represents the campus map as an undirected weighted graph:
 *    • Nodes  = Campus locations (Library, Canteen, Hostel A, ...)
 *    • Edges  = Walkable paths with distance weights (in meters)
 *
 *  Internal representation:
 *    HashMap<String, List<EdgeNode>>
 *      Key   → location name
 *      Value → list of neighboring locations with edge weights
 *
 *  Why Adjacency List over Adjacency Matrix?
 *    ✔ Space: O(V + E)  vs  O(V²) for matrix
 *    ✔ Faster neighbor iteration (only actual neighbors, not all V)
 *    ✔ Better for sparse graphs (campus maps are sparse)
 * ═══════════════════════════════════════════════════════════════════
 */
public class Graph {

    /**
     * Represents a directed edge to a neighbor node.
     * Used as entries in each location's adjacency list.
     */
    public static class EdgeNode {
        public final String destination; // target location name
        public final int    weight;      // distance in meters

        public EdgeNode(String destination, int weight) {
            this.destination = destination;
            this.weight      = weight;
        }

        @Override
        public String toString() {
            return destination + "(" + weight + "m)";
        }
    }

    // Core adjacency list: location name → list of outgoing edges
    private final Map<String, List<EdgeNode>> adjacencyList = new HashMap<>();

    // ── Public API ────────────────────────────────────────────────

    /**
     * Adds a campus location as a node in the graph.
     * If already exists, does nothing (idempotent).
     */
    public void addLocation(String name) {
        adjacencyList.putIfAbsent(name, new ArrayList<>());
    }

    /**
     * Adds a BIDIRECTIONAL weighted edge between two locations.
     * Both directions are stored so paths can be traversed either way.
     *
     * @param from     Source location name
     * @param to       Destination location name
     * @param distance Walking distance in meters
     */
    public void addEdge(String from, String to, int distance) {
        adjacencyList.computeIfAbsent(from, k -> new ArrayList<>())
                     .add(new EdgeNode(to, distance));
        adjacencyList.computeIfAbsent(to, k -> new ArrayList<>())
                     .add(new EdgeNode(from, distance)); // reverse direction
    }

    /**
     * Returns all neighbors (edges) reachable from a given location.
     * Used by Dijkstra and BFS to explore the graph.
     */
    public List<EdgeNode> getNeighbors(String location) {
        return adjacencyList.getOrDefault(location, Collections.emptyList());
    }

    /**
     * Returns an unmodifiable view of all location names (node set).
     */
    public Set<String> getAllLocations() {
        return Collections.unmodifiableSet(adjacencyList.keySet());
    }

    /**
     * Checks if a location exists in the graph.
     */
    public boolean hasLocation(String name) {
        return adjacencyList.containsKey(name);
    }

    /** Total number of nodes (locations). */
    public int getNodeCount() {
        return adjacencyList.size();
    }

    /** Total number of directed edges (each bidirectional path = 2). */
    public int getEdgeCount() {
        return adjacencyList.values().stream().mapToInt(List::size).sum();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Campus Graph:\n");
        adjacencyList.forEach((loc, neighbors) ->
            sb.append("  ").append(loc).append(" → ").append(neighbors).append("\n")
        );
        return sb.toString();
    }
}
