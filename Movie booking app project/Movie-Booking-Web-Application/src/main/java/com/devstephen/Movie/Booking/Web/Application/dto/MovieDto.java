package com.devstephen.Movie.Booking.Web.Application.dto;

import com.devstephen.Movie.Booking.Web.Application.entities.Movie;
import java.time.LocalDate;
import lombok.Data;

@Data
public class MovieDto {
//  private Long id;
  private String title; //name
  private String description;
  private String genre;
  private Integer duration;
  private LocalDate releaseDate;
  private String language;

}
