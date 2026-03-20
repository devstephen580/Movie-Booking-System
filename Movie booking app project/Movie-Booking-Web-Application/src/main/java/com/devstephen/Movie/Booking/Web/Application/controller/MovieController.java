package com.devstephen.Movie.Booking.Web.Application.controller;

import com.devstephen.Movie.Booking.Web.Application.dto.MovieDto;
import com.devstephen.Movie.Booking.Web.Application.entities.Movie;
import com.devstephen.Movie.Booking.Web.Application.servies.MovieService;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/movies")
public class MovieController {

  private MovieService movieService;

  public MovieController(MovieService movieService) {
    this.movieService = movieService;
  }

  @GetMapping("/getmoviebygenre")
  public ResponseEntity<List<Movie>> getMoviesByGenre(@RequestParam String genre){
    return ResponseEntity.ok(movieService.getMoviesByGenre(genre));
  }

  @GetMapping("/getmoviesbylanguage")
  public ResponseEntity<List<Movie>> getMoviesByLanguage(@RequestParam String language){
    return ResponseEntity.ok(movieService.getMoviesByLanguage(language));
  }

  @GetMapping("/getmoviesbytitle")
  public ResponseEntity<Movie> getMoviesByTitle(@RequestParam String title){
    return ResponseEntity.ok(movieService.getMoviesByTitle(title));
  }

  @GetMapping("/getallmovies")
  public ResponseEntity<List<Movie>> getAllMovies(){
    return ResponseEntity.ok(movieService.getAllMovies());
  }

//  Admin side
  @PostMapping("/add-movie")
  @PreAuthorize("hasRole('ADMIN')")
  public ResponseEntity<Movie> addMovies(@RequestBody MovieDto movieDto){
    return ResponseEntity.ok(movieService.addMovie(movieDto));
  }

  @DeleteMapping("/delete/{id}")
  @PreAuthorize("hasRole('ADMIN')")
  public ResponseEntity<Void> deleteMovies(Long id){
    movieService.deleteMovieById(id);
    return ResponseEntity.ok().build();
  }

  @PutMapping("/update/{id}")
  @PreAuthorize("hasRole('ADMIN')")
  public ResponseEntity<Movie> updateMovies(@RequestBody MovieDto movieDto, @PathVariable Long id){
    return ResponseEntity.ok(movieService.updateMovieById(movieDto, id));
  }
}
