
package com.wait.killer.pb.venue.repository;
import com.wait.killer.pb.venue.entity.Venue;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VenueRepository extends JpaRepository<Venue,Long>{}
