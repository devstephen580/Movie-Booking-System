package com.devstephen.Movie.Booking.Web.Application.repos;

import com.devstephen.Movie.Booking.Web.Application.entities.Shows;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ShowsRepository extends JpaRepository<Shows, Long> {

  Optional<List<Shows>> findByMovieId(Long movieId);

  Optional<List<Shows>> findByTheatreId(Long theatreId);
}
