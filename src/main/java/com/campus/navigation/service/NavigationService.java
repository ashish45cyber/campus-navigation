package com.campus.navigation.service;

import com.campus.navigation.graph.*;
import com.campus.navigation.model.*;
import com.campus.navigation.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

/**
 * Core business logic for the campus navigation system.
 *
 * Responsibilities:
 *   1. Build the Graph from database (fresh on each request)
 *   2. Run Dijkstra or BFS algorithm
 *   3. Log navigation results to history
 *   4. Prepare graph data for vis.js frontend
 */
@Service
public class NavigationService {

    @Autowired private LocationRepository   locationRepo;
    @Autowired private PathEdgeRepository   edgeRepo;
    @Autowired private NavHistoryRepository historyRepo;

    // ── Graph Builder ─────────────────────────────────────────────

    /**
     * Constructs a fresh Graph from the current database state.
     * Called before every navigation request so admin changes
     * are immediately reflected in routing results.
     */
    public Graph buildGraph() {
        Graph graph = new Graph();

        // Add all campus locations as nodes
        locationRepo.findAll().forEach(loc ->
            graph.addLocation(loc.getName())
        );

        // Add all paths as bidirectional weighted edges
        edgeRepo.findAll().forEach(edge ->
            graph.addEdge(edge.getFromLocation(),
                          edge.getToLocation(),
                          edge.getDistance())
        );

        return graph;
    }

    // ── Navigation ────────────────────────────────────────────────

    /**
     * Runs a single algorithm (Dijkstra or BFS) and returns the result.
     *
     * @param from      Source location name
     * @param to        Destination location name
     * @param algorithm "Dijkstra" or "BFS"
     */
    public PathResult navigate(String from, String to, String algorithm) {
        Graph      graph  = buildGraph();
        PathResult result;

        if ("BFS".equalsIgnoreCase(algorithm)) {
            result = BFS.findShortestPath(graph, from, to);
        } else {
            result = Dijkstra.findShortestPath(graph, from, to);
        }

        if (result.isFound()) {
            saveToHistory(from, to, algorithm, result);
        }

        return result;
    }

    /**
     * Runs BOTH Dijkstra and BFS and returns a comparison map.
     * Only logs the Dijkstra result (the authoritative shortest path).
     *
     * @param from Source location name
     * @param to   Destination location name
     * @return Map with keys "dijkstra" and "bfs", each holding a PathResult
     */
    public Map<String, PathResult> compare(String from, String to) {
        Graph graph = buildGraph();

        PathResult dijkstraResult = Dijkstra.findShortestPath(graph, from, to);
        PathResult bfsResult      = BFS.findShortestPath(graph, from, to);

        if (dijkstraResult.isFound()) {
            saveToHistory(from, to, "COMPARISON", dijkstraResult);
        }

        // LinkedHashMap to preserve insertion order in JSON
        Map<String, PathResult> results = new LinkedHashMap<>();
        results.put("dijkstra", dijkstraResult);
        results.put("bfs", bfsResult);
        return results;
    }

    // ── Graph Data for Visualization ──────────────────────────────

    /**
     * Prepares graph data in the format expected by vis.js on the frontend.
     *
     * Nodes: { id, label, group, x, y }
     * Edges: { id, from, to, label }
     */
    public Map<String, Object> getGraphData() {
        List<Location> locations = locationRepo.findAll();
        List<PathEdge> edges     = edgeRepo.findAll();

        // Build nodes list
        List<Map<String, Object>> nodes = new ArrayList<>();
        for (Location loc : locations) {
            Map<String, Object> node = new LinkedHashMap<>();
            node.put("id",    loc.getName());
            node.put("label", loc.getName());
            node.put("group", loc.getType());
            node.put("x",     loc.getX());
            node.put("y",     loc.getY());
            nodes.add(node);
        }

        // Build edges list
        List<Map<String, Object>> edgesVis = new ArrayList<>();
        for (PathEdge edge : edges) {
            Map<String, Object> e = new LinkedHashMap<>();
            e.put("id",    edge.getId());
            e.put("from",  edge.getFromLocation());
            e.put("to",    edge.getToLocation());
            e.put("label", edge.getDistance() + "m");
            e.put("distance", edge.getDistance());
            edgesVis.add(e);
        }

        Map<String, Object> data = new LinkedHashMap<>();
        data.put("nodes", nodes);
        data.put("edges", edgesVis);
        return data;
    }

    // ── Helper ────────────────────────────────────────────────────

    private void saveToHistory(String from, String to,
                                String algorithm, PathResult result) {
        NavHistory h = new NavHistory();
        h.setFromLocation(from);
        h.setToLocation(to);
        h.setAlgorithm(algorithm);
        h.setPathTaken(String.join(" → ", result.getPath()));
        h.setTotalDistance(result.getTotalDistance());
        h.setComputationTimeNs(result.getComputationTimeNs());
        historyRepo.save(h);
    }
}
