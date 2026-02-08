package com.devstephen.Movie.Booking.Web.Application.repos;

import com.devstephen.Movie.Booking.Web.Application.entities.Theatre;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TheatreRepo extends JpaRepository<Theatre, Long> {

  Optional<List<Theatre>> findByTheatreLocation(String location);
}
