package com.devstephen.Movie.Booking.Web.Application.repos;

import com.devstephen.Movie.Booking.Web.Application.bookingstatus.BookingStatus;
import com.devstephen.Movie.Booking.Web.Application.entities.Booking;
import com.devstephen.Movie.Booking.Web.Application.entities.Shows;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepo extends JpaRepository<Booking, Long> {

  List<Booking> findByShowId(Long showId);

  List<Booking> findByUserId(Long userId);

  Optional<Booking> findByBookingStatus(BookingStatus bookingStatus);
}
