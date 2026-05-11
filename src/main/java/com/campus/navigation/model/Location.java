package com.campus.navigation.model;

import jakarta.persistence.*;

/**
 * Represents a physical location on campus — a NODE in the graph.
 *
 * Types: academic | facility | hostel | admin | entrance
 * x, y: coordinates used for vis.js graph visualization layout
 */
@Entity
@Table(name = "locations")
public class Location {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    private String type;

    private double x;
    private double y;

    // ── Constructors ──────────────────────────────────────────────
    public Location() {}

    public Location(Long id, String name, String type, double x, double y) {
        this.id   = id;
        this.name = name;
        this.type = type;
        this.x    = x;
        this.y    = y;
    }

    // ── Getters ───────────────────────────────────────────────────
    public Long   getId()   { return id; }
    public String getName() { return name; }
    public String getType() { return type; }
    public double getX()    { return x; }
    public double getY()    { return y; }

    // ── Setters ───────────────────────────────────────────────────
    public void setId(Long id)       { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setType(String type) { this.type = type; }
    public void setX(double x)       { this.x = x; }
    public void setY(double y)       { this.y = y; }
}
