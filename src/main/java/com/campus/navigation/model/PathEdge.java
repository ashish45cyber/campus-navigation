package com.campus.navigation.model;

import jakarta.persistence.*;

/**
 * Represents a walkable path between two campus locations — an EDGE in the graph.
 * All paths are bidirectional (undirected). Distance stored in meters.
 */
@Entity
@Table(name = "path_edges")
public class PathEdge {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String fromLocation;

    @Column(nullable = false)
    private String toLocation;

    private int distance;

    // ── Constructors ──────────────────────────────────────────────
    public PathEdge() {}

    public PathEdge(Long id, String fromLocation, String toLocation, int distance) {
        this.id           = id;
        this.fromLocation = fromLocation;
        this.toLocation   = toLocation;
        this.distance     = distance;
    }

    // ── Getters ───────────────────────────────────────────────────
    public Long   getId()            { return id; }
    public String getFromLocation()  { return fromLocation; }
    public String getToLocation()    { return toLocation; }
    public int    getDistance()      { return distance; }

    // ── Setters ───────────────────────────────────────────────────
    public void setId(Long id)                     { this.id = id; }
    public void setFromLocation(String from)       { this.fromLocation = from; }
    public void setToLocation(String to)           { this.toLocation = to; }
    public void setDistance(int distance)          { this.distance = distance; }
}
