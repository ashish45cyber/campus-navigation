package com.campus.navigation.graph;

import java.util.List;

/**
 * Data Transfer Object returned by Dijkstra and BFS algorithms.
 * Contains the path, cost metrics, and timing information.
 * Serialized to JSON and sent to the frontend.
 */
public class PathResult {

    private boolean      found;
    private List<String> path;
    private int          totalDistance;
    private int          totalHops;
    private String       algorithm;
    private long         computationTimeNs;
    private String       message;

    // ── Getters ───────────────────────────────────────────────────
    public boolean      isFound()             { return found; }
    public List<String> getPath()             { return path; }
    public int          getTotalDistance()    { return totalDistance; }
    public int          getTotalHops()        { return totalHops; }
    public String       getAlgorithm()        { return algorithm; }
    public long         getComputationTimeNs(){ return computationTimeNs; }
    public String       getMessage()          { return message; }

    /** Computation time in microseconds (for display in frontend) */
    public double getComputationTimeUs()      { return computationTimeNs / 1000.0; }

    // ── Setters ───────────────────────────────────────────────────
    public void setFound(boolean found)                        { this.found = found; }
    public void setPath(List<String> path)                     { this.path = path; }
    public void setTotalDistance(int totalDistance)            { this.totalDistance = totalDistance; }
    public void setTotalHops(int totalHops)                    { this.totalHops = totalHops; }
    public void setAlgorithm(String algorithm)                 { this.algorithm = algorithm; }
    public void setComputationTimeNs(long computationTimeNs)   { this.computationTimeNs = computationTimeNs; }
    public void setMessage(String message)                     { this.message = message; }
}
