package com.devstephen.Movie.Booking.Web.Application.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import java.awt.print.Book;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import lombok.Data;

@Entity
@Data
public class Shows {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  private LocalDateTime showTime;
  private Double price;

  @ManyToOne(fetch = FetchType.EAGER)
  @JoinColumn(name = "movie_id", nullable = false)
  private Movie movie;

  @ManyToOne(fetch = FetchType.EAGER)
  @JoinColumn(name = "theatre_id", nullable = false)
  private Theatre theatre;

  @OneToMany(mappedBy = "show", fetch = FetchType.LAZY)
  private List<Booking> booking;
}
