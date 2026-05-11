package com.campus.navigation.controller;

import com.campus.navigation.graph.PathResult;
import com.campus.navigation.model.*;
import com.campus.navigation.repository.*;
import com.campus.navigation.service.NavigationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

/**
 * REST API Controller — all endpoints for the campus navigation system.
 *
 * Base URL: /api
 *
 * Endpoints:
 *   GET  /api/graph-data         → vis.js graph data
 *   GET  /api/locations          → all campus locations
 *   POST /api/locations          → add a location
 *   DELETE /api/locations/{id}   → remove a location
 *   GET  /api/edges              → all campus paths
 *   POST /api/edges              → add a path
 *   DELETE /api/edges/{id}       → remove a path
 *   POST /api/navigate           → find shortest path
 *   POST /api/compare            → compare Dijkstra vs BFS
 *   GET  /api/history            → navigation log
 *   DELETE /api/history          → clear all history
 */
@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class NavigationController {

    @Autowired private NavigationService   navService;
    @Autowired private LocationRepository  locationRepo;
    @Autowired private PathEdgeRepository  edgeRepo;
    @Autowired private NavHistoryRepository historyRepo;

    // ── Graph Data ────────────────────────────────────────────────

    @GetMapping("/graph-data")
    public ResponseEntity<Map<String, Object>> getGraphData() {
        return ResponseEntity.ok(navService.getGraphData());
    }

    // ── Locations (Nodes) ─────────────────────────────────────────

    @GetMapping("/locations")
    public ResponseEntity<List<Location>> getLocations() {
        return ResponseEntity.ok(locationRepo.findAll());
    }

    @PostMapping("/locations")
    public ResponseEntity<?> addLocation(@RequestBody Location location) {
        if (location.getName() == null || location.getName().isBlank()) {
            return ResponseEntity.badRequest().body("Location name is required.");
        }
        if (locationRepo.existsByName(location.getName())) {
            return ResponseEntity.badRequest()
                .body("Location already exists: " + location.getName());
        }
        return ResponseEntity.ok(locationRepo.save(location));
    }

    @DeleteMapping("/locations/{id}")
    public ResponseEntity<?> deleteLocation(@PathVariable Long id) {
        if (!locationRepo.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        locationRepo.deleteById(id);
        return ResponseEntity.ok(Map.of("message", "Location deleted"));
    }

    // ── Edges (Paths) ─────────────────────────────────────────────

    @GetMapping("/edges")
    public ResponseEntity<List<PathEdge>> getEdges() {
        return ResponseEntity.ok(edgeRepo.findAll());
    }

    @PostMapping("/edges")
    public ResponseEntity<?> addEdge(@RequestBody PathEdge edge) {
        if (edge.getFromLocation() == null || edge.getToLocation() == null) {
            return ResponseEntity.badRequest().body("Both locations are required.");
        }
        if (edge.getDistance() <= 0) {
            return ResponseEntity.badRequest().body("Distance must be greater than 0.");
        }
        return ResponseEntity.ok(edgeRepo.save(edge));
    }

    @DeleteMapping("/edges/{id}")
    public ResponseEntity<?> deleteEdge(@PathVariable Long id) {
        if (!edgeRepo.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        edgeRepo.deleteById(id);
        return ResponseEntity.ok(Map.of("message", "Path deleted"));
    }

    // ── Navigation ────────────────────────────────────────────────

    /**
     * Finds the shortest path using the specified algorithm.
     * Body: { "from": "Main Gate", "to": "Library", "algorithm": "Dijkstra" }
     */
    @PostMapping("/navigate")
    public ResponseEntity<PathResult> navigate(@RequestBody Map<String, String> body) {
        String from      = body.get("from");
        String to        = body.get("to");
        String algorithm = body.getOrDefault("algorithm", "Dijkstra");

        if (from == null || to == null || from.isBlank() || to.isBlank()) {
            PathResult err = new PathResult();
            err.setFound(false);
            err.setMessage("Please select both a source and destination.");
            return ResponseEntity.badRequest().body(err);
        }

        return ResponseEntity.ok(navService.navigate(from, to, algorithm));
    }

    /**
     * Runs both Dijkstra and BFS and returns comparison results.
     * Body: { "from": "Main Gate", "to": "Library" }
     */
    @PostMapping("/compare")
    public ResponseEntity<Map<String, PathResult>> compare(
            @RequestBody Map<String, String> body) {
        String from = body.get("from");
        String to   = body.get("to");
        return ResponseEntity.ok(navService.compare(from, to));
    }

    // ── History ───────────────────────────────────────────────────

    @GetMapping("/history")
    public ResponseEntity<List<NavHistory>> getHistory() {
        return ResponseEntity.ok(historyRepo.findAllByOrderByTimestampDesc());
    }

    @DeleteMapping("/history")
    public ResponseEntity<?> clearHistory() {
        historyRepo.deleteAll();
        return ResponseEntity.ok(Map.of("message", "History cleared"));
    }
}
