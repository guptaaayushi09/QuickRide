package com.quickride.quickride.dto;

import com.quickride.quickride.model.RideStatus;

/**
 * OUTGOING DTO — the shape of the JSON we send back to the client.
 *
 * This one DOES include id, fare and status, because those are the server's
 * response after creating/looking up a ride. If the Ride entity later gains
 * internal-only fields (say, a driver's private phone number), they simply
 * won't be added here — so they never leak out through the API.
 */
public class RideResponseDTO {

    private Long id;
    private String riderName;
    private String pickupLocation;
    private String dropLocation;
    private Double fare;
    private RideStatus status;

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
