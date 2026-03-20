package com.devstephen.Movie.Booking.Web.Application.controller;

import com.devstephen.Movie.Booking.Web.Application.bookingstatus.BookingStatus;
import com.devstephen.Movie.Booking.Web.Application.dto.BookingDto;
import com.devstephen.Movie.Booking.Web.Application.entities.Booking;
import com.devstephen.Movie.Booking.Web.Application.servies.BookingService;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/booking")
public class BookingController {

  private BookingService bookingService;

  public BookingController(BookingService bookingService) {
    this.bookingService = bookingService;
  }

  @PostMapping("/createbooking")
  public ResponseEntity<Booking> createBooking(@RequestBody BookingDto bookingDto){
    return ResponseEntity.ok(bookingService.createBooking(bookingDto));
  }


  @GetMapping("/getshowbookings/{showId}")
  public ResponseEntity<List<Booking>> getShowBookings(@PathVariable Long showId){
    return ResponseEntity.ok(bookingService.getShowBookings(showId));

  }

  @GetMapping("/getuserbookings/{id}")
  public ResponseEntity<List<Booking>> getUserBookings(@PathVariable Long id){
    return ResponseEntity.ok(bookingService.getUserBookings(id));

  }

  @PutMapping("/{id}/confirm")
  public ResponseEntity<Booking> confirmBooking(@PathVariable Long id){
    return ResponseEntity.ok(bookingService.confirmBooking(id));

  }

  @PutMapping("/{id}/cancel")
  public ResponseEntity<Booking> cancelBookings(@PathVariable Long id){
    return ResponseEntity.ok(bookingService.cancelBookings(id));

  }

  @GetMapping("/getbookingbystatus/{bookingStatus}")
  public ResponseEntity<Booking> getBookingStatus(@PathVariable BookingStatus bookingStatus){
    return ResponseEntity.ok(bookingService.getBookingByStatus(bookingStatus));
  }
}
