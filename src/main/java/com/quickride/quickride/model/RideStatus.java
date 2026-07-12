package com.quickride.quickride.model;

/**
 * The lifecycle states a ride can be in.
 * Stored as text in the database (see @Enumerated in Ride).
 */
public enum RideStatus {
    REQUESTED,
    ONGOING,
    COMPLETED,
    CANCELLED
}
