package com.devstephen.Movie.Booking.Web.Application.servies;

import com.devstephen.Movie.Booking.Web.Application.bookingstatus.BookingStatus;
import com.devstephen.Movie.Booking.Web.Application.dto.BookingDto;
import com.devstephen.Movie.Booking.Web.Application.entities.Booking;
import com.devstephen.Movie.Booking.Web.Application.entities.Shows;
import com.devstephen.Movie.Booking.Web.Application.entities.User;
import com.devstephen.Movie.Booking.Web.Application.repos.BookingRepo;
import com.devstephen.Movie.Booking.Web.Application.repos.ShowsRepository;
import com.devstephen.Movie.Booking.Web.Application.repos.UserRepo;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

@Service
public class BookingService {

  private BookingRepo bookingRepo;
  private ShowsRepository showsRepository;
  private UserRepo userRepo;

  public BookingService(BookingRepo bookingRepo, ShowsRepository showsRepository,
      UserRepo userRepo) {
    this.bookingRepo = bookingRepo;
    this.showsRepository = showsRepository;
    this.userRepo = userRepo;
  }

  public Booking createBooking(BookingDto bookingDto) {
    Shows shows = showsRepository.findById(bookingDto.getShowId())
        .orElseThrow(() -> new RuntimeException("No shows found for id"));

    if (!isSeatAvailable(shows.getId(), bookingDto.getNumberOfSeats())) {
      throw new RuntimeException("Not enough seats are available");
    }

    if (!bookingDto.getNumberOfSeats().equals(bookingDto.getSeatNumbers().size())) {
      throw new RuntimeException("Seat numbers and number of seats must be equal.");
    }

    validateDuplicates(shows.getId(), bookingDto.getSeatNumbers());

    User user = userRepo.findById(bookingDto.getUserId())
        .orElseThrow(() -> new RuntimeException("User not found."));

    Booking booking = new Booking();
    booking.setUser(user);
    booking.setShow(shows);
    booking.setBookingTime(LocalDateTime.now());
    booking.setBookingStatus(BookingStatus.PENDING);
    booking.setPrice(calculateAmount(shows.getPrice(), bookingDto.getNumberOfSeats()));
    booking.setNumberOfSeats(bookingDto.getNumberOfSeats());
    booking.setSeatNumbers(bookingDto.getSeatNumbers());

    return bookingRepo.save(booking);

  }

  public List<Booking> getUserBookings(Long userId) {
    return bookingRepo.findByUserId(userId);
  }


  private Double calculateAmount(Double price, Integer numberOfSeats) {
    return (price * numberOfSeats);
  }

  private void validateDuplicates(Long showId, List<String> seatNumbers) {
    Shows shows = showsRepository.findById(showId)
        .orElseThrow(() -> new RuntimeException("No shows found for id " + showId));

    Set<String> occupiedSeats = shows.getBooking().stream()
        .filter(b -> b.getBookingStatus() != BookingStatus.CANCELED)
        .flatMap(b -> b.getSeatNumbers().stream())
        .collect(Collectors.toSet());

    List<String> duplicates = seatNumbers.stream()
        .filter(seat -> occupiedSeats.contains(seat))
        .toList();

    if (!duplicates.isEmpty()) {
      throw new RuntimeException("Seats are already booked");
    }

  }


  private boolean isSeatAvailable(Long showId, Integer numberOfSeats) {
    Shows shows = showsRepository.findById(showId)
        .orElseThrow(() -> new RuntimeException("No shows found for id"));

    //Get the number of seats on booking which are confirmed or pending
    int bookedSeats = shows.getBooking().stream()
        .filter(booking -> booking.getBookingStatus() != BookingStatus.CANCELED)
        .mapToInt(Booking::getNumberOfSeats)
        .sum();

    return (shows.getTheatre().getTheatreCapacity() - bookedSeats) >= numberOfSeats;
  }


  public @Nullable List<Booking> getShowBookings(Long showId) {
    return bookingRepo.findByShowId(showId);
  }

  public @Nullable Booking confirmBooking(Long id) {
    Booking booking = bookingRepo.findById(id)
        .orElseThrow(() -> new RuntimeException("Booking not found"));

    if (booking.getBookingStatus() != BookingStatus.PENDING) {
      throw new RuntimeException("Booking is not in pending state");
    }

    //Payment Process
    booking.setBookingStatus(BookingStatus.CONFIRMED);
    return bookingRepo.save(booking);
  }

  public @Nullable Booking cancelBookings(Long id) {
    Booking booking = bookingRepo.findById(id)
        .orElseThrow(() -> new RuntimeException("Booking not found"));

    validateCancellation(booking);

    booking.setBookingStatus(BookingStatus.CANCELED);
    return bookingRepo.save(booking);
  }

  public void validateCancellation(Booking booking) {
    LocalDateTime showTime = booking.getShow().getShowTime();
    LocalDateTime deadLine = showTime.minusHours(2);

    if (LocalDateTime.now().isAfter(deadLine)) {
      throw new RuntimeException("Cannot cancel booking at this time.");
    }

    if (booking.getBookingStatus() == BookingStatus.CANCELED) {
      throw new RuntimeException("Booking has already been canceled");
    }
    booking.setBookingStatus(BookingStatus.CANCELED);

  }

  public @Nullable Booking getBookingByStatus(BookingStatus bookingStatus) {
    Booking bookingStatu = bookingRepo.findByBookingStatus(bookingStatus)
        .orElseThrow(() -> new RuntimeException("Booking not found"));
    return bookingStatu;
  }

//  public @Nullable List<Booking> confirmBooking(Long showId, BookingDto bookingDto) {
//    List<Booking> booking = bookingRepo.findByShowsId(showId).getBooking();
//    booking.
//    return bookingRepo.save();
//  }
}
