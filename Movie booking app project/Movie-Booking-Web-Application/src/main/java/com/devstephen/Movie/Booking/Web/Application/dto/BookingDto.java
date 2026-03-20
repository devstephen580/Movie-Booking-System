package com.devstephen.Movie.Booking.Web.Application.dto;

import com.devstephen.Movie.Booking.Web.Application.bookingstatus.BookingStatus;
import java.time.LocalDateTime;
import java.util.List;
import lombok.Data;

@Data
public class BookingDto {

//  private Long id;
  private Integer numberOfSeats;


  private LocalDateTime bookingTime;
  private Double price;
  private BookingStatus bookingStatus;


  private List<String> seatNumbers;
  private Long userId;
  private Long showId;
}