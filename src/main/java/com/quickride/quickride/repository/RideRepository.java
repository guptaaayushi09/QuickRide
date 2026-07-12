package com.quickride.quickride.repository;

import com.quickride.quickride.model.Ride;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * The Ride REPOSITORY.
 *
 * Notice: this is just an INTERFACE with no code. That's the magic of Spring Data JPA —
 * by extending JpaRepository<Ride, Long> you automatically get ready-made methods:
 *   - save(ride)      -> insert or update
 *   - findAll()       -> get every ride
 *   - findById(id)    -> get one ride
 *   - deleteById(id)  -> remove a ride
 *   ...and more, all implemented for you at runtime.
 *
 * <Ride, Long> means: this repository manages Ride entities whose id type is Long.
 */
@Repository
public interface RideRepository extends JpaRepository<Ride, Long> {
}
