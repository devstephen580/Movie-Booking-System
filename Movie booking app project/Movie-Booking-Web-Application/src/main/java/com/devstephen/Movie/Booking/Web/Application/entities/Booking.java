package com.devstephen.Movie.Booking.Web.Application.entities;

import com.devstephen.Movie.Booking.Web.Application.bookingstatus.BookingStatus;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import java.util.List;
import lombok.Data;

@Entity

@Data
public class Booking {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  private Integer numberOfSeats;
  private LocalDateTime bookingTime;
  private Double price;

  @Enumerated(EnumType.STRING) //Stores enum are number in the database; 0,1,2
  private BookingStatus bookingStatus;

  @ElementCollection(fetch = FetchType.EAGER)
  @CollectionTable(name = "booking_seat_numbers")
  private List<String> seatNumbers;


  @ManyToOne(fetch = FetchType.EAGER)
  @JoinColumn(name = "show_id", nullable = false)
  private Shows show;


  @ManyToOne(fetch = FetchType.EAGER)
  @JoinColumn(name = "user_id", nullable = false)
  private User user;

//  private Shows shows

}
