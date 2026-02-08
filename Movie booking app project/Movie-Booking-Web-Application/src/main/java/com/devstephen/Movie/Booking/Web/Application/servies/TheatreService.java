package com.devstephen.Movie.Booking.Web.Application.servies;

import com.devstephen.Movie.Booking.Web.Application.dto.TheatreDto;
import com.devstephen.Movie.Booking.Web.Application.entities.Theatre;
import com.devstephen.Movie.Booking.Web.Application.repos.TheatreRepo;
import java.util.List;
import java.util.Optional;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

@Service
public class TheatreService {
  private TheatreRepo theatreRepo;

  public TheatreService(TheatreRepo theatreRepo) {
    this.theatreRepo = theatreRepo;
  }


  public Theatre addTheatre(TheatreDto theatreDto) {
    Theatre theatre = new Theatre();
    theatre.setTheatreName(theatreDto.getTheatreName());
    theatre.setTheatreLocation(theatreDto.getTheatreLocation());
    theatre.setTheatreCapacity(theatreDto.getTheatreCapacity());
    theatre.setTheatreScreenType(theatreDto.getTheatreScreenType());
    return theatreRepo.save(theatre);
  }

  public List<Theatre> getTheatreByLocation(String location) {
    Optional<List<Theatre>> theatreList = theatreRepo.findByTheatreLocation(location);
    if (theatreList.isPresent()){
      return theatreList.get();
    } else {
      throw new RuntimeException("No theatres found for the location " + location);
    }
  }

  public Theatre updateTheatre(TheatreDto theatreDto, Long id) {
    Theatre theatre = theatreRepo.findById(id).orElseThrow(() -> new RuntimeException("No theatre found for id: " + id));

      theatre.setTheatreScreenType(theatreDto.getTheatreScreenType());
      theatre.setTheatreCapacity(theatreDto.getTheatreCapacity());
      theatre.setTheatreLocation(theatreDto.getTheatreLocation());
      theatre.setTheatreName(theatreDto.getTheatreName());
      return theatreRepo.save(theatre);
  }

  public void deleteTheatre(Long id) {
    theatreRepo.deleteById(id);
  }
}
