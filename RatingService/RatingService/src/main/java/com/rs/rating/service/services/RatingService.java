package com.rs.rating.service.services;

import com.rs.rating.service.entities.Rating;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface RatingService {
    Rating saveRating(Rating rating);

    List<Rating> getAllRating();

    Rating getRatingbyId(String ratingId);

    List<Rating> getAllByUser(String userId);

    List<Rating> getAllByHotel(String hotelId);
}
