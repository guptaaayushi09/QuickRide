package com.quickride.quickride.dto;

/**
 * INCOMING DTO — the shape of the JSON a client sends to book a ride.
 *
 * Note what's MISSING compared to the Ride entity: no id, no fare, no status.
 * Those are decided by the SERVER, not the client. A rider shouldn't be able to
 * set their own fare or pretend a ride is already COMPLETED. This is exactly why
 * DTOs exist — to control what the outside world is allowed to send in.
 */
public class RideRequestDTO {

    private String riderName;
    private String pickupLocation;
    private String dropLocation;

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
}
