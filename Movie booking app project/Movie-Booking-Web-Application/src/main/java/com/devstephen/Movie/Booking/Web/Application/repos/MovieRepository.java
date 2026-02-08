package com.devstephen.Movie.Booking.Web.Application.repos;

import com.devstephen.Movie.Booking.Web.Application.entities.Movie;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovieRepository extends JpaRepository<Movie, Long> {

  Optional<List<Movie>> findByGenre(String genre);

  Optional<List<Movie>> findByLanguage(String language);

  Optional<Movie> findByTitle(String title);
}
