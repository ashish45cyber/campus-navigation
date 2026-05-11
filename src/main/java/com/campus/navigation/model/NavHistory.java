package com.campus.navigation.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * Stores a log of every navigation request made through the system.
 */
@Entity
@Table(name = "nav_history")
public class NavHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fromLocation;
    private String toLocation;
    private String algorithm;

    @Column(length = 1000)
    private String pathTaken;

    private int  totalDistance;
    private long computationTimeNs;

    @Column(name = "nav_timestamp")
    private LocalDateTime timestamp;

    // ── Constructors ──────────────────────────────────────────────
    public NavHistory() {}

    public NavHistory(Long id, String fromLocation, String toLocation,
                      String algorithm, String pathTaken,
                      int totalDistance, long computationTimeNs,
                      LocalDateTime timestamp) {
        this.id                = id;
        this.fromLocation      = fromLocation;
        this.toLocation        = toLocation;
        this.algorithm         = algorithm;
        this.pathTaken         = pathTaken;
        this.totalDistance     = totalDistance;
        this.computationTimeNs = computationTimeNs;
        this.timestamp         = timestamp;
    }

    @PrePersist
    public void prePersist() { this.timestamp = LocalDateTime.now(); }

    // ── Getters ───────────────────────────────────────────────────
    public Long          getId()                 { return id; }
    public String        getFromLocation()       { return fromLocation; }
    public String        getToLocation()         { return toLocation; }
    public String        getAlgorithm()          { return algorithm; }
    public String        getPathTaken()          { return pathTaken; }
    public int           getTotalDistance()      { return totalDistance; }
    public long          getComputationTimeNs()  { return computationTimeNs; }
    public LocalDateTime getTimestamp()          { return timestamp; }

    // ── Setters ───────────────────────────────────────────────────
    public void setId(Long id)                              { this.id = id; }
    public void setFromLocation(String fromLocation)        { this.fromLocation = fromLocation; }
    public void setToLocation(String toLocation)            { this.toLocation = toLocation; }
    public void setAlgorithm(String algorithm)              { this.algorithm = algorithm; }
    public void setPathTaken(String pathTaken)              { this.pathTaken = pathTaken; }
    public void setTotalDistance(int totalDistance)         { this.totalDistance = totalDistance; }
    public void setComputationTimeNs(long ns)               { this.computationTimeNs = ns; }
    public void setTimestamp(LocalDateTime timestamp)       { this.timestamp = timestamp; }
}
