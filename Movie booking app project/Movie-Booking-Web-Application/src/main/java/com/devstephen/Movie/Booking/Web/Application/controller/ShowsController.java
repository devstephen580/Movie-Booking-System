package com.devstephen.Movie.Booking.Web.Application.controller;

import com.devstephen.Movie.Booking.Web.Application.dto.ShowsDto;
import com.devstephen.Movie.Booking.Web.Application.entities.Shows;
import com.devstephen.Movie.Booking.Web.Application.servies.ShowService;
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
@RequestMapping("/api/shows")
public class ShowsController {

  private ShowService showService;

  public ShowsController(ShowService showService) {
    this.showService = showService;
  }

  @PostMapping("/createshow")
  @PreAuthorize("hasRole('ADMIN')")
  public ResponseEntity<Shows> createShows(@RequestBody ShowsDto showsDto){
    return ResponseEntity.ok(showService.createShows(showsDto));
  }

  @PutMapping("/updateshow")
  @PreAuthorize("hasRole('ADMIN')")
  public ResponseEntity<Shows> updateShows(@RequestBody ShowsDto showsDto, @RequestParam Long id){
    return ResponseEntity.ok(showService.updateShows(showsDto, id));
  }

  @GetMapping("/getallshows")
  public ResponseEntity<List<Shows>> getAllShows(){
    return ResponseEntity.ok(showService.getAllShows());
  }

  @GetMapping("/getshowsbymovie/{movieId}")
  public ResponseEntity<List<Shows>> getShowsByMovieId(@PathVariable Long movieId){
    return ResponseEntity.ok(showService.getShowsByMovieId(movieId));
  }

  @GetMapping("/getshowsbytheatre/{theatreId}")
  public ResponseEntity<List<Shows>> getShowsByTheatre(@PathVariable Long theatreId){
    return ResponseEntity.ok(showService.getShowsByTheatreId(theatreId));
  }

  @DeleteMapping("/deleteshow/{id}")
  public ResponseEntity<Void> deleteShows(Long id){
    showService.deleteShows(id);
    return ResponseEntity.ok().build();
  }
}
