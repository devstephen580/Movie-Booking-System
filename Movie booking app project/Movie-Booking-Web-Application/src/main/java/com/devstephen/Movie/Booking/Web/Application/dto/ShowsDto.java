package com.devstephen.Movie.Booking.Web.Application.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import lombok.Data;

@Data
public class ShowsDto {
  private LocalDateTime showTime;
  private Double price;
  private Long movieId;
  private Long theatreId;
}
