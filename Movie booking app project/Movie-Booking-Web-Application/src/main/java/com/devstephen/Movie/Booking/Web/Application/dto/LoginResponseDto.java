package com.devstephen.Movie.Booking.Web.Application.dto;

import java.util.Set;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LoginResponseDto {
  private String jwtToken;
  private String username;
  private Set<String> roles;
}
