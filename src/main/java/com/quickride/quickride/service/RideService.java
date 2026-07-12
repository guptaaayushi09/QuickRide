package com.quickride.quickride.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.quickride.quickride.dto.RideRequestDTO;
import com.quickride.quickride.dto.RideResponseDTO;
import com.quickride.quickride.model.Ride;
import com.quickride.quickride.model.RideStatus;
import com.quickride.quickride.repository.RideRepository;

/**
 * The Ride SERVICE — where the business logic lives.
 *
 * The controller stays "dumb" (just handles HTTP); all the real decisions
 * (what fare to charge, what status a new ride starts in, converting between
 * DTOs and entities) happen here.
 *
 * @Service marks this as a Spring-managed bean so it can be injected elsewhere.
 */
@Service
public class RideService {

    private final RideRepository rideRepository;

    /**
     * Constructor injection: Spring automatically passes in the RideRepository.
     * You never call `new RideService(...)` yourself — Spring wires it up.
     */
    public RideService(RideRepository rideRepository) {
        this.rideRepository = rideRepository;
    }

    /**
     * Create a new ride from the client's request.
     */
    public RideResponseDTO createRide(RideRequestDTO request) {
        // 1. Convert the incoming DTO into an entity we can save.
        Ride ride = new Ride();
        ride.setRiderName(request.getRiderName());
        ride.setPickupLocation(request.getPickupLocation());
        ride.setDropLocation(request.getDropLocation());

        // 2. Server-controlled fields: business rules decide these, not the client.
        ride.setFare(calculateFare());
        ride.setStatus(RideStatus.REQUESTED);

        // 3. Save to the database (repository returns the saved row, now with an id).
        Ride saved = rideRepository.save(ride);

        // 4. Convert the saved entity back into a response DTO for the client.
        return toResponse(saved);
    }

    /**
     * Return every ride, as response DTOs.
     */
    public List<RideResponseDTO> getAllRides() {
        return rideRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    /**
     * Find one ride by id. Throws if it doesn't exist (we'll improve error
     * handling later with proper 404 responses).
     */
    public RideResponseDTO getRideById(Long id) {
        Ride ride = rideRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ride not found with id: " + id));
        return toResponse(ride);
    }

    /**
     * Placeholder fare logic. Later you'd calculate this from distance,
     * time of day, surge pricing, etc.
     */
    private Double calculateFare() {
        return 100.0;
    }

    /**
     * Helper: map a Ride entity -> RideResponseDTO.
     */
    private RideResponseDTO toResponse(Ride ride) {
        RideResponseDTO dto = new RideResponseDTO();
        dto.setId(ride.getId());
        dto.setRiderName(ride.getRiderName());
        dto.setPickupLocation(ride.getPickupLocation());
        dto.setDropLocation(ride.getDropLocation());
        dto.setFare(ride.getFare());
        dto.setStatus(ride.getStatus());
        return dto;
    }
}
