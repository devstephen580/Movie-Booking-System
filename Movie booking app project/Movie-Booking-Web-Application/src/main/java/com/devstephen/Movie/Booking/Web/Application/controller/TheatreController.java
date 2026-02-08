package com.devstephen.Movie.Booking.Web.Application.controller;
import com.devstephen.Movie.Booking.Web.Application.dto.TheatreDto;
import com.devstephen.Movie.Booking.Web.Application.entities.Theatre;
import com.devstephen.Movie.Booking.Web.Application.servies.TheatreService;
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
@RequestMapping("/api/theatre")
public class TheatreController {

  private TheatreService theatreService;

  public TheatreController(TheatreService theatreService) {
    this.theatreService = theatreService;
  }

  @PostMapping("/addtheatre")
  @PreAuthorize("hasRole('ADMIN')")
  public ResponseEntity<Theatre> addTheatre(@RequestBody TheatreDto theatreDto){
    return ResponseEntity.ok(theatreService.addTheatre(theatreDto));
  }

  @GetMapping("/addtheatrebylocation")
  public ResponseEntity<List<Theatre>> getTheatreByLocation(@RequestParam String location){
    return ResponseEntity.ok(theatreService.getTheatreByLocation(location));
  }

  @PutMapping("/updatetheatre/{id}")
  @PreAuthorize("hasRole('ADMIN')")
  public ResponseEntity<Theatre> updateTheatre(@RequestBody TheatreDto theatreDto, @PathVariable Long id){
    return ResponseEntity.ok(theatreService.updateTheatre(theatreDto, id));
  }

  @DeleteMapping("/deletetheatre/{id}")
  @PreAuthorize("hasRole('ADMIN')")
  public ResponseEntity<Void> deleteTheatre(@PathVariable Long id){
    theatreService.deleteTheatre(id);
    return ResponseEntity.ok().build();
  }
}
