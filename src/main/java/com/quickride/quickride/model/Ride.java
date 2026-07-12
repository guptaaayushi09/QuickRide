package com.quickride.quickride.model;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * The Ride ENTITY.
 *
 * @Entity tells JPA/Hibernate: "map this class to a database table."
 * Each field becomes a column; each object becomes a row.
 * This is your internal database representation (not what the API exposes).
 */
@Entity
@Table(name = "rides")
public class Ride {

    /**
     * Primary key. @GeneratedValue(IDENTITY) lets the database
     * auto-generate/increment the id for each new row.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String riderName;
    private String pickupLocation;
    private String dropLocation;
    private Double fare;

    /**
     * @Enumerated(STRING) stores the enum by its name ("REQUESTED")
     * instead of its number (0), which is safer and more readable in the DB.
     */
    @Enumerated(EnumType.STRING)
    private RideStatus status;

    // JPA requires a no-argument constructor.
    public Ride() {
    }

    // --- Getters and setters (JPA and Spring use these to read/write fields) ---

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRiderName() {
        return riderName;
    }

    public void setRiderName(String riderName) {
        this.riderName = riderName;
    }

    public String getPickupLocation() {
        return pickupLocation;
    }

    public void setPickupLocation(String pickupLocation) {
        this.pickupLocation = pickupLocation;
    }

    public String getDropLocation() {
        return dropLocation;
    }

    public void setDropLocation(String dropLocation) {
        this.dropLocation = dropLocation;
    }

    public Double getFare() {
        return fare;
    }

    public void setFare(Double fare) {
        this.fare = fare;
    }

    public RideStatus getStatus() {
        return status;
    }

    public void setStatus(RideStatus status) {
        this.status = status;
    }
}
