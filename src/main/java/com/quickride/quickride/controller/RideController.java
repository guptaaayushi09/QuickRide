package com.quickride.quickride.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.quickride.quickride.dto.RideRequestDTO;
import com.quickride.quickride.dto.RideResponseDTO;
import com.quickride.quickride.service.RideService;

/**
 * The Ride CONTROLLER — the web layer.
 *
 * @RestController = this class handles HTTP requests and returns JSON.
 * @RequestMapping("/rides") = every endpoint here starts with /rides.
 *
 * The controller's only job is HTTP plumbing: read the request, hand it to
 * the service, and return the result. No business logic lives here.
 */
@RestController
@RequestMapping("/rides")
public class RideController {

    private final RideService rideService;

    // Constructor injection again — Spring provides the RideService.
    public RideController(RideService rideService) {
        this.rideService = rideService;
    }

    /**
     * POST /rides
     * Book a new ride. The JSON body is converted into a RideRequestDTO
     * by @RequestBody.
     */
    @PostMapping
    public RideResponseDTO createRide(@RequestBody RideRequestDTO request) {
        return rideService.createRide(request);
    }

    /**
     * GET /rides
     * List all rides.
     */
    @GetMapping
    public List<RideResponseDTO> getAllRides() {
        return rideService.getAllRides();
    }

    /**
     * GET /rides/{id}
     * Get a single ride by its id. @PathVariable pulls the id out of the URL.
     */
    @GetMapping("/{id}")
    public RideResponseDTO getRide(@PathVariable Long id) {
        return rideService.getRideById(id);
    }
}
