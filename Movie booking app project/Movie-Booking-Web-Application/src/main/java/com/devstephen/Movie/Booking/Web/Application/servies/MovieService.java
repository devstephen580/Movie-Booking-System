package com.devstephen.Movie.Booking.Web.Application.servies;

import com.devstephen.Movie.Booking.Web.Application.dto.MovieDto;
import com.devstephen.Movie.Booking.Web.Application.entities.Movie;
import com.devstephen.Movie.Booking.Web.Application.repos.MovieRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class MovieService {
  private MovieRepository movieRepository;


  public MovieService(MovieRepository movieRepository) {
    this.movieRepository = movieRepository;
  }

  public List<Movie> getALlMovies(){
    return movieRepository.findAll();
  }

  public List<Movie> getMoviesByGenre(String genre){
    Optional<List<Movie>> movieList = movieRepository.findByGenre(genre);
    if (movieList.isPresent()){
    return movieList.get();
    } else {
      throw new RuntimeException("No movies found for genre " + genre);
    }
  }

  public List<Movie> getMoviesByLanguage(String language){
    Optional<List<Movie>> movieList = movieRepository.findByLanguage(language);
    if (movieList.isPresent()){
      return movieList.get();
    }else {
      throw new RuntimeException("No movies found for language " + language);
    }
  }

  public Movie getMoviesByTitle(String title){
    Optional<Movie> movieWithTitle = movieRepository.findByTitle(title);
    if (movieWithTitle.isPresent()){
      return movieWithTitle.get();
    }else {
    throw new RuntimeException("No movies found for language " + title);
    }
  }

  public void deleteMovieById(Long id){
    movieRepository.deleteById(id);
  }

  public Movie updateMovieById(MovieDto movieDto, Long id){
//    Movie movie = movieRepository.findById(id).orElseThrow(() -> new RuntimeException("No movie found for id " + id));
    Optional<Movie> movieById = movieRepository.findById(id);

    if (movieById.isPresent()){
      Movie movie = movieById.get();
      movie.setTitle(movieDto.getTitle());
      movie.setDescription(movieDto.getDescription());
      movie.setGenre(movieDto.getGenre());
      movie.setReleaseDate(movieDto.getReleaseDate());
      movie.setDuration(movieDto.getDuration());
      movie.setLanguage(movieDto.getLanguage());

      return movieRepository.save(movie);
    }
    throw new RuntimeException("No movies found for id " + id);
  }

  public Movie addMovie(MovieDto movieDto){
    Movie movie = new Movie();
    movie.setTitle(movieDto.getTitle());
    movie.setDescription(movieDto.getDescription());
    movie.setGenre(movieDto.getGenre());
    movie.setReleaseDate(movieDto.getReleaseDate());
    movie.setDuration(movieDto.getDuration());
    movie.setLanguage(movieDto.getLanguage());

    return movieRepository.save(movie);
  }
}
