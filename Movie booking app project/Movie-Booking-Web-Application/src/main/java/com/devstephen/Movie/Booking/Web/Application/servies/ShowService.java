package com.devstephen.Movie.Booking.Web.Application.servies;

import com.devstephen.Movie.Booking.Web.Application.dto.ShowsDto;
import com.devstephen.Movie.Booking.Web.Application.entities.Movie;
import com.devstephen.Movie.Booking.Web.Application.entities.Shows;
import com.devstephen.Movie.Booking.Web.Application.entities.Theatre;
import com.devstephen.Movie.Booking.Web.Application.repos.MovieRepository;
import com.devstephen.Movie.Booking.Web.Application.repos.ShowsRepository;
import com.devstephen.Movie.Booking.Web.Application.repos.TheatreRepo;
import java.util.List;
import java.util.Optional;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

@Service
public class ShowService {

  private ShowsRepository showsRepository;
  private MovieRepository movieRepository;
  private TheatreRepo theatreRepo;

  public ShowService(ShowsRepository showsRepository, MovieRepository movieRepository,
      TheatreRepo theatreRepo) {
    this.showsRepository = showsRepository;
    this.movieRepository = movieRepository;
    this.theatreRepo = theatreRepo;
  }

  public @Nullable Shows createShows(ShowsDto showsDto) {
    Movie movie = movieRepository.findById(showsDto.getMovieId()).orElseThrow(
        () -> new RuntimeException("No movie was found for id " + showsDto.getMovieId()));
    Theatre theatre = theatreRepo.findById(showsDto.getTheatreId()).orElseThrow(
        () -> new RuntimeException("No theatre was found for id " + showsDto.getTheatreId()));

    Shows shows = new Shows();
    shows.setShowTime(showsDto.getShowTime());
    shows.setMovie(movie);
    shows.setTheatre(theatre);
    shows.setPrice(showsDto.getPrice());
    return showsRepository.save(shows);
  }

  public @Nullable Shows updateShows(ShowsDto showsDto, Long id) {
    Movie movie = movieRepository.findById(showsDto.getMovieId())
        .orElseThrow(() -> new RuntimeException("No show was found for id " + showsDto.getMovieId()));
    Theatre theatre = theatreRepo.findById(showsDto.getTheatreId())
        .orElseThrow(() -> new RuntimeException("No theatre was found"+ showsDto.getTheatreId()));

    Shows shows = showsRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("No show was found for id: " + id));

    shows.setPrice(showsDto.getPrice());
    shows.setTheatre(theatre);
    shows.setMovie(movie);
    shows.setShowTime(showsDto.getShowTime());
    return showsRepository.save(shows);
  }

  public List<Shows> getAllShows() {
    return showsRepository.findAll();
  }

  public @Nullable List<Shows> getShowByMovieId(Long movieId) {
    Optional<List<Shows>> showsList = showsRepository.findByMovieId(movieId);
    if (showsList.isPresent()) {
      return showsList.get();
    } else {
      throw new RuntimeException("No shows found for the movie");
    }
  }

  public @Nullable List<Shows> getShowByTheatreId(Long theatreId) {
    Optional<List<Shows>> showsByTheatre = showsRepository.findByTheatreId(theatreId);
    if (showsByTheatre.isPresent()) {
      return showsByTheatre.get();
    }
    throw new RuntimeException("No shows found for the theatre");
  }

  public void deleteShows(Long id) {
    //Method 1
//    boolean existsById = showsRepository.existsById(id);
//    if (!existsById){
//      throw new RuntimeException("No show available for the id " +  id);
//    }
//    List<Booking> bookings = showsRepository.findById(id).get().getBooking();
//    if (!bookings.isEmpty() && bookings != null){
//      throw new RuntimeException("Can't delete. There are available bookings for the show");
//    }
//    showsRepository.deleteById(id);

    //Method 2
    Shows show = showsRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("No shows found for id: " + id));
    if (show.getBooking() != null && !show.getBooking().isEmpty()) {
      throw new RuntimeException("Can't delete. There are available bookings for the show " + show);
    }
    showsRepository.deleteById(id);
  }
}
